package com.luisbaquiax.estudianteasignacion.course.usecases.list.http;

import com.luisbaquiax.estudianteasignacion.course.usecases.list.application.ListCoursesUseCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
class ListCoursesEndpoint {

    private final ListCoursesUseCase useCase;

    @Operation(summary = "Listar cursos", responses = {
            @ApiResponse(responseCode = "200", description = "Lista de cursos"),
            @ApiResponse(
                    responseCode = "401",
                    description = "Token ausente o inválido",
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
    @GetMapping("/api/courses")
    List<ListCoursesResponse> execute() {
        return useCase.execute().stream()
                .map(ListCoursesHttpMapper::toResponse)
                .toList();
    }
}
