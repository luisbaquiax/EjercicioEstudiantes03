package com.luisbaquiax.estudianteasignacion.student.usecases.register.http;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

record RegisterStudentRequest(
        @NotBlank(message = "es obligatorio")
        String carne,
        @NotBlank(message = "es obligatorio")
        String nombre,
        @NotBlank(message = "es obligatorio")
        @Email(message = "debe ser un correo válido")
        String correo) {
}
