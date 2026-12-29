package com.luisbaquiax.estudianteasignacion.course.application.api;

/** La reserva de cupo pertenece a course; otros módulos la solicitan por aquí. */
public interface ICourseEnrollment {

    void reserveSeat(Long courseId);
}
