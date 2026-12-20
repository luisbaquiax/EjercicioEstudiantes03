package com.luisbaquiax.estudianteasignacion.student.infrastructure.adapter.in.web.register;

import com.luisbaquiax.estudianteasignacion.student.application.port.in.register.RegisterStudentCommand;
import com.luisbaquiax.estudianteasignacion.student.application.port.in.register.RegisterStudentUseCase;

import lombok.RequiredArgsConstructor;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class RegisterStudentEndpoint {
    private final RegisterStudentUseCase useCase;


    @Operation(summary = "Registrar estudiante",
        responses =
        {
            @ApiResponse(responseCode = "201", description = "Creado")
            ,
                @ApiResponse(
                        responseCode = "401",
                        description = "Token ausente o inválido",
                        content = @Content(
                                mediaType = "application/problem+json",
                                schema = @Schema(implementation = ProblemDetail.class)
                        )
                ),
                @ApiResponse(
                        responseCode = "403",
                        description = "Falta el permiso students:write",
                        content = @Content(
                                mediaType = "application/problem+json",
                                schema = @Schema(implementation = ProblemDetail.class)
                        )
                ),
                @ApiResponse(
                        responseCode = "400",
                        description = "Entrada inválida",
                        content = @Content(
                                mediaType = "application/problem+json",
                                schema = @Schema(implementation = ProblemDetail.class)
                        )
                ),
                @ApiResponse(
                        responseCode = "409",
                        description = "Ya existe",
                        content = @Content(
                                mediaType = "application/problem+json",
                                schema = @Schema(implementation = ProblemDetail.class)
                        )
                ),
                @ApiResponse(
                        responseCode = "500",
                        description = "Error interno",
                        content = @Content(
                                mediaType = "application/problem+json",
                                schema = @Schema(implementation = ProblemDetail.class)
                        )
                )
        })
    @PostMapping
    public ResponseEntity<RegisterStudentResponse> execute(
            @Valid @RequestBody RegisterStudentRequest request
    ) {
        var result = useCase.execute(new RegisterStudentCommand(
                request.carne(),
                request.nombre(),
                request.correo()
        ));

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new RegisterStudentResponse(
                        result.id(),
                        result.carne(),
                        result.nombre(),
                        result.correo()
                ));
    }
}
