package com.luisbaquiax.estudianteasignacion.enrollment.usecases.liststudentcourses.http;

import com.luisbaquiax.estudianteasignacion.enrollment.usecases.liststudentcourses.application.StudentCourseResult;

/** Traduce entre el contrato HTTP y el del caso de uso. */
final class ListStudentCoursesHttpMapper {

    private ListStudentCoursesHttpMapper() {
    }

    static ListStudentCoursesResponse toResponse(StudentCourseResult result) {
        return new ListStudentCoursesResponse(
                result.id(),
                result.codigo(),
                result.nombre(),
                result.cupo());
    }
}
