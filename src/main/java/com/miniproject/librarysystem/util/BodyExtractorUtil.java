package com.miniproject.librarysystem.util;

import java.nio.charset.StandardCharsets;

public final class BodyExtractorUtil {

    private static final int MAX_BODY_SIZE = 5_000;

    private BodyExtractorUtil() {}

    public static String extract(byte[] body) {
        if (body == null || body.length == 0) {
            return null;
        }
        int length = Math.min(body.length, MAX_BODY_SIZE);
        return new String(body, 0, length, StandardCharsets.UTF_8);
    }

    public static boolean isTruncated(byte[] body) {
        return body != null && body.length > MAX_BODY_SIZE;
    }
}
