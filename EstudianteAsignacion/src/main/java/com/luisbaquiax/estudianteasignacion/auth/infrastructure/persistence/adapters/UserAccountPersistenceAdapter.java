package com.luisbaquiax.estudianteasignacion.auth.infrastructure.persistence.adapters;

import com.luisbaquiax.estudianteasignacion.auth.application.port.out.IUserAccountRepository;
import com.luisbaquiax.estudianteasignacion.auth.domain.models.UserAccount;
import com.luisbaquiax.estudianteasignacion.auth.infrastructure.persistence.mappers.UserAccountPersistenceMapper;
import com.luisbaquiax.estudianteasignacion.auth.infrastructure.persistence.repositories.RoleJpaRepository;
import com.luisbaquiax.estudianteasignacion.auth.infrastructure.persistence.repositories.UserAccountJpaRepository;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
class UserAccountPersistenceAdapter implements IUserAccountRepository {

    private final UserAccountJpaRepository repository;
    private final RoleJpaRepository roles;

    @Override
    public boolean existsByUsername(String username) {
        return repository.existsByUsername(username);
    }

    @Override
    public Optional<UserAccount> findByUsername(String username) {
        return repository.findByUsername(username).map(UserAccountPersistenceMapper::toDomain);
    }

    @Override
    public void save(UserAccount account) {
        var role = roles.getReferenceById(account.role().id());
        repository.save(UserAccountPersistenceMapper.toEntity(account, role));
    }
}
