package com.luisbaquiax.estudianteasignacion.course.usecases.register.http;

import com.luisbaquiax.estudianteasignacion.course.usecases.register.application.RegisterCourseUseCase;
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
class RegisterCourseEndpoint {

    private final RegisterCourseUseCase useCase;

    @Operation(summary = "Registrar curso", responses = {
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
                    description = "Falta el permiso courses:write",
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
    @PostMapping("/api/courses")
    ResponseEntity<RegisterCourseResponse> execute(
            @Valid @RequestBody RegisterCourseRequest request) {
        var result = useCase.execute(RegisterCourseHttpMapper.toCommand(request));

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(RegisterCourseHttpMapper.toResponse(result));
    }
}
