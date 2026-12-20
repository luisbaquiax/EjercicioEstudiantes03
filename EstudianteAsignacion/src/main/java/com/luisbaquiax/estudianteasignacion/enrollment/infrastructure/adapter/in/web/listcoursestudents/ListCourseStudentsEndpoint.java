package com.luisbaquiax.estudianteasignacion.enrollment.infrastructure.adapter.in.web.listcoursestudents;

import org.springframework.http.ProblemDetail;
import com.luisbaquiax.estudianteasignacion.enrollment.application.port.in.listcoursestudents.ListCourseStudentsQuery;
import com.luisbaquiax.estudianteasignacion.enrollment.application.port.in.listcoursestudents.ListCourseStudentsUseCase;
import com.luisbaquiax.estudianteasignacion.enrollment.domain.EnrolledStudent;

import java.time.LocalDate;
import java.util.List;

import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;

@RestController
@RequestMapping("/api/courses/{code}/students")
@RequiredArgsConstructor
public class ListCourseStudentsEndpoint {
    private final ListCourseStudentsUseCase useCase;

    @GetMapping
    @Operation(summary = "Listar estudiantes asignados a un curso por fecha",
            description = "El rango de fechas es inclusivo.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Estudiantes asignados"),
                    @ApiResponse(
                            responseCode = "401",
                            description = "Token ausente o inválido",
                            content = @Content(
                                    mediaType = "application/problem+json",
                                    schema = @Schema(implementation = ProblemDetail.class)
                            )
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "Rango inválido",
                            content = @Content(
                                    mediaType = "application/problem+json",
                                    schema = @Schema(implementation = ProblemDetail.class)
                            )
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "Curso inexistente",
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
    public List<CourseStudentResponse> execute(
            @PathVariable String code,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) {
        return useCase.execute(new ListCourseStudentsQuery(code, from, to))
                .stream()
                .map(result -> new CourseStudentResponse(
                        result.id(),
                        result.carne(),
                        result.nombre(),
                        result.correo(),
                        result.fechaAsignacion()))
                .toList();
    }
}
