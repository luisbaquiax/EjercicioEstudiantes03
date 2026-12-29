package com.luisbaquiax.estudianteasignacion.enrollment.application.port.out;

import com.luisbaquiax.estudianteasignacion.enrollment.domain.models.Enrollment;
import java.time.LocalDate;
import java.util.List;

public interface IEnrollmentRepository {

    boolean exists(Long studentId, Long courseId);

    Enrollment save(Enrollment enrollment);

    List<Enrollment> findByStudentId(Long studentId);

    List<Enrollment> findByCourseIdAndDate(Long courseId, LocalDate from, LocalDate to);
}
