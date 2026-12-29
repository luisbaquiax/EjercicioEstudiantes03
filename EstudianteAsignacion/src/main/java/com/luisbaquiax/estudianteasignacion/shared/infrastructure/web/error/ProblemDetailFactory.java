package com.luisbaquiax.estudianteasignacion.shared.infrastructure.web.error;

import com.luisbaquiax.estudianteasignacion.shared.infrastructure.web.CorrelationIdFilter;
import jakarta.servlet.http.HttpServletRequest;
import java.net.URI;
import java.time.Clock;
import java.util.Locale;
import lombok.RequiredArgsConstructor;
import org.slf4j.MDC;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.stereotype.Component;

/** Construye el cuerpo de toda respuesta de error, incluidas 401 y 403. */
@Component
@RequiredArgsConstructor
public class ProblemDetailFactory {

    private static final String TYPE_PREFIX = "urn:estudianteasignacion:problem:";

    private final Clock clock;

    public ProblemDetail create(
            HttpStatus status,
            String code,
            String detail,
            HttpServletRequest request) {

        ProblemDetail problem = ProblemDetail.forStatusAndDetail(status, detail);
        String type = code.toLowerCase(Locale.ROOT).replace('_', '-');
        problem.setType(URI.create(TYPE_PREFIX + type));
        problem.setInstance(URI.create(request.getRequestURI()));
        problem.setProperty("code", code);
        problem.setProperty("timestamp", clock.instant());
        String correlationId = MDC.get(CorrelationIdFilter.MDC_KEY);
        if (correlationId != null)
            problem.setProperty("correlationId", correlationId);
        return problem;
    }
}
