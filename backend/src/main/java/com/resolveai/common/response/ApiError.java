package com.resolveai.common.response;

import java.time.Instant;
import java.util.Map;

public record ApiError(
        boolean success,
        int status,
        String error,
        String message,
        String path,
        Instant timestamp,
        Map<String, String> fieldErrors
) {
}
