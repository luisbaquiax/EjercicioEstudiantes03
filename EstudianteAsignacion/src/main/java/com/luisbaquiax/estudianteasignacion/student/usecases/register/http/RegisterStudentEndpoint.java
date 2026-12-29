package com.luisbaquiax.estudianteasignacion.student.usecases.register.http;

import com.luisbaquiax.estudianteasignacion.student.usecases.register.application.RegisterStudentUseCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
class RegisterStudentEndpoint {

    private final RegisterStudentUseCase useCase;

    @Operation(summary = "Registrar estudiante", responses = {
            @ApiResponse(responseCode = "201", description = "Creado"),
            @ApiResponse(
                    responseCode = "400",
                    description = "Entrada inválida",
                    content = @Content(
                            mediaType = "application/problem+json",
                            schema = @Schema(implementation = ProblemDetail.class))),
            @ApiResponse(
                    responseCode = "401",
                    description = "Token ausente o inválido",
                    content = @Content(
                            mediaType = "application/problem+json",
                            schema = @Schema(implementation = ProblemDetail.class))),
            @ApiResponse(
                    responseCode = "403",
                    description = "Falta el permiso students:write",
                    content = @Content(
                            mediaType = "application/problem+json",
                            schema = @Schema(implementation = ProblemDetail.class))),
            @ApiResponse(
                    responseCode = "409",
                    description = "Ya existe",
                    content = @Content(
                            mediaType = "application/problem+json",
                            schema = @Schema(implementation = ProblemDetail.class))),
            @ApiResponse(
                    responseCode = "500",
                    description = "Error interno",
                    content = @Content(
                            mediaType = "application/problem+json",
                            schema = @Schema(implementation = ProblemDetail.class)))
    })
    @PostMapping("/api/students")
    ResponseEntity<RegisterStudentResponse> execute(
            @Valid @RequestBody RegisterStudentRequest request) {
        var result = useCase.execute(RegisterStudentHttpMapper.toCommand(request));

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(RegisterStudentHttpMapper.toResponse(result));
    }
}
