package com.luisbaquiax.estudianteasignacion.auth.usecases.preload.application;

import com.luisbaquiax.estudianteasignacion.auth.application.port.out.IPasswordHasher;
import com.luisbaquiax.estudianteasignacion.auth.application.port.out.IRoleRepository;
import com.luisbaquiax.estudianteasignacion.auth.application.port.out.IUserAccountRepository;
import com.luisbaquiax.estudianteasignacion.auth.domain.models.UserAccount;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Crea una cuenta inicial con su rol; si ya existe, no la modifica. */
@Service
@RequiredArgsConstructor
public class PreloadUserUseCase {

    private final IUserAccountRepository accounts;
    private final IRoleRepository roles;
    private final IPasswordHasher passwords;

    /** Devuelve {@code true} solo si creó la cuenta. */
    @Transactional
    public boolean execute(PreloadUserCommand command) {
        if (accounts.existsByUsername(command.username()))
            return false;

        var role = roles.findByName(command.role())
                .orElseThrow(() -> new IllegalStateException("Falta el rol " + command.role()));
        accounts.save(new UserAccount(
                null,
                command.username(),
                passwords.hash(command.password()),
                role
        ));
        return true;
    }
}
