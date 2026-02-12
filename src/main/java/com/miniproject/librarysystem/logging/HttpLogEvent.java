package com.miniproject.librarysystem.logging;

import java.time.Instant;
import java.util.Map;

public class HttpLogEvent {

    public Instant timestamp;
    public String level;
    public String service;
    public String env;
    public String event;
    public String traceId;
    public String method;
    public String path;
    public Integer status;
    public Long durationMs;
    public String clientIp;

    // Optional – only populated when enabled
    public Boolean bodyLogged;
    public Integer bodySize;
    public Map<String, String> headers;
    public Object body;
}
