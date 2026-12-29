package com.luisbaquiax.estudianteasignacion.auth.application.port.out;

import com.luisbaquiax.estudianteasignacion.auth.domain.models.Role;
import com.luisbaquiax.estudianteasignacion.auth.domain.models.RoleName;
import java.util.Optional;

public interface IRoleRepository {

    Optional<Role> findByName(RoleName name);
}
