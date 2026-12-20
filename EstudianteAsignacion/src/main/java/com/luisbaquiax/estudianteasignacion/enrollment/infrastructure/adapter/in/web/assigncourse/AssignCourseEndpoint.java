package com.luisbaquiax.estudianteasignacion.enrollment.infrastructure.adapter.in.web.assigncourse;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Content;
import com.luisbaquiax.estudianteasignacion.enrollment.application.port.in.assigncourse.AssignCourseCommand;
import com.luisbaquiax.estudianteasignacion.enrollment.application.port.in.assigncourse.AssignCourseUseCase;
import lombok.RequiredArgsConstructor;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;

@RestController
@RequestMapping("/api/students/{id}/courses")
@RequiredArgsConstructor
public class AssignCourseEndpoint {
    private final AssignCourseUseCase useCase;

    @Operation(summary = "Asignar curso",
            responses =
                    {
                            @ApiResponse(responseCode = "201", description = "Asignado")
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
                                    description = "Falta el permiso enrollments:write",
                                    content = @Content(
                                            mediaType = "application/problem+json",
                                            schema = @Schema(implementation = ProblemDetail.class)
                                    )
                            ),
                            @ApiResponse(responseCode = "400", description = "Entrada inválida",
                                    content = @Content(
                                            mediaType = "application/problem+json",
                                            schema = @Schema(
                                                    implementation = ProblemDetail.class))),
                            @ApiResponse(responseCode = "404", description = "Recurso inexistente",
                                    content = @Content(
                                            mediaType = "application/problem+json",
                                            schema = @Schema(
                                                    implementation = ProblemDetail.class))),
                            @ApiResponse(responseCode = "409", description = "Regla de negocio",
                                    content = @Content(
                                            mediaType = "application/problem+json",
                                            schema = @Schema(
                                                    implementation = ProblemDetail.class))),
                            @ApiResponse(responseCode = "500", description = "Error interno",
                                    content = @Content(
                                            mediaType = "application/problem+json",
                                            schema = @Schema(
                                                    implementation = ProblemDetail.class)))
                    })
    @PostMapping
    public ResponseEntity<AssignCourseResponse> execute(
            @PathVariable Long id,
            @Valid @RequestBody AssignCourseRequest request
    ) {
        var result = useCase.execute(new AssignCourseCommand(id, request.courseId()));

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new AssignCourseResponse(
                        result.id(),
                        result.studentId(),
                        result.courseId(),
                        result.fechaAsignacion()
                ));
    }
}
