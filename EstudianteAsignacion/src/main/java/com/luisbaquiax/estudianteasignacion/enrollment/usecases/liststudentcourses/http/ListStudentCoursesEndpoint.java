package com.luisbaquiax.estudianteasignacion.enrollment.usecases.liststudentcourses.http;

import com.luisbaquiax.estudianteasignacion.enrollment.usecases.liststudentcourses.application.ListStudentCoursesQuery;
import com.luisbaquiax.estudianteasignacion.enrollment.usecases.liststudentcourses.application.ListStudentCoursesUseCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
class ListStudentCoursesEndpoint {

    private final ListStudentCoursesUseCase useCase;

    @Operation(summary = "Listar cursos del estudiante", responses = {
            @ApiResponse(responseCode = "200", description = "Cursos"),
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
                    responseCode = "404",
                    description = "Estudiante inexistente",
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
    @GetMapping("/api/students/{id}/courses")
    List<ListStudentCoursesResponse> execute(@PathVariable Long id) {
        return useCase.execute(new ListStudentCoursesQuery(id))
                .stream()
                .map(ListStudentCoursesHttpMapper::toResponse)
                .toList();
    }
}
