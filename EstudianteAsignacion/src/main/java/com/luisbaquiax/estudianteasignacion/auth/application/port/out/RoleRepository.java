package com.luisbaquiax.estudianteasignacion.auth.application.port.out;

import com.luisbaquiax.estudianteasignacion.auth.domain.Role;
import com.luisbaquiax.estudianteasignacion.auth.domain.RoleName;
import java.util.Optional;

public interface RoleRepository {

    Optional<Role> findByName(RoleName name);
}
