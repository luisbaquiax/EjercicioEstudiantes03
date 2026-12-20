package com.luisbaquiax.estudianteasignacion.course.infrastructure.adapter.in.web.register;

import jakarta.validation.constraints.*;

public record RegisterCourseRequest(
        @NotBlank(message = "es obligatorio") String codigo,
        @NotBlank(message = "es obligatorio") String nombre,
        @NotNull(message = "es obligatorio")
        @Positive(message = "debe ser mayor que cero")
        Integer cupo
) {
}
