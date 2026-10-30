package com.liuchink.chinkutils.net.bean;

import lombok.Value;
import lombok.experimental.Accessors;

@Value
@Accessors(fluent = true)
public class Timeout {

    public static final int CALL_TIMEOUT_OFFSET = 10000;

    int connectMs;
    int readMs;
    int writeMs;
    int callMs;

    public static Timeout uniform(int ms) {
        return new Timeout(ms, ms, ms, ms + CALL_TIMEOUT_OFFSET);
    }

    public static Timeout of(int connectMs, int readMs) {
        return new Timeout(connectMs, readMs, readMs, connectMs + readMs + CALL_TIMEOUT_OFFSET);
    }
}