package com.luisbaquiax.estudianteasignacion.auth.infrastructure.adapter.out.persistence;

import com.luisbaquiax.estudianteasignacion.auth.application.port.out.RoleRepository;
import com.luisbaquiax.estudianteasignacion.auth.domain.Role;
import com.luisbaquiax.estudianteasignacion.auth.domain.RoleName;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class RoleRepositoryAdapter implements RoleRepository {

    private final RoleJpaRepository repository;

    @Override
    public Optional<Role> findByName(RoleName name) {
        return repository.findByName(name).map(RoleEntity::toDomain);
    }
}
