package com.luisbaquiax.estudianteasignacion.course.infrastructure.adapter.out.persistence;

import com.luisbaquiax.estudianteasignacion.course.application.api.CourseSummary;
import com.luisbaquiax.estudianteasignacion.course.application.api.ICourseLookup;
import com.luisbaquiax.estudianteasignacion.course.domain.Course;
import com.luisbaquiax.estudianteasignacion.course.application.port.out.CourseRepository;
import com.luisbaquiax.estudianteasignacion.shared.domain.exception.DuplicateResourceException;
import lombok.RequiredArgsConstructor;

import java.util.Optional;
import java.util.List;

import org.springframework.stereotype.Repository;
import org.springframework.dao.DataIntegrityViolationException;

@Repository
@RequiredArgsConstructor
public class CourseRepositoryAdapter implements CourseRepository, ICourseLookup {
    private final CourseJpaRepository repository;

    public boolean existsByCodigo(String value) {
        return repository.existsByCodigo(value);
    }

    public Course save(Course value) {
        var courseEntity = new CourseEntity();
        courseEntity.codigo = value.codigo();
        courseEntity.nombre = value.nombre();
        courseEntity.cupo = value.cupo();
        courseEntity.lugaresDisponibles = value.cupo();
        try {
            return map(repository.saveAndFlush(courseEntity));
        } catch (DataIntegrityViolationException exception) {
            throw new DuplicateResourceException("codigo ya registrado");
        }
    }

    public Optional<Course> findByIdForUpdate(Long id) {
        return repository.findByIdForUpdate(id).map(this::map);
    }

    public List<Course> findAll() {
        return repository.findAll().stream().map(this::map).toList();
    }

    public boolean decrementAvailable(Long id) {
        return repository.decrementAvailable(id) == 1;
    }

    @Override
    public Optional<CourseSummary> findSummaryByCode(String code) {
        return repository.findByCodigo(code)
                .map(entity -> new CourseSummary(
                        entity.id,
                        entity.codigo,
                        entity.nombre,
                        entity.cupo
                ));
    }

    @Override
    public List<CourseSummary> findSummariesByIds(List<Long> ids) {
        return repository.findAllById(ids).stream()
                .map(entity -> new CourseSummary(
                        entity.id,
                        entity.codigo,
                        entity.nombre,
                        entity.cupo
                ))
                .toList();
    }

    private Course map(CourseEntity entity) {
        return new Course(entity.id, entity.codigo, entity.nombre, entity.cupo);
    }
}
