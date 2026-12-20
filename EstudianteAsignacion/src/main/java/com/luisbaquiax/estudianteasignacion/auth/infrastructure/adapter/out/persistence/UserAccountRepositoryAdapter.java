package com.luisbaquiax.estudianteasignacion.auth.infrastructure.adapter.out.persistence;

import com.luisbaquiax.estudianteasignacion.auth.application.port.out.UserAccountRepository;
import com.luisbaquiax.estudianteasignacion.auth.domain.UserAccount;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class UserAccountRepositoryAdapter implements UserAccountRepository {

    private final UserAccountJpaRepository repository;

    @Override
    public Optional<UserAccount> findByUsername(String username) {
        return repository.findByUsername(username).map(this::map);
    }

    @Override
    public UserAccount save(UserAccount account) {
        var entity = new UserAccountEntity();
        entity.username = account.username();
        entity.passwordHash = account.passwordHash();
        entity.role = account.role();
        entity.permissions = new HashSet<>(account.permissions());
        return map(repository.save(entity));
    }

    private UserAccount map(UserAccountEntity entity) {
        return new UserAccount(
                entity.id,
                entity.username,
                entity.passwordHash,
                entity.role,
                Set.copyOf(entity.permissions)
        );
    }
}
