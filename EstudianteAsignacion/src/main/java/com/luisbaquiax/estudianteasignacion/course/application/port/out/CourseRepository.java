package com.luisbaquiax.estudianteasignacion.course.application.port.out;

import com.luisbaquiax.estudianteasignacion.course.domain.Course;

import java.util.Optional;
import java.util.List;

public interface CourseRepository {
    boolean existsByCodigo(String codigo);

    Course save(Course course);

    List<Course> findAll();

    Optional<Course> findByIdForUpdate(Long id);

    boolean decrementAvailable(Long id);

}
