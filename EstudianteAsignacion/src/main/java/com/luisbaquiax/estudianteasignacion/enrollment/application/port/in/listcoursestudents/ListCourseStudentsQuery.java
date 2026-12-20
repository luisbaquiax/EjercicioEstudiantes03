package com.luisbaquiax.estudianteasignacion.enrollment.application.port.in.listcoursestudents;
import java.time.LocalDate;
public record ListCourseStudentsQuery(String code, LocalDate from, LocalDate to) {}
