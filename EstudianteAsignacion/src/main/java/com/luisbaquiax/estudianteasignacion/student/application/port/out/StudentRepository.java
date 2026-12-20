package com.luisbaquiax.estudianteasignacion.student.application.port.out;

import com.luisbaquiax.estudianteasignacion.student.domain.Student;

import java.util.Optional;

public interface StudentRepository {
    boolean existsByCarne(String carne);

    boolean existsByCorreo(String correo);

    Student save(Student student);

    Optional<Student> findById(Long id);
}
