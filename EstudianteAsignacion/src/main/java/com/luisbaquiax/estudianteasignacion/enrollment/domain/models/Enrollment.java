package com.luisbaquiax.estudianteasignacion.enrollment.domain.models;

import java.time.LocalDate;

public record Enrollment(Long id, Long studentId, Long courseId, LocalDate fechaAsignacion) {
}
