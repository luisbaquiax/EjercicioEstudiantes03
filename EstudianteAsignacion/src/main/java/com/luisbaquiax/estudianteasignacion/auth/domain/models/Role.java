package com.luisbaquiax.estudianteasignacion.auth.domain.models;

import java.util.Set;

/** Agrupa los permisos que reciben todas las cuentas con este rol. */
public record Role(Long id, RoleName name, Set<String> permissions) {
}
