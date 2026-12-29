package com.luisbaquiax.estudianteasignacion.auth.infrastructure.persistence.mappers;

import com.luisbaquiax.estudianteasignacion.auth.domain.models.Role;
import com.luisbaquiax.estudianteasignacion.auth.infrastructure.persistence.entities.RoleJpaEntity;
import java.util.Set;

public final class RolePersistenceMapper {

    private RolePersistenceMapper() {
    }

    public static Role toDomain(RoleJpaEntity entity) {
        return new Role(entity.id, entity.name, Set.copyOf(entity.permissions));
    }
}
