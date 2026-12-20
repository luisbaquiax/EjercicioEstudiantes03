package com.luisbaquiax.estudianteasignacion.auth.application.service.login;

import com.luisbaquiax.estudianteasignacion.auth.application.port.in.login.LoginCommand;
import com.luisbaquiax.estudianteasignacion.auth.application.port.in.login.LoginResult;
import com.luisbaquiax.estudianteasignacion.auth.application.port.in.login.LoginUseCase;
import com.luisbaquiax.estudianteasignacion.auth.application.port.out.PasswordHasher;
import com.luisbaquiax.estudianteasignacion.auth.application.port.out.TokenIssuer;
import com.luisbaquiax.estudianteasignacion.auth.application.port.out.UserAccountRepository;
import com.luisbaquiax.estudianteasignacion.shared.domain.exception.InvalidCredentialsException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LoginService implements LoginUseCase {

    private final UserAccountRepository accounts;
    private final PasswordHasher passwords;
    private final TokenIssuer tokens;

    /** El error es el mismo si falla el usuario o la contraseña, para no revelar cuentas. */
    @Override
    public LoginResult execute(LoginCommand command) {
        var account = accounts.findByUsername(command.username()).orElse(null);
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
