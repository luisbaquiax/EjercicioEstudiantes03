package com.luisbaquiax.estudianteasignacion.student.application.port.in.register;

public interface RegisterStudentUseCase {
    RegisterStudentResult execute(RegisterStudentCommand command);
}
