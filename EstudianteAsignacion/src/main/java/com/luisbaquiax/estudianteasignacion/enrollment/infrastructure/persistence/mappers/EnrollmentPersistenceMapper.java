package com.luisbaquiax.estudianteasignacion.enrollment.infrastructure.persistence.mappers;

import com.luisbaquiax.estudianteasignacion.enrollment.domain.models.Enrollment;
import com.luisbaquiax.estudianteasignacion.enrollment.infrastructure.persistence.entities.EnrollmentJpaEntity;

public final class EnrollmentPersistenceMapper {

    private EnrollmentPersistenceMapper() {
    }

    public static EnrollmentJpaEntity toEntity(Enrollment enrollment) {
        var entity = new EnrollmentJpaEntity();
        entity.id = enrollment.id();
        entity.studentId = enrollment.studentId();
        entity.courseId = enrollment.courseId();
        entity.fechaAsignacion = enrollment.fechaAsignacion();
        return entity;
    }

    public static Enrollment toDomain(EnrollmentJpaEntity entity) {
        return new Enrollment(
                entity.id,
                entity.studentId,
                entity.courseId,
                entity.fechaAsignacion
        );
    }
}
