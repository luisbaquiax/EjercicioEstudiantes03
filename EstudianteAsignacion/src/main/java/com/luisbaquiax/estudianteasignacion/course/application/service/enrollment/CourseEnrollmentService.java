package com.luisbaquiax.estudianteasignacion.course.application.service.enrollment;

import com.luisbaquiax.estudianteasignacion.course.application.api.ICourseEnrollment;
import com.luisbaquiax.estudianteasignacion.course.application.port.out.CourseRepository;
import com.luisbaquiax.estudianteasignacion.shared.domain.exception.BusinessRuleException;
import com.luisbaquiax.estudianteasignacion.shared.domain.exception.ResourceNotFoundException;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CourseEnrollmentService implements ICourseEnrollment {
    private final CourseRepository repository;

    @Override
    @Transactional
    public void reserveSeat(Long courseId) {
        var course = repository.findByIdForUpdate(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Curso no encontrado"));

        if (!repository.decrementAvailable(course.id())) {
            throw new BusinessRuleException("COURSE_FULL", "El curso no tiene cupo");
        }
    }
}
