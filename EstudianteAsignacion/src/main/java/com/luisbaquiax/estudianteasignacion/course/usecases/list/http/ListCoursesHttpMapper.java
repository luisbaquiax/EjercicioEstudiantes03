package com.luisbaquiax.estudianteasignacion.course.usecases.list.http;

import com.luisbaquiax.estudianteasignacion.course.usecases.list.application.ListCourseResult;

/** Traduce entre el contrato HTTP y el del caso de uso. */
final class ListCoursesHttpMapper {

    private ListCoursesHttpMapper() {
    }

    static ListCoursesResponse toResponse(ListCourseResult result) {
        return new ListCoursesResponse(
                result.id(),
                result.codigo(),
                result.nombre(),
                result.cupo());
    }
}
