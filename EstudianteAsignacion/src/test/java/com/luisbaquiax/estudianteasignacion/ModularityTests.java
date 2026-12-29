package com.luisbaquiax.estudianteasignacion;

import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;

/** Falla si un módulo usa algo de otro que no esté en su API pública. */
class ModularityTests {

    private final ApplicationModules modules =
            ApplicationModules.of(EstudianteAsignacionApplication.class);

    @Test
    void verifiesModuleBoundaries() {
        modules.verify();
    }
}
