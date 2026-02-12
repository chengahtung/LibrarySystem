package com.miniproject.librarysystem.util;

import jakarta.servlet.http.HttpServletRequest;

import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;

public final class HttpLogUtil {

    private HttpLogUtil() {}

    public static Map<String, String> extractHeaders(HttpServletRequest request) {
        Map<String, String> headers = new HashMap<>();
        Enumeration<String> names = request.getHeaderNames();

        if (names == null) {
            return Collections.emptyMap();
        }

        while (names.hasMoreElements()) {
            String name = names.nextElement();
            if (isSensitive(name)) continue;
            headers.put(name, request.getHeader(name));
        }
        return headers;
    }

    private static boolean isSensitive(String header) {
        return header.equalsIgnoreCase("authorization")
                || header.equalsIgnoreCase("cookie")
                || header.equalsIgnoreCase("set-cookie");
    }
}
