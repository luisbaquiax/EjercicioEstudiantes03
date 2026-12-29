package com.luisbaquiax.estudianteasignacion.student.application.api;

import java.util.List;

/** Consulta de estudiantes para otros módulos, por ejemplo para validar una asignación. */
public interface IStudentLookup {

    boolean existsById(Long id);

    List<StudentSummary> findSummariesByIds(List<Long> ids);
}
