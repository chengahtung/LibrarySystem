package com.miniproject.librarysystem.filter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.miniproject.librarysystem.util.BodyExtractorUtil;
import com.miniproject.librarysystem.util.CorrelationIdUtil;
import com.miniproject.librarysystem.util.HeaderMaskingUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.util.ContentCachingRequestWrapper;
import org.springframework.web.util.ContentCachingResponseWrapper;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;

@Component
@Order(1)
public class HttpAuditLoggingFilter extends OncePerRequestFilter {

    private static final Logger log = LoggerFactory.getLogger("http.audit");
    private static final ObjectMapper mapper = new ObjectMapper();

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        long start = System.currentTimeMillis();

        ContentCachingRequestWrapper req = new ContentCachingRequestWrapper(request);
        ContentCachingResponseWrapper res = new ContentCachingResponseWrapper(response);

        String traceId = CorrelationIdUtil.resolveTraceId(req);
        MDC.put("traceId", traceId);

        try {
            filterChain.doFilter(req, res);
        } finally {
            long duration = System.currentTimeMillis() - start;

            byte[] requestBytes = req.getContentAsByteArray();
            byte[] responseBytes = res.getContentAsByteArray();

            Map<String, Object> logEvent = new LinkedHashMap<>();
            logEvent.put("event", "http_audit");
            logEvent.put("traceId", traceId);
            logEvent.put("method", req.getMethod());
            logEvent.put("path", req.getRequestURI());
            logEvent.put("status", res.getStatus());
            logEvent.put("durationMs", duration);
            logEvent.put("clientIp", req.getRemoteAddr());

            /* -------- REQUEST -------- */
            Map<String, Object> requestLog = new LinkedHashMap<>();
            requestLog.put("headers", HeaderMaskingUtil.extractRequestHeaders(req));

            String requestBody = BodyExtractorUtil.extract(requestBytes);
            if (requestBody != null) {
                requestLog.put("body", requestBody);
            }

            requestLog.put("truncated", BodyExtractorUtil.isTruncated(requestBytes));
            logEvent.put("request", requestLog);

            /* -------- RESPONSE -------- */
            Map<String, Object> responseLog = new LinkedHashMap<>();
            responseLog.put("headers", HeaderMaskingUtil.extractResponseHeaders(res));

            String responseBody = BodyExtractorUtil.extract(responseBytes);
            if (responseBody != null) {
                responseLog.put("body", responseBody);
            }

            responseLog.put("truncated", BodyExtractorUtil.isTruncated(responseBytes));
            logEvent.put("response", responseLog);

            try {
                log.info(mapper.writerWithDefaultPrettyPrinter()
                        .writeValueAsString(logEvent));
            } catch (Exception e) {
                log.warn("Failed to serialize http audit log", e);
            }

            res.copyBodyToResponse();
            MDC.clear();
        }
    }
}
