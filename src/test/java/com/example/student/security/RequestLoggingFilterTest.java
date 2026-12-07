package com.example.student.security;

import org.junit.jupiter.api.Test;
import org.slf4j.MDC;
import org.springframework.mock.web.MockFilterChain;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;

import static org.junit.jupiter.api.Assertions.*;

class RequestLoggingFilterTest {

    private final RequestLoggingFilter filter = new RequestLoggingFilter();

    @Test
    void apiRequest_GetsRequestIdHeader_AndMdcIsCleared() throws Exception {
        MockHttpServletRequest request = new MockHttpServletRequest("GET", "/api/v1/student");
        MockHttpServletResponse response = new MockHttpServletResponse();

        filter.doFilter(request, response, new MockFilterChain());

        String requestId = response.getHeader("X-Request-Id");
        assertNotNull(requestId);
        assertEquals(8, requestId.length());
        assertNull(MDC.get("requestId"), "MDC должен очищаться после запроса");
    }

    @Test
    void staticResource_IsSkipped() throws Exception {
        MockHttpServletRequest request = new MockHttpServletRequest("GET", "/css/style.css");
        MockHttpServletResponse response = new MockHttpServletResponse();

        filter.doFilter(request, response, new MockFilterChain());

        assertNull(response.getHeader("X-Request-Id"));
    }
}
