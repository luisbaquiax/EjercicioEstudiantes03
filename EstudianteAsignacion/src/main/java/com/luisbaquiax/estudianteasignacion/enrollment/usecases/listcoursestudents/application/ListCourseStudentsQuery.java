package com.luisbaquiax.estudianteasignacion.enrollment.usecases.listcoursestudents.application;

import java.time.LocalDate;

public record ListCourseStudentsQuery(String code, LocalDate from, LocalDate to) {
}
