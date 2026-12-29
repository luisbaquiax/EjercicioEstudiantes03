package com.luisbaquiax.estudianteasignacion.course.application.api;

import java.util.List;
import java.util.Optional;

/** Consulta de cursos para otros módulos. */
public interface ICourseLookup {

    Optional<CourseSummary> findSummaryByCode(String code);

    List<CourseSummary> findSummariesByIds(List<Long> ids);
}
