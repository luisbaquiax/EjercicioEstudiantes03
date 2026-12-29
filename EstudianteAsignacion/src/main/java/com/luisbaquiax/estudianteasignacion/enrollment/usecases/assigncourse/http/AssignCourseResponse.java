package com.luisbaquiax.estudianteasignacion.enrollment.usecases.assigncourse.http;

import java.time.LocalDate;

record AssignCourseResponse(
        Long id,
        Long studentId,
        Long courseId,
        LocalDate fechaAsignacion
) {
}
