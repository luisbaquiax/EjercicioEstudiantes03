package com.luisbaquiax.estudianteasignacion.course.infrastructure.adapter.in.web.list;

import org.springframework.http.ProblemDetail;
import com.luisbaquiax.estudianteasignacion.course.application.port.in.list.ListCoursesUseCase;

import java.util.List;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
public class ListCoursesEndpoint {
    private final ListCoursesUseCase useCase;

    @Operation(summary = "Listar cursos", responses = {
            @ApiResponse(responseCode = "200", description = "Lista de cursos"),
            @ApiResponse(
                    responseCode = "401",
                    description = "Token ausente o inválido",
                    content = @Content(
                            mediaType = "application/problem+json",
                            schema = @Schema(implementation = ProblemDetail.class)
                    )
            ),
            @ApiResponse(responseCode = "500", description = "Error interno",
                    content = @Content(mediaType = "application/problem+json",
                            schema = @Schema(implementation = ProblemDetail.class)))
    })
    @GetMapping
    public List<ListCoursesResponse> execute() {
        return useCase.execute().stream()
                .map(course -> new ListCoursesResponse(
                        course.id(),
                        course.codigo(),
                        course.nombre(),
                        course.cupo()))
                .toList();
    }
}
