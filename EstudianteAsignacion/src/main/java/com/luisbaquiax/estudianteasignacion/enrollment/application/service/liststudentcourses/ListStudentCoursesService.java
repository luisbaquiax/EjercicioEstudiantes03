package com.luisbaquiax.estudianteasignacion.enrollment.application.service.liststudentcourses;

import com.luisbaquiax.estudianteasignacion.course.application.api.ICourseLookup;
import com.luisbaquiax.estudianteasignacion.enrollment.application.port.in.liststudentcourses.ListStudentCoursesQuery;
import com.luisbaquiax.estudianteasignacion.enrollment.application.port.in.liststudentcourses.ListStudentCoursesUseCase;
import com.luisbaquiax.estudianteasignacion.enrollment.application.port.in.liststudentcourses.StudentCourseResult;
import com.luisbaquiax.estudianteasignacion.enrollment.application.port.out.EnrollmentRepository;
import com.luisbaquiax.estudianteasignacion.shared.domain.exception.ResourceNotFoundException;
import com.luisbaquiax.estudianteasignacion.student.application.api.IStudentLookup;

import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ListStudentCoursesService implements ListStudentCoursesUseCase {
    private final IStudentLookup students;
    private final ICourseLookup courses;
    private final EnrollmentRepository enrollments;

    @Override
    @Transactional(readOnly = true)
    public List<StudentCourseResult> execute(ListStudentCoursesQuery query) {
        if (!students.existsById(query.studentId())) {
            throw new ResourceNotFoundException("Estudiante no encontrado");
        }

        return courses.findSummariesByIds(enrollments.findByStudentId(query.studentId())
                .stream()
                .map(enrollment -> enrollment.courseId())
                .toList())
                .stream()
                .map(course -> new StudentCourseResult(
                        course.id(),
                        course.codigo(),
                        course.nombre(),
                        course.cupo()
                ))
                .toList();
    }
}
