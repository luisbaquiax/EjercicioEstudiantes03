package com.luisbaquiax.estudianteasignacion.enrollment.infrastructure.persistence.adapters;

import com.luisbaquiax.estudianteasignacion.enrollment.application.port.out.IEnrollmentRepository;
import com.luisbaquiax.estudianteasignacion.enrollment.domain.models.Enrollment;
import com.luisbaquiax.estudianteasignacion.enrollment.infrastructure.persistence.mappers.EnrollmentPersistenceMapper;
import com.luisbaquiax.estudianteasignacion.enrollment.infrastructure.persistence.repositories.EnrollmentJpaRepository;
import com.luisbaquiax.estudianteasignacion.shared.domain.exception.BusinessRuleException;
import java.time.LocalDate;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
class EnrollmentPersistenceAdapter implements IEnrollmentRepository {

    private final EnrollmentJpaRepository repository;

    @Override
    public boolean exists(Long studentId, Long courseId) {
        return repository.existsByStudentIdAndCourseId(studentId, courseId);
    }

    @Override
    public Enrollment save(Enrollment enrollment) {
        try {
            var saved = repository.saveAndFlush(EnrollmentPersistenceMapper.toEntity(enrollment));
            return EnrollmentPersistenceMapper.toDomain(saved);
        } catch (DataIntegrityViolationException exception) {
            throw new BusinessRuleException(
                    "COURSE_ALREADY_ASSIGNED",
                    "El curso ya está asignado");
        }
    }

    @Override
    public List<Enrollment> findByStudentId(Long studentId) {
        return repository.findByStudentId(studentId).stream()
                .map(EnrollmentPersistenceMapper::toDomain)
                .toList();
    }

    @Override
    public List<Enrollment> findByCourseIdAndDate(Long courseId, LocalDate from, LocalDate to) {
        return repository.findByCourseIdAndFechaAsignacionBetween(courseId, from, to).stream()
                .map(EnrollmentPersistenceMapper::toDomain)
                .toList();
    }
}
