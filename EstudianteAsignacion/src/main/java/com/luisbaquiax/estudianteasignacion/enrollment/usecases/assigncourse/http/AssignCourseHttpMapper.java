package com.luisbaquiax.estudianteasignacion.enrollment.usecases.assigncourse.http;

import com.luisbaquiax.estudianteasignacion.enrollment.usecases.assigncourse.application.AssignCourseCommand;
import com.luisbaquiax.estudianteasignacion.enrollment.usecases.assigncourse.application.AssignCourseResult;

/** Traduce entre el contrato HTTP y el del caso de uso. */
final class AssignCourseHttpMapper {

    private AssignCourseHttpMapper() {
    }

    static AssignCourseCommand toCommand(Long studentId, AssignCourseRequest request) {
        return new AssignCourseCommand(studentId, request.courseId());
    }

    static AssignCourseResponse toResponse(AssignCourseResult result) {
        return new AssignCourseResponse(
                result.id(),
                result.studentId(),
                result.courseId(),
                result.fechaAsignacion());
    }
}
