package com.miniproject.librarysystem.util;

import jakarta.servlet.http.HttpServletRequest;

import java.util.UUID;

public final class CorrelationIdUtil {

    private static final String HEADER = "X-Request-Id";

    private CorrelationIdUtil() {}

    public static String resolveTraceId(HttpServletRequest request) {
        String traceId = request.getHeader(HEADER);
        return (traceId != null && !traceId.isBlank())
                ? traceId
                : UUID.randomUUID().toString();
    }
}
