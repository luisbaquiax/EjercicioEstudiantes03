package com.luisbaquiax.estudianteasignacion.auth.infrastructure.persistence.mappers;

import com.luisbaquiax.estudianteasignacion.auth.domain.models.UserAccount;
import com.luisbaquiax.estudianteasignacion.auth.infrastructure.persistence.entities.RoleJpaEntity;
import com.luisbaquiax.estudianteasignacion.auth.infrastructure.persistence.entities.UserAccountJpaEntity;

public final class UserAccountPersistenceMapper {

    private UserAccountPersistenceMapper() {
    }

    /** El rol llega ya resuelto como entidad, porque la cuenta solo guarda su referencia. */
    public static UserAccountJpaEntity toEntity(UserAccount account, RoleJpaEntity role) {
        var entity = new UserAccountJpaEntity();
        entity.id = account.id();
        entity.username = account.username();
        entity.passwordHash = account.passwordHash();
        entity.role = role;
        return entity;
    }

    public static UserAccount toDomain(UserAccountJpaEntity entity) {
        return new UserAccount(
                entity.id,
                entity.username,
                entity.passwordHash,
                RolePersistenceMapper.toDomain(entity.role)
        );
    }
}
