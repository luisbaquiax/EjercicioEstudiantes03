package com.luisbaquiax.estudianteasignacion.enrollment.infrastructure.adapter.out.persistence;

import java.util.List;
import java.time.LocalDate;
import org.springframework.data.jpa.repository.JpaRepository;
public interface EnrollmentJpaRepository extends JpaRepository<EnrollmentEntity, Long> {
    boolean existsByStudentIdAndCourseId(Long studentId, Long courseId);

    List<EnrollmentEntity> findByStudentId(Long studentId);

    List<EnrollmentEntity> findByCourseIdAndFechaAsignacionBetween(
            Long courseId,
            LocalDate from,
            LocalDate to
    );
}
