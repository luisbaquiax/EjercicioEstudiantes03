package com.luisbaquiax.estudianteasignacion.course.application.api;

import java.util.List;
import java.util.Optional;

public interface ICourseLookup {
    Optional<CourseSummary> findSummaryByCode(String code);

    List<CourseSummary> findSummariesByIds(List<Long> ids);
}
