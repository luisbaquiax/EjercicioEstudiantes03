package com.luisbaquiax.estudianteasignacion.shared.application.api.security;

/** Permisos que viajan en el claim {@code permissions} y se exigen con hasAuthority. */
public final class Permissions {

    public static final String COURSES_WRITE = "courses:write";
    public static final String STUDENTS_WRITE = "students:write";
    public static final String ENROLLMENTS_WRITE = "enrollments:write";

    private Permissions() {
    }
}
