package com.luisbaquiax.estudianteasignacion.auth.infrastructure.persistence.adapters;

import com.luisbaquiax.estudianteasignacion.auth.application.port.out.IRoleRepository;
import com.luisbaquiax.estudianteasignacion.auth.domain.models.Role;
import com.luisbaquiax.estudianteasignacion.auth.domain.models.RoleName;
import com.luisbaquiax.estudianteasignacion.auth.infrastructure.persistence.mappers.RolePersistenceMapper;
import com.luisbaquiax.estudianteasignacion.auth.infrastructure.persistence.repositories.RoleJpaRepository;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
class RolePersistenceAdapter implements IRoleRepository {

    private final RoleJpaRepository repository;

    @Override
    public Optional<Role> findByName(RoleName name) {
        return repository.findByName(name).map(RolePersistenceMapper::toDomain);
    }
}
