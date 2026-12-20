package com.luisbaquiax.estudianteasignacion.enrollment.application.port.in.liststudentcourses;

import java.util.List;

public interface ListStudentCoursesUseCase {
    List<StudentCourseResult> execute(ListStudentCoursesQuery query);
}
