package com.luisbaquiax.estudianteasignacion.auth.infrastructure.persistence.repositories;

import com.luisbaquiax.estudianteasignacion.auth.infrastructure.persistence.entities.UserAccountJpaEntity;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserAccountJpaRepository extends JpaRepository<UserAccountJpaEntity, Long> {

    boolean existsByUsername(String username);

    Optional<UserAccountJpaEntity> findByUsername(String username);
}
