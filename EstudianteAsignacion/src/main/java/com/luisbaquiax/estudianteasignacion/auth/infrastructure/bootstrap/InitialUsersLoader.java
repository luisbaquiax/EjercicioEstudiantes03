package com.luisbaquiax.estudianteasignacion.auth.infrastructure.bootstrap;

import com.luisbaquiax.estudianteasignacion.auth.domain.models.RoleName;
import com.luisbaquiax.estudianteasignacion.auth.infrastructure.config.InitialUsersProperties;
import com.luisbaquiax.estudianteasignacion.auth.usecases.preload.application.PreloadUserCommand;
import com.luisbaquiax.estudianteasignacion.auth.usecases.preload.application.PreloadUserUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

/** Crea al arrancar las cuentas definidas en la configuración externa. */
@Component
@RequiredArgsConstructor
class InitialUsersLoader implements ApplicationRunner {

    private final InitialUsersProperties properties;
    private final PreloadUserUseCase preloadUser;

    @Override
    public void run(ApplicationArguments args) {
        preload(properties.admin(), RoleName.ADMIN);
        preload(properties.student(), RoleName.STUDENT);
    }

    private void preload(InitialUsersProperties.Credentials credentials, RoleName role) {
        preloadUser.execute(new PreloadUserCommand(
                credentials.username(),
                credentials.password(),
                role
        ));
    }
}
