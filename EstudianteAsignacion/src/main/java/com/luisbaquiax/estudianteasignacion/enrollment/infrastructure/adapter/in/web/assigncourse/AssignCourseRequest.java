package com.luisbaquiax.estudianteasignacion.enrollment.infrastructure.adapter.in.web.assigncourse;

import jakarta.validation.constraints.NotNull;

public record AssignCourseRequest(@NotNull(message = "es obligatorio") Long courseId) {
}
