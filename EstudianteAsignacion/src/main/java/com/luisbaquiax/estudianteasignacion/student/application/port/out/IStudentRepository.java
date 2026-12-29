package com.luisbaquiax.estudianteasignacion.student.application.port.out;

import com.luisbaquiax.estudianteasignacion.student.domain.models.Student;
import java.util.List;

public interface IStudentRepository {

    boolean existsByCarne(String carne);

    boolean existsByCorreo(String correo);

    boolean existsById(Long id);

    Student save(Student student);

    List<Student> findAllById(List<Long> ids);
}
