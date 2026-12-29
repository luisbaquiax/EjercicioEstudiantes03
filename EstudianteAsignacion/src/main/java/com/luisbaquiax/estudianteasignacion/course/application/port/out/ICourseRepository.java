package com.luisbaquiax.estudianteasignacion.course.application.port.out;

import com.luisbaquiax.estudianteasignacion.course.domain.models.Course;
import java.util.List;
import java.util.Optional;

public interface ICourseRepository {

    boolean existsByCodigo(String codigo);

    Course save(Course course);

    List<Course> findAll();

    Optional<Course> findByCodigo(String codigo);

    List<Course> findAllById(List<Long> ids);

    Optional<Course> findByIdForUpdate(Long id);

    boolean decrementAvailable(Long id);
}
