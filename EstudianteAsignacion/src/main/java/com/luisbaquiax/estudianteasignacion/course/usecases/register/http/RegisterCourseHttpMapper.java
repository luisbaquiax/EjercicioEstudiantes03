package com.luisbaquiax.estudianteasignacion.course.usecases.register.http;

import com.luisbaquiax.estudianteasignacion.course.usecases.register.application.RegisterCourseCommand;
import com.luisbaquiax.estudianteasignacion.course.usecases.register.application.RegisterCourseResult;

/** Traduce entre el contrato HTTP y el del caso de uso. */
final class RegisterCourseHttpMapper {

    private RegisterCourseHttpMapper() {
    }

    static RegisterCourseCommand toCommand(RegisterCourseRequest request) {
        return new RegisterCourseCommand(request.codigo(), request.nombre(), request.cupo());
    }

    static RegisterCourseResponse toResponse(RegisterCourseResult result) {
        return new RegisterCourseResponse(
                result.id(),
                result.codigo(),
                result.nombre(),
                result.cupo());
    }
}
