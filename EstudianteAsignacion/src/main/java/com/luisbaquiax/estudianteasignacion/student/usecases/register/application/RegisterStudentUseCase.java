package com.luisbaquiax.estudianteasignacion.student.usecases.register.application;

import com.luisbaquiax.estudianteasignacion.shared.domain.exception.DuplicateResourceException;
import com.luisbaquiax.estudianteasignacion.student.application.port.out.IStudentRepository;
import com.luisbaquiax.estudianteasignacion.student.domain.models.Student;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class RegisterStudentUseCase {

    private final IStudentRepository students;

    @Transactional
    public RegisterStudentResult execute(RegisterStudentCommand command) {
        if (students.existsByCarne(command.carne()))
            throw new DuplicateResourceException("Carne ya registrado");

        if (students.existsByCorreo(command.correo()))
            throw new DuplicateResourceException("Correo ya registrado");

        var saved = students.save(new Student(
                null,
                command.carne(),
                command.nombre(),
                command.correo()
        ));

        return new RegisterStudentResult(
                saved.id(),
                saved.carne(),
                saved.nombre(),
                saved.correo()
        );
    }
}
