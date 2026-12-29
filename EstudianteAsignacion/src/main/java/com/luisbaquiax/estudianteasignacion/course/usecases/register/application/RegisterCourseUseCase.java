package com.luisbaquiax.estudianteasignacion.course.usecases.register.application;

import com.luisbaquiax.estudianteasignacion.course.application.port.out.ICourseRepository;
import com.luisbaquiax.estudianteasignacion.course.domain.models.Course;
import com.luisbaquiax.estudianteasignacion.shared.domain.exception.DuplicateResourceException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class RegisterCourseUseCase {

    private final ICourseRepository courses;

    @Transactional
    public RegisterCourseResult execute(RegisterCourseCommand command) {
        if (courses.existsByCodigo(command.codigo()))
            throw new DuplicateResourceException("Codigo ya registrado");

        var saved = courses.save(new Course(
                null,
                command.codigo(),
                command.nombre(),
                command.cupo()
        ));

        return new RegisterCourseResult(
                saved.id(),
                saved.codigo(),
                saved.nombre(),
                saved.cupo()
        );
    }
}
