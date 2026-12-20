package com.luisbaquiax.estudianteasignacion.enrollment.application.service.listcoursestudents;

import com.luisbaquiax.estudianteasignacion.course.application.api.ICourseLookup;
import com.luisbaquiax.estudianteasignacion.enrollment.application.port.in.listcoursestudents.ListCourseStudentsQuery;
import com.luisbaquiax.estudianteasignacion.enrollment.application.port.in.listcoursestudents.ListCourseStudentsUseCase;
import com.luisbaquiax.estudianteasignacion.enrollment.application.port.in.listcoursestudents.CourseStudentResult;
import com.luisbaquiax.estudianteasignacion.enrollment.application.port.out.EnrollmentRepository;
import com.luisbaquiax.estudianteasignacion.shared.domain.exception.ResourceNotFoundException;
import com.luisbaquiax.estudianteasignacion.student.application.api.IStudentLookup;
import com.luisbaquiax.estudianteasignacion.student.application.api.StudentSummary;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ListCourseStudentsService implements ListCourseStudentsUseCase {

    private final ICourseLookup courses;
    private final IStudentLookup students;
    private final EnrollmentRepository enrollments;

    @Override
    @Transactional(readOnly = true)
    public List<CourseStudentResult> execute(ListCourseStudentsQuery query) {
        if (query.from().isAfter(query.to()))
            throw new IllegalArgumentException("La fecha inicial no puede ser posterior a la fecha final");

        var course = courses.findSummaryByCode(query.code())
                .orElseThrow(() -> new ResourceNotFoundException("Curso no encontrado"));
        var assignedStudents = enrollments.findByCourseIdAndDate(
                course.id(),
                query.from(),
                query.to()
        );
        Map<Long, StudentSummary> summaries = students.findSummariesByIds(assignedStudents.stream()
                        .map(enrollment -> enrollment.studentId())
                        .toList())
                .stream()
                .collect(Collectors.toMap(summary -> summary.id(), Function.identity()));

        return assignedStudents.stream()
                .map(enrollment -> {
                    var student = summaries.get(enrollment.studentId());
                    return new CourseStudentResult(
                            student.id(),
                            student.carne(),
                            student.nombre(),
                            student.correo(),
                            enrollment.fechaAsignacion()
                    );
                })
                .toList();
    }
}
