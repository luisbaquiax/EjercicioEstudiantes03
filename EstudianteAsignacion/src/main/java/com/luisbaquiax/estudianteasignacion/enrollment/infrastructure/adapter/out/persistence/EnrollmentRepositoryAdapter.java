package com.luisbaquiax.estudianteasignacion.enrollment.infrastructure.adapter.out.persistence;

import com.luisbaquiax.estudianteasignacion.enrollment.domain.Enrollment;
import com.luisbaquiax.estudianteasignacion.enrollment.application.port.out.EnrollmentRepository;
import com.luisbaquiax.estudianteasignacion.shared.domain.exception.BusinessRuleException;

import lombok.RequiredArgsConstructor;

import java.util.List;
import java.time.LocalDate;

import org.springframework.stereotype.Repository;
import org.springframework.dao.DataIntegrityViolationException;

@Repository
@RequiredArgsConstructor
public class EnrollmentRepositoryAdapter implements EnrollmentRepository {
    private final EnrollmentJpaRepository repository;

    public boolean exists(Long studentId, Long courseId) {
        return repository.existsByStudentIdAndCourseId(studentId, courseId);
    }

    public Enrollment save(Enrollment value) {
        var entity = new EnrollmentEntity();
        entity.studentId = value.studentId();
        entity.courseId = value.courseId();
        entity.fechaAsignacion = value.fechaAsignacion();
        try {
            entity = repository.saveAndFlush(entity);
            return new Enrollment(
                    entity.id,
                    value.studentId(),
                    value.courseId(),
                    entity.fechaAsignacion
            );
        } catch (DataIntegrityViolationException exception) {
            throw new BusinessRuleException("COURSE_ALREADY_ASSIGNED", "El curso ya está asignado");
        }
    }

    public List<Enrollment> findByStudentId(Long studentId) {
        return repository.findByStudentId(studentId)
                .stream()
                .map(this::map)
                .toList();
    }

    public List<Enrollment> findByCourseIdAndDate(
            Long courseId,
            LocalDate from,
            LocalDate to
    ) {
        return repository.findByCourseIdAndFechaAsignacionBetween(courseId, from, to)
                .stream()
                .map(this::map)
                .toList();
    }

    private Enrollment map(EnrollmentEntity entity) {
        return new Enrollment(
                entity.id,
                entity.studentId,
                entity.courseId,
                entity.fechaAsignacion
        );
    }
}
