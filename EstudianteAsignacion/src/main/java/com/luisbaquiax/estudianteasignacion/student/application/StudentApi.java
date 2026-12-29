package com.luisbaquiax.estudianteasignacion.student.application;

import com.luisbaquiax.estudianteasignacion.student.application.api.IStudentLookup;
import com.luisbaquiax.estudianteasignacion.student.application.api.StudentSummary;
import com.luisbaquiax.estudianteasignacion.student.application.port.out.IStudentRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Implementa la consulta de estudiantes que publica el módulo. */
@Service
@RequiredArgsConstructor
class StudentApi implements IStudentLookup {

    private final IStudentRepository students;

    @Override
    @Transactional(readOnly = true)
    public boolean existsById(Long id) {
        return students.existsById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<StudentSummary> findSummariesByIds(List<Long> ids) {
        return students.findAllById(ids).stream()
                .map(student -> new StudentSummary(
                        student.id(),
                        student.carne(),
                        student.nombre(),
                        student.correo()))
                .toList();
    }
}
