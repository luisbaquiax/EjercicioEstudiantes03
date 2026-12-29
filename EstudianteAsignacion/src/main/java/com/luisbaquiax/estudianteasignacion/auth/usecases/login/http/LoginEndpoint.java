package com.luisbaquiax.estudianteasignacion.auth.usecases.login.http;

import com.luisbaquiax.estudianteasignacion.auth.usecases.login.application.LoginUseCase;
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
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
class LoginEndpoint {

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
    @PostMapping("/api/auth/login")
    LoginResponse execute(@Valid @RequestBody LoginRequest request) {
        var result = useCase.execute(LoginHttpMapper.toCommand(request));

        return LoginHttpMapper.toResponse(result);
    }
}
