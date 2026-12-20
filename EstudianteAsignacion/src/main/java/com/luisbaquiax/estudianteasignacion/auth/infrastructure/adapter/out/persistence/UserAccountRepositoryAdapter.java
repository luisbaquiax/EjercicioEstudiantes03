package com.luisbaquiax.estudianteasignacion.auth.infrastructure.adapter.out.persistence;

import com.luisbaquiax.estudianteasignacion.auth.application.port.out.UserAccountRepository;
import com.luisbaquiax.estudianteasignacion.auth.domain.UserAccount;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class UserAccountRepositoryAdapter implements UserAccountRepository {

    private final UserAccountJpaRepository repository;
    private final RoleJpaRepository roles;

    @Override
    public Optional<UserAccount> findByUsername(String username) {
        return repository.findByUsername(username).map(this::map);
    }

    @Override
    public void save(UserAccount account) {
        var entity = new UserAccountEntity();
        entity.username = account.username();
        entity.passwordHash = account.passwordHash();
        entity.role = roles.getReferenceById(account.role().id());
        repository.save(entity);
    }

    private UserAccount map(UserAccountEntity entity) {
        return new UserAccount(
                entity.id,
                entity.username,
                entity.passwordHash,
                entity.role.toDomain()
        );
    }
}
