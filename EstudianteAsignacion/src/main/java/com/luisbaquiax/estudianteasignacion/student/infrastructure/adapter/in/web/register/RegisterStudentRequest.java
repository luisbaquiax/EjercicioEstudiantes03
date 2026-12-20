package com.luisbaquiax.estudianteasignacion.student.infrastructure.adapter.in.web.register;

import jakarta.validation.constraints.*;

public record RegisterStudentRequest(
        @NotBlank(message = "es obligatorio")
        String carne,
        @NotBlank(message = "es obligatorio")
        String nombre,
        @NotBlank(message = "es obligatorio")
        @Email(message = "debe ser un correo válido")
        String correo) {
}
