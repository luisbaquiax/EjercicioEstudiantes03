package com.luisbaquiax.estudianteasignacion.course.infrastructure.persistence.adapters;

import com.luisbaquiax.estudianteasignacion.course.application.port.out.ICourseRepository;
import com.luisbaquiax.estudianteasignacion.course.domain.models.Course;
import com.luisbaquiax.estudianteasignacion.course.infrastructure.persistence.mappers.CoursePersistenceMapper;
import com.luisbaquiax.estudianteasignacion.course.infrastructure.persistence.repositories.CourseJpaRepository;
import com.luisbaquiax.estudianteasignacion.shared.domain.exception.DuplicateResourceException;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
class CoursePersistenceAdapter implements ICourseRepository {

    private final CourseJpaRepository repository;

    @Override
    public boolean existsByCodigo(String codigo) {
        return repository.existsByCodigo(codigo);
    }

    @Override
    public Course save(Course course) {
        try {
            var saved = repository.saveAndFlush(CoursePersistenceMapper.toNewEntity(course));
            return CoursePersistenceMapper.toDomain(saved);
        } catch (DataIntegrityViolationException exception) {
            throw new DuplicateResourceException("codigo ya registrado");
        }
    }

    @Override
    public List<Course> findAll() {
        return repository.findAll().stream()
                .map(CoursePersistenceMapper::toDomain)
                .toList();
    }

    @Override
    public Optional<Course> findByCodigo(String codigo) {
        return repository.findByCodigo(codigo).map(CoursePersistenceMapper::toDomain);
    }

    @Override
    public List<Course> findAllById(List<Long> ids) {
        return repository.findAllById(ids).stream()
                .map(CoursePersistenceMapper::toDomain)
                .toList();
    }

    @Override
    public Optional<Course> findByIdForUpdate(Long id) {
        return repository.findByIdForUpdate(id).map(CoursePersistenceMapper::toDomain);
    }

    @Override
    public boolean decrementAvailable(Long id) {
        return repository.decrementAvailable(id) == 1;
    }
}
