package com.luisbaquiax.estudianteasignacion.student.application.api;

import java.util.List;

public interface IStudentLookup {
    boolean existsById(Long id);

    List<StudentSummary> findSummariesByIds(List<Long> ids);
}
