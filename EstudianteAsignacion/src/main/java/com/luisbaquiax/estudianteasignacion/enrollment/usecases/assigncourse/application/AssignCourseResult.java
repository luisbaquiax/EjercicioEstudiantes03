package com.luisbaquiax.estudianteasignacion.enrollment.usecases.assigncourse.application;

import java.time.LocalDate;

public record AssignCourseResult(
        Long id,
        Long studentId,
        Long courseId,
        LocalDate fechaAsignacion
) {
}
