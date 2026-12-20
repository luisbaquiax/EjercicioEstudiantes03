package com.luisbaquiax.estudianteasignacion.auth.infrastructure.adapter.out.persistence;

import com.luisbaquiax.estudianteasignacion.auth.domain.RoleName;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleJpaRepository extends JpaRepository<RoleEntity, Long> {

    Optional<RoleEntity> findByName(RoleName name);
}
