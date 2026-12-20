package com.luisbaquiax.estudianteasignacion.enrollment.application.port.out;

import com.luisbaquiax.estudianteasignacion.enrollment.domain.Enrollment;

import java.util.List;
import java.time.LocalDate;


public interface EnrollmentRepository {
    boolean exists(Long studentId, Long courseId);

    Enrollment save(Enrollment enrollment);

    List<Enrollment> findByStudentId(Long studentId);

    List<Enrollment> findByCourseIdAndDate(Long courseId, LocalDate from, LocalDate to);
}
