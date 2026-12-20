package com.luisbaquiax.estudianteasignacion.shared.infrastructure.config.security;

import com.luisbaquiax.estudianteasignacion.shared.infrastructure.web.error.ProblemDetailFactory;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ProblemDetail;
import org.springframework.stereotype.Component;
import tools.jackson.databind.json.JsonMapper;

/** Escribe Problem Details desde los filtros, donde no llega GlobalExceptionHandler. */
@Component
@RequiredArgsConstructor
public class ProblemDetailWriter {

    private final JsonMapper jsonMapper;
    private final ProblemDetailFactory problems;

    void write(
            HttpServletRequest request,
            HttpServletResponse response,
            HttpStatus status,
            String code,
            String detail) throws IOException {

        ProblemDetail problem = problems.create(status, code, detail, request);

        response.setStatus(status.value());
        response.setContentType(MediaType.APPLICATION_PROBLEM_JSON_VALUE);
        response.setCharacterEncoding(StandardCharsets.UTF_8.name());
        response.getWriter().write(jsonMapper.writeValueAsString(problem));
    }
}
