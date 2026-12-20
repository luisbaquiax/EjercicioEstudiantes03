package com.luisbaquiax.estudianteasignacion.auth.infrastructure.config;

import com.luisbaquiax.estudianteasignacion.auth.application.port.out.PasswordHasher;
import com.luisbaquiax.estudianteasignacion.auth.application.port.out.UserAccountRepository;
import com.luisbaquiax.estudianteasignacion.auth.domain.Role;
import com.luisbaquiax.estudianteasignacion.auth.domain.UserAccount;
import com.luisbaquiax.estudianteasignacion.shared.application.api.security.Permissions;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.stereotype.Component;

/** Crea las cuentas iniciales al arrancar, solo si todavía no existen. */
@Component
@EnableConfigurationProperties(InitialUsersProperties.class)
@RequiredArgsConstructor
public class InitialUsersLoader implements ApplicationRunner {

    private final InitialUsersProperties properties;
    private final UserAccountRepository accounts;
    private final PasswordHasher passwords;

    @Override
    public void run(ApplicationArguments args) {
        create(properties.admin(), Role.ADMIN, Set.of(Permissions.COURSES_WRITE));
        create(properties.reader(), Role.READER, Set.of());
    }

    private void create(
            InitialUsersProperties.Credentials credentials,
            Role role,
            Set<String> permissions) {

        if (accounts.findByUsername(credentials.username()).isPresent())
            return;

        accounts.save(new UserAccount(
                null,
                credentials.username(),
                passwords.hash(credentials.password()),
                role,
                permissions
        ));
    }
}
