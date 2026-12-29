package com.luisbaquiax.estudianteasignacion.enrollment.usecases.assigncourse.http;

import jakarta.validation.constraints.NotNull;

record AssignCourseRequest(@NotNull(message = "es obligatorio") Long courseId) {
}
