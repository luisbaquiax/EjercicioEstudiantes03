package com.luisbaquiax.estudianteasignacion.auth.application.port.out;

import com.luisbaquiax.estudianteasignacion.auth.domain.models.UserAccount;
import java.util.Optional;

public interface IUserAccountRepository {

    boolean existsByUsername(String username);

    Optional<UserAccount> findByUsername(String username);

    void save(UserAccount account);
}
