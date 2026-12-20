package com.luisbaquiax.estudianteasignacion.auth.application.port.out;

import com.luisbaquiax.estudianteasignacion.auth.domain.UserAccount;
import java.util.Optional;

public interface UserAccountRepository {

    Optional<UserAccount> findByUsername(String username);

    UserAccount save(UserAccount account);
}
