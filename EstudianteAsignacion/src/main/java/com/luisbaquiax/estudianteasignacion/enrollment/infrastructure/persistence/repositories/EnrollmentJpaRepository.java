package com.luisbaquiax.estudianteasignacion.enrollment.infrastructure.persistence.repositories;

import com.luisbaquiax.estudianteasignacion.enrollment.infrastructure.persistence.entities.EnrollmentJpaEntity;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EnrollmentJpaRepository extends JpaRepository<EnrollmentJpaEntity, Long> {

    boolean existsByStudentIdAndCourseId(Long studentId, Long courseId);

    List<EnrollmentJpaEntity> findByStudentId(Long studentId);

    List<EnrollmentJpaEntity> findByCourseIdAndFechaAsignacionBetween(
            Long courseId,
            LocalDate from,
            LocalDate to
    );
}
