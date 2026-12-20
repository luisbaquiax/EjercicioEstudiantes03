package com.luisbaquiax.estudianteasignacion.course.application.service.register;

import com.luisbaquiax.estudianteasignacion.course.application.port.in.register.RegisterCourseCommand;
import com.luisbaquiax.estudianteasignacion.course.application.port.in.register.RegisterCourseResult;
import com.luisbaquiax.estudianteasignacion.course.application.port.in.register.RegisterCourseUseCase;
import com.luisbaquiax.estudianteasignacion.course.domain.Course;
import com.luisbaquiax.estudianteasignacion.course.application.port.out.CourseRepository;
import com.luisbaquiax.estudianteasignacion.shared.domain.exception.DuplicateResourceException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class RegisterCourseService implements RegisterCourseUseCase {
    private final CourseRepository repository;

    @Override
    @Transactional
    public RegisterCourseResult execute(RegisterCourseCommand command) {
        if (repository.existsByCodigo(command.codigo()))
            throw new DuplicateResourceException("Codigo ya registrado");

        var saved = repository.save(new Course(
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
