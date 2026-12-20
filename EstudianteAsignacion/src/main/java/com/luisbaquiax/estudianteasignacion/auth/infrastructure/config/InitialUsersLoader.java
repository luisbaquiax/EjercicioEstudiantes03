package com.luisbaquiax.estudianteasignacion.auth.infrastructure.config;

import com.luisbaquiax.estudianteasignacion.auth.application.port.out.PasswordHasher;
import com.luisbaquiax.estudianteasignacion.auth.application.port.out.RoleRepository;
import com.luisbaquiax.estudianteasignacion.auth.application.port.out.UserAccountRepository;
import com.luisbaquiax.estudianteasignacion.auth.domain.RoleName;
import com.luisbaquiax.estudianteasignacion.auth.domain.UserAccount;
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
    private final RoleRepository roles;
    private final PasswordHasher passwords;

    @Override
    public void run(ApplicationArguments args) {
        create(properties.admin(), RoleName.ADMIN);
        create(properties.student(), RoleName.STUDENT);
    }

    private void create(InitialUsersProperties.Credentials credentials, RoleName roleName) {
        if (accounts.findByUsername(credentials.username()).isPresent())
            return;

        var role = roles.findByName(roleName)
                .orElseThrow(() -> new IllegalStateException("Falta el rol " + roleName));
        accounts.save(new UserAccount(
                null,
                credentials.username(),
                passwords.hash(credentials.password()),
                role
        ));
    }
}
