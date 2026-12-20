package com.luisbaquiax.estudianteasignacion.course.application.port.in.register;

public interface RegisterCourseUseCase {
    RegisterCourseResult execute(RegisterCourseCommand command);
}
