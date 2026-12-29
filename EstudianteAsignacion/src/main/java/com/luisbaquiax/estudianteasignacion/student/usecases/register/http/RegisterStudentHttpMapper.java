package com.luisbaquiax.estudianteasignacion.student.usecases.register.http;

import com.luisbaquiax.estudianteasignacion.student.usecases.register.application.RegisterStudentCommand;
import com.luisbaquiax.estudianteasignacion.student.usecases.register.application.RegisterStudentResult;

/** Traduce entre el contrato HTTP y el del caso de uso. */
final class RegisterStudentHttpMapper {

    private RegisterStudentHttpMapper() {
    }

    static RegisterStudentCommand toCommand(RegisterStudentRequest request) {
        return new RegisterStudentCommand(request.carne(), request.nombre(), request.correo());
    }

    static RegisterStudentResponse toResponse(RegisterStudentResult result) {
        return new RegisterStudentResponse(
                result.id(),
                result.carne(),
                result.nombre(),
                result.correo());
    }
}
