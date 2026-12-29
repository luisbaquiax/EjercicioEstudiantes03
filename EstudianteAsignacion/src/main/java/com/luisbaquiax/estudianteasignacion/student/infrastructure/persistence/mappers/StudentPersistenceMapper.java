package com.luisbaquiax.estudianteasignacion.student.infrastructure.persistence.mappers;

import com.luisbaquiax.estudianteasignacion.student.domain.models.Student;
import com.luisbaquiax.estudianteasignacion.student.infrastructure.persistence.entities.StudentJpaEntity;

public final class StudentPersistenceMapper {

    private StudentPersistenceMapper() {
    }

    public static StudentJpaEntity toEntity(Student student) {
        var entity = new StudentJpaEntity();
        entity.id = student.id();
        entity.carne = student.carne();
        entity.nombre = student.nombre();
        entity.correo = student.correo();
        return entity;
    }

    public static Student toDomain(StudentJpaEntity entity) {
        return new Student(entity.id, entity.carne, entity.nombre, entity.correo);
    }
}
