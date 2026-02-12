package com.miniproject.librarysystem.logging;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.util.ContentCachingRequestWrapper;
import org.springframework.web.util.ContentCachingResponseWrapper;

import java.io.IOException;
import java.time.Instant;
import java.util.UUID;

@Component
public class HttpLoggingFilter extends OncePerRequestFilter {

    private static final Logger log = LoggerFactory.getLogger("http.audit");
    private static final ObjectMapper mapper = new ObjectMapper();
    static {
        mapper.registerModule(new com.fasterxml.jackson.datatype.jsr310.JavaTimeModule());
        mapper.disable(com.fasterxml.jackson.databind.SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
    }

    private static final int MAX_BODY_LOG_SIZE = 2048; // bytes

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        long start = System.currentTimeMillis();

        ContentCachingRequestWrapper req = new ContentCachingRequestWrapper(request);
        ContentCachingResponseWrapper res = new ContentCachingResponseWrapper(response);

        String traceId = getOrCreateTraceId(request);

        try {
            filterChain.doFilter(req, res);
        } finally {
            long duration = System.currentTimeMillis() - start;

            logRequest(req, traceId);
            logResponse(req, res, traceId, duration);

            res.copyBodyToResponse();
        }
    }

    private void logRequest(ContentCachingRequestWrapper request, String traceId) {
        HttpLogEvent event = new HttpLogEvent();
        event.timestamp = Instant.now();
        event.level = "INFO";
        event.service = "library-system";
        event.env = "dev";
        event.event = "http.request";
        event.traceId = traceId;
        event.method = request.getMethod();
        event.path = request.getRequestURI();
        event.clientIp = request.getRemoteAddr();

        byte[] body = request.getContentAsByteArray();
        event.bodySize = body.length;

        if (shouldLogBody(request, body.length)) {
            event.bodyLogged = true;
            event.body = new String(body);
        } else {
            event.bodyLogged = false;
        }

        write(event);
    }

    private void logResponse(ContentCachingRequestWrapper request,
                             ContentCachingResponseWrapper response,
                             String traceId,
                             long durationMs) {

        HttpLogEvent event = new HttpLogEvent();
        event.timestamp = Instant.now();
        event.level = "INFO";
        event.service = "library-system";
        event.env = "dev";
        event.event = "http.response";
        event.traceId = traceId;
        event.method = request.getMethod();
        event.path = request.getRequestURI();
        event.status = response.getStatus();
        event.durationMs = durationMs;

        byte[] body = response.getContentAsByteArray();
        event.bodySize = body.length;

        if (shouldLogBody(response.getStatus(), body.length)) {
            event.bodyLogged = true;
            event.body = new String(body);
        } else {
            event.bodyLogged = false;
        }

        write(event);
    }

    private boolean shouldLogBody(HttpServletRequest request, int size) {
        return size > 0 && size <= MAX_BODY_LOG_SIZE;
    }

    private boolean shouldLogBody(int status, int size) {
//        return status >= 400 && size <= MAX_BODY_LOG_SIZE;    // log body for error responses only status >= 400
        return status >= 0 && size <= MAX_BODY_LOG_SIZE;

    }

    private void write(HttpLogEvent event) {
        try {
            log.info(mapper
                    .writerWithDefaultPrettyPrinter()
                    .writeValueAsString(event));
        } catch (Exception e) {
            log.warn("Failed to serialize http log", e);
        }
    }


    private String getOrCreateTraceId(HttpServletRequest request) {
        String traceId = request.getHeader("X-Trace-Id");
        return traceId != null ? traceId : UUID.randomUUID().toString();
    }
}
