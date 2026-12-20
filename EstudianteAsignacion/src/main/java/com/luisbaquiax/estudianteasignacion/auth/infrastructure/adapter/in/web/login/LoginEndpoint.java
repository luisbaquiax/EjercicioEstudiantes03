package com.luisbaquiax.estudianteasignacion.auth.infrastructure.adapter.in.web.login;

import com.luisbaquiax.estudianteasignacion.auth.application.port.in.login.LoginCommand;
import com.luisbaquiax.estudianteasignacion.auth.application.port.in.login.LoginUseCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirements;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth/login")
@RequiredArgsConstructor
public class LoginEndpoint {

    private final LoginUseCase useCase;

    @Operation(summary = "Iniciar sesión", responses = {
            @ApiResponse(responseCode = "200", description = "Token emitido"),
            @ApiResponse(
                    responseCode = "400",
                    description = "Entrada inválida",
                    content = @Content(
                            mediaType = "application/problem+json",
                            schema = @Schema(implementation = ProblemDetail.class))),
            @ApiResponse(
                    responseCode = "401",
                    description = "Credenciales incorrectas",
                    content = @Content(
                            mediaType = "application/problem+json",
                            schema = @Schema(implementation = ProblemDetail.class)))
    })
    @SecurityRequirements
    @PostMapping
    public LoginResponse execute(@Valid @RequestBody LoginRequest request) {
        var result = useCase.execute(new LoginCommand(request.username(), request.password()));

        return new LoginResponse(result.token(), "Bearer", result.expiresAt());
    }
}
