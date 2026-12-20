package com.luisbaquiax.estudianteasignacion.enrollment.application.port.in.assigncourse;

public interface AssignCourseUseCase {
    AssignCourseResult execute(AssignCourseCommand command);
}
