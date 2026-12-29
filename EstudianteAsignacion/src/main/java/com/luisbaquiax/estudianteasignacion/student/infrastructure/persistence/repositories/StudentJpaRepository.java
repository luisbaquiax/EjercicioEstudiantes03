package com.luisbaquiax.estudianteasignacion.student.infrastructure.persistence.repositories;

import com.luisbaquiax.estudianteasignacion.student.infrastructure.persistence.entities.StudentJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentJpaRepository extends JpaRepository<StudentJpaEntity, Long> {

    boolean existsByCarne(String carne);

    boolean existsByCorreo(String correo);
}
