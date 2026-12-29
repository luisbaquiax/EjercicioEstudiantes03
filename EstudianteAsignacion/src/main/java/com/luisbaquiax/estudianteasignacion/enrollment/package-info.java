/** Asignación de cursos; usa solo las API públicas de student y course. */
@ApplicationModule(
        displayName = "Enrollment",
        allowedDependencies = {"shared", "student :: api", "course :: api"})
package com.luisbaquiax.estudianteasignacion.enrollment;

import org.springframework.modulith.ApplicationModule;
