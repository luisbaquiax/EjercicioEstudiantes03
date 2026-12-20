package com.luisbaquiax.estudianteasignacion.student.infrastructure.adapter.out.persistence;

import com.luisbaquiax.estudianteasignacion.shared.domain.exception.DuplicateResourceException;
import com.luisbaquiax.estudianteasignacion.student.application.api.IStudentLookup;
import com.luisbaquiax.estudianteasignacion.student.application.api.StudentSummary;
import com.luisbaquiax.estudianteasignacion.student.domain.Student;
import com.luisbaquiax.estudianteasignacion.student.application.port.out.StudentRepository;

import lombok.RequiredArgsConstructor;

import java.util.Optional;
import java.util.List;

import org.springframework.stereotype.Repository;
import org.springframework.dao.DataIntegrityViolationException;

@Repository
@RequiredArgsConstructor
public class StudentRepositoryAdapter implements StudentRepository, IStudentLookup {
    private final StudentJpaRepository repository;


    public boolean existsByCarne(String value) {
        return repository.existsByCarne(value);
    }

    public boolean existsByCorreo(String value) {
        return repository.existsByCorreo(value);
    }

    public Student save(Student value) {
        var entity = new StudentEntity();
        entity.carne = value.carne();
        entity.nombre = value.nombre();
        entity.correo = value.correo();
        try {
            return map(repository.saveAndFlush(entity));
        } catch (DataIntegrityViolationException exception) {
            throw new DuplicateResourceException("El carné o el correo ya está registrado");
        }
    }

    public Optional<Student> findById(Long id) {
        return repository.findById(id).map(this::map);
    }

    @Override
    public boolean existsById(Long id) {
        return repository.existsById(id);
    }

    @Override
    public List<StudentSummary> findSummariesByIds(List<Long> ids) {
        return repository.findAllById(ids).stream()
                .map(entity -> new StudentSummary(
                        entity.id,
                        entity.carne,
                        entity.nombre,
                        entity.correo
                ))
                .toList();
    }

    private Student map(StudentEntity entity) {
        return new Student(entity.id, entity.carne, entity.nombre, entity.correo);
    }
}
