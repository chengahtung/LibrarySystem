package com.miniproject.librarysystem.util;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.util.*;

public final class HeaderMaskingUtil {

    private static final Set<String> SENSITIVE_HEADERS = Set.of(
            "authorization",
            "cookie",
            "set-cookie",
            "x-api-key"
    );

    private HeaderMaskingUtil() {}

    public static Map<String, String> extractRequestHeaders(HttpServletRequest request) {
        Map<String, String> headers = new HashMap<>();
        Enumeration<String> names = request.getHeaderNames();

        while (names.hasMoreElements()) {
            String name = names.nextElement();
            headers.put(name, mask(name, request.getHeader(name)));
        }
        return headers;
    }

    public static Map<String, String> extractResponseHeaders(HttpServletResponse response) {
        Map<String, String> headers = new HashMap<>();
        for (String name : response.getHeaderNames()) {
            headers.put(name, response.getHeader(name));
        }
        return headers;
    }

    private static String mask(String header, String value) {
        return SENSITIVE_HEADERS.contains(header.toLowerCase())
                ? "****"
                : value;
    }
}
