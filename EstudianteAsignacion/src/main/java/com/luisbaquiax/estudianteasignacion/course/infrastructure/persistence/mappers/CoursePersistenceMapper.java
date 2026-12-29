package com.luisbaquiax.estudianteasignacion.course.infrastructure.persistence.mappers;

import com.luisbaquiax.estudianteasignacion.course.domain.models.Course;
import com.luisbaquiax.estudianteasignacion.course.infrastructure.persistence.entities.CourseJpaEntity;

public final class CoursePersistenceMapper {

    private CoursePersistenceMapper() {
    }

    /** Un curso nuevo empieza con todos sus lugares disponibles. */
    public static CourseJpaEntity toNewEntity(Course course) {
        var entity = new CourseJpaEntity();
        entity.codigo = course.codigo();
        entity.nombre = course.nombre();
        entity.cupo = course.cupo();
        entity.lugaresDisponibles = course.cupo();
        return entity;
    }

    public static Course toDomain(CourseJpaEntity entity) {
        return new Course(entity.id, entity.codigo, entity.nombre, entity.cupo);
    }
}
