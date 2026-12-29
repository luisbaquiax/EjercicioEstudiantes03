package com.luisbaquiax.estudianteasignacion.enrollment.usecases.assigncourse.http;

import com.luisbaquiax.estudianteasignacion.enrollment.usecases.assigncourse.application.AssignCourseUseCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
class AssignCourseEndpoint {

    private final AssignCourseUseCase useCase;

    @Operation(summary = "Asignar curso", responses = {
            @ApiResponse(responseCode = "201", description = "Asignado"),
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
                    description = "Falta el permiso enrollments:write",
                    content = @Content(
                            mediaType = "application/problem+json",
                            schema = @Schema(implementation = ProblemDetail.class))),
            @ApiResponse(
                    responseCode = "404",
                    description = "Recurso inexistente",
                    content = @Content(
                            mediaType = "application/problem+json",
                            schema = @Schema(implementation = ProblemDetail.class))),
            @ApiResponse(
                    responseCode = "409",
                    description = "Regla de negocio",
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
    @PostMapping("/api/students/{id}/courses")
    ResponseEntity<AssignCourseResponse> execute(
            @PathVariable Long id,
            @Valid @RequestBody AssignCourseRequest request) {
        var result = useCase.execute(AssignCourseHttpMapper.toCommand(id, request));

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(AssignCourseHttpMapper.toResponse(result));
    }
}
