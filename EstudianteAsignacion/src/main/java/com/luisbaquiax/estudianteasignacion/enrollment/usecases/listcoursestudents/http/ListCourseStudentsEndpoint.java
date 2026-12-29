package com.luisbaquiax.estudianteasignacion.enrollment.usecases.listcoursestudents.http;

import com.luisbaquiax.estudianteasignacion.enrollment.usecases.listcoursestudents.application.ListCourseStudentsQuery;
import com.luisbaquiax.estudianteasignacion.enrollment.usecases.listcoursestudents.application.ListCourseStudentsUseCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import java.time.LocalDate;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
class ListCourseStudentsEndpoint {

    private final ListCourseStudentsUseCase useCase;

    @Operation(summary = "Listar estudiantes asignados a un curso por fecha",
            description = "El rango de fechas es inclusivo.",
            responses = {
            @ApiResponse(responseCode = "200", description = "Estudiantes asignados"),
            @ApiResponse(
                    responseCode = "400",
                    description = "Rango inválido",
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
                    responseCode = "404",
                    description = "Curso inexistente",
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
    @GetMapping("/api/courses/{code}/students")
    List<CourseStudentResponse> execute(
            @PathVariable String code,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) {
        return useCase.execute(new ListCourseStudentsQuery(code, from, to))
                .stream()
                .map(ListCourseStudentsHttpMapper::toResponse)
                .toList();
    }
}
