package com.luisbaquiax.estudianteasignacion.student.infrastructure.persistence.adapters;

import com.luisbaquiax.estudianteasignacion.shared.domain.exception.DuplicateResourceException;
import com.luisbaquiax.estudianteasignacion.student.application.port.out.IStudentRepository;
import com.luisbaquiax.estudianteasignacion.student.domain.models.Student;
import com.luisbaquiax.estudianteasignacion.student.infrastructure.persistence.mappers.StudentPersistenceMapper;
import com.luisbaquiax.estudianteasignacion.student.infrastructure.persistence.repositories.StudentJpaRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
class StudentPersistenceAdapter implements IStudentRepository {

    private final StudentJpaRepository repository;

    @Override
    public boolean existsByCarne(String carne) {
        return repository.existsByCarne(carne);
    }

    @Override
    public boolean existsByCorreo(String correo) {
        return repository.existsByCorreo(correo);
    }

    @Override
    public boolean existsById(Long id) {
        return repository.existsById(id);
    }

    @Override
    public Student save(Student student) {
        try {
            var saved = repository.saveAndFlush(StudentPersistenceMapper.toEntity(student));
            return StudentPersistenceMapper.toDomain(saved);
        } catch (DataIntegrityViolationException exception) {
            throw new DuplicateResourceException("El carné o el correo ya está registrado");
        }
    }

    @Override
    public List<Student> findAllById(List<Long> ids) {
        return repository.findAllById(ids).stream()
                .map(StudentPersistenceMapper::toDomain)
                .toList();
    }
}
