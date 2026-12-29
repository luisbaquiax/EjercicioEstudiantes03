package com.luisbaquiax.estudianteasignacion.enrollment.usecases.listcoursestudents.http;

import com.luisbaquiax.estudianteasignacion.enrollment.usecases.listcoursestudents.application.CourseStudentResult;

/** Traduce entre el contrato HTTP y el del caso de uso. */
final class ListCourseStudentsHttpMapper {

    private ListCourseStudentsHttpMapper() {
    }

    static CourseStudentResponse toResponse(CourseStudentResult result) {
        return new CourseStudentResponse(
                result.id(),
                result.carne(),
                result.nombre(),
                result.correo(),
                result.fechaAsignacion());
    }
}
