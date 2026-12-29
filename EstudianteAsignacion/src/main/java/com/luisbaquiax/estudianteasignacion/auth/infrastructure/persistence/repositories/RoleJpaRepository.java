package com.luisbaquiax.estudianteasignacion.auth.infrastructure.persistence.repositories;

import com.luisbaquiax.estudianteasignacion.auth.domain.models.RoleName;
import com.luisbaquiax.estudianteasignacion.auth.infrastructure.persistence.entities.RoleJpaEntity;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleJpaRepository extends JpaRepository<RoleJpaEntity, Long> {

    Optional<RoleJpaEntity> findByName(RoleName name);
}
