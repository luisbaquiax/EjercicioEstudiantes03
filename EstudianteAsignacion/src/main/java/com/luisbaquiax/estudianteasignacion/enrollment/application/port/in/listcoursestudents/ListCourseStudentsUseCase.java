package com.luisbaquiax.estudianteasignacion.enrollment.application.port.in.listcoursestudents;

import java.util.List;
public interface ListCourseStudentsUseCase {
    List<CourseStudentResult> execute(ListCourseStudentsQuery query);
}
