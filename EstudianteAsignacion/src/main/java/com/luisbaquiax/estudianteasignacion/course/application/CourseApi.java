package com.luisbaquiax.estudianteasignacion.course.application;

import com.luisbaquiax.estudianteasignacion.course.application.api.CourseSummary;
import com.luisbaquiax.estudianteasignacion.course.application.api.ICourseEnrollment;
import com.luisbaquiax.estudianteasignacion.course.application.api.ICourseLookup;
import com.luisbaquiax.estudianteasignacion.course.application.port.out.ICourseRepository;
import com.luisbaquiax.estudianteasignacion.course.domain.models.Course;
import com.luisbaquiax.estudianteasignacion.shared.domain.exception.BusinessRuleException;
import com.luisbaquiax.estudianteasignacion.shared.domain.exception.ResourceNotFoundException;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Implementa la consulta de cursos y la reserva de cupo que publica el módulo. */
@Service
@RequiredArgsConstructor
class CourseApi implements ICourseLookup, ICourseEnrollment {

    private final ICourseRepository courses;

    @Override
    @Transactional(readOnly = true)
    public Optional<CourseSummary> findSummaryByCode(String code) {
        return courses.findByCodigo(code).map(CourseApi::toSummary);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CourseSummary> findSummariesByIds(List<Long> ids) {
        return courses.findAllById(ids).stream()
                .map(CourseApi::toSummary)
                .toList();
    }

    @Override
    @Transactional
    public void reserveSeat(Long courseId) {
        var course = courses.findByIdForUpdate(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Curso no encontrado"));

        if (!courses.decrementAvailable(course.id()))
            throw new BusinessRuleException("COURSE_FULL", "El curso no tiene cupo");
    }

    private static CourseSummary toSummary(Course course) {
        return new CourseSummary(course.id(), course.codigo(), course.nombre(), course.cupo());
    }
}
