package com.luisbaquiax.estudianteasignacion.shared.infrastructure.web;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.web.filter.OncePerRequestFilter;

/**
 * Asigna a cada petición un identificador que aparece en los logs, en la cabecera de
 * respuesta y en los errores, y registra una línea de acceso al terminar.
 *
 * <p>La línea de acceso solo incluye método, ruta, código y duración: nunca cuerpos,
 * parámetros de consulta ni cabeceras, porque pueden llevar contraseñas o tokens.
 */
public class CorrelationIdFilter extends OncePerRequestFilter {

    public static final String HEADER = "X-Correlation-Id";
    public static final String MDC_KEY = "correlationId";

    private static final Logger LOG = LoggerFactory.getLogger(CorrelationIdFilter.class);
    private static final String HEALTH_PATH = "/actuator/health";

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain chain) throws ServletException, IOException {

        String id = read(request.getHeader(HEADER));
        MDC.put(MDC_KEY, id);
        response.setHeader(HEADER, id);
        long start = System.nanoTime();
        try {
            chain.doFilter(request, response);
        } finally {
            if (!HEALTH_PATH.equals(request.getRequestURI()))
                logAccess(request, response, start);
            MDC.remove(MDC_KEY);
        }
    }

    private static void logAccess(
            HttpServletRequest request,
            HttpServletResponse response,
            long start) {

        long millis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - start);
        LOG.atInfo()
                .addKeyValue("http.method", request.getMethod())
                .addKeyValue("url.path", request.getRequestURI())
                .addKeyValue("http.status", response.getStatus())
                .addKeyValue("duration.ms", millis)
                .log("{} {} -> {} ({} ms)",
                        request.getMethod(),
                        request.getRequestURI(),
                        response.getStatus(),
                        millis);
    }

    /** Solo acepta UUID: un valor libre del cliente podría falsificar líneas de log. */
    private static String read(String value) {
        if (value != null) {
            try {
                return UUID.fromString(value.trim()).toString();
            } catch (IllegalArgumentException ignored) {
                // No es un UUID: se genera uno nuevo.
            }
        }
        return UUID.randomUUID().toString();
    }
}
