package com.luisbaquiax.estudianteasignacion.enrollment.infrastructure.adapter.out.persistence;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(
        name = "enrollments",
        uniqueConstraints = @UniqueConstraint(columnNames = {"student_id", "course_id"})
)
public class EnrollmentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;
    @Column(name = "student_id", nullable = false)
    public Long studentId;
    @Column(name = "course_id", nullable = false)
    public Long courseId;
    @Column(name = "fecha_asignacion", nullable = false)
    public LocalDate fechaAsignacion;

}
