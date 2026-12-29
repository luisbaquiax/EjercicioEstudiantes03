package com.luisbaquiax.estudianteasignacion.shared.infrastructure.web;

import static org.assertj.core.api.Assertions.assertThat;

import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;
import org.junit.jupiter.api.Test;
import org.slf4j.MDC;
import org.springframework.mock.web.MockFilterChain;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;

class CorrelationIdFilterTests {

    private final CorrelationIdFilter filter = new CorrelationIdFilter();

    @Test
    void reusesUuidSentByClientAndClearsIt() throws Exception {
        String id = UUID.randomUUID().toString();
        var request = new MockHttpServletRequest("GET", "/api/courses");
        request.addHeader(CorrelationIdFilter.HEADER, id);
        var response = new MockHttpServletResponse();
        var seen = new AtomicReference<String>();

        filter.doFilter(request, response, new MockFilterChain() {
            @Override
            public void doFilter(ServletRequest req, ServletResponse res) {
                seen.set(MDC.get(CorrelationIdFilter.MDC_KEY));
            }
        });

        assertThat(seen.get()).isEqualTo(id);
        assertThat(response.getHeader(CorrelationIdFilter.HEADER)).isEqualTo(id);
        assertThat(MDC.get(CorrelationIdFilter.MDC_KEY)).isNull();
    }

    @Test
    void replacesValueThatIsNotUuid() throws Exception {
        var request = new MockHttpServletRequest("GET", "/api/courses");
        request.addHeader(CorrelationIdFilter.HEADER, "falso\n{\"level\":\"ERROR\"}");
        var response = new MockHttpServletResponse();

        filter.doFilter(request, response, new MockFilterChain());

        String id = response.getHeader(CorrelationIdFilter.HEADER);
        assertThat(UUID.fromString(id).toString()).isEqualTo(id);
    }
}
