package com.luisbaquiax.estudianteasignacion.enrollment.application.service.assigncourse;

import com.luisbaquiax.estudianteasignacion.course.application.api.ICourseEnrollment;
import com.luisbaquiax.estudianteasignacion.enrollment.application.port.in.assigncourse.AssignCourseCommand;
import com.luisbaquiax.estudianteasignacion.enrollment.application.port.in.assigncourse.AssignCourseResult;
import com.luisbaquiax.estudianteasignacion.enrollment.application.port.in.assigncourse.AssignCourseUseCase;
import com.luisbaquiax.estudianteasignacion.enrollment.domain.Enrollment;
import com.luisbaquiax.estudianteasignacion.enrollment.application.port.out.EnrollmentRepository;
import com.luisbaquiax.estudianteasignacion.shared.domain.exception.BusinessRuleException;
import com.luisbaquiax.estudianteasignacion.shared.domain.exception.ResourceNotFoundException;
import com.luisbaquiax.estudianteasignacion.student.application.api.IStudentLookup;

import java.time.Clock;
import java.time.LocalDate;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AssignCourseService implements AssignCourseUseCase {
    private final IStudentLookup students;
    private final ICourseEnrollment courses;
    private final EnrollmentRepository enrollments;
    private final Clock clock;

    @Override
    @Transactional
    public AssignCourseResult execute(AssignCourseCommand command) {
        if (!students.existsById(command.studentId()))
            throw new ResourceNotFoundException("Estudiante no encontrado");

        if (enrollments.exists(command.studentId(), command.courseId()))
            throw new BusinessRuleException("COURSE_ALREADY_ASSIGNED", "El curso ya está asignado");

        courses.reserveSeat(command.courseId());

        var saved = enrollments.save(new Enrollment(
                null,
                command.studentId(),
                command.courseId(),
                LocalDate.now(clock)
        ));

        return new AssignCourseResult(
                saved.id(),
                saved.studentId(),
                saved.courseId(),
                saved.fechaAsignacion()
        );
    }
}
