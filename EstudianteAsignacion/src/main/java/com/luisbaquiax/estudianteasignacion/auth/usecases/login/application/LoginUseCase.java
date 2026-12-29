package com.luisbaquiax.estudianteasignacion.auth.usecases.login.application;

import com.luisbaquiax.estudianteasignacion.auth.application.port.out.IPasswordHasher;
import com.luisbaquiax.estudianteasignacion.auth.application.port.out.ITokenIssuer;
import com.luisbaquiax.estudianteasignacion.auth.application.port.out.IUserAccountRepository;
import com.luisbaquiax.estudianteasignacion.shared.domain.exception.InvalidCredentialsException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * Inicio de sesión con cuenta local.
 *
 * <p>Usuario inexistente y contraseña incorrecta responden lo mismo, para no revelar qué
 * cuentas existen.
 */
@Service
@RequiredArgsConstructor
public class LoginUseCase {

    private final IUserAccountRepository accounts;
    private final IPasswordHasher passwords;
    private final ITokenIssuer tokens;

    public LoginResult execute(LoginCommand command) {
        var account = accounts.findByUsername(command.username()).orElse(null);
        // Sin cuenta se compara igualmente, para que el tiempo de respuesta no la delate.
        if (account == null) {
            passwords.simulateMatch(command.password());
            throw new InvalidCredentialsException();
        }
        if (!passwords.matches(command.password(), account.passwordHash()))
            throw new InvalidCredentialsException();

        var token = tokens.issue(account);
        return new LoginResult(token.value(), token.expiresAt());
    }
}
