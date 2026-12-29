package com.luisbaquiax.estudianteasignacion.course.usecases.register.http;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

record RegisterCourseRequest(
        @NotBlank(message = "es obligatorio") String codigo,
        @NotBlank(message = "es obligatorio") String nombre,
        @NotNull(message = "es obligatorio")
        @Positive(message = "debe ser mayor que cero")
        Integer cupo
) {
}
