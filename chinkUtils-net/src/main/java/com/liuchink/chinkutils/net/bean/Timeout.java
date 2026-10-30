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
        return new Timeout(ms, ms, ms, ms * 3 + CALL_TIMEOUT_OFFSET);
    }

    public static Timeout of(int connectMs, int readMs) {
        return of(connectMs, readMs, readMs);
    }

    public static Timeout of(int connectMs, int readMs, int writeMs) {
        return new Timeout(connectMs, readMs, writeMs,
                connectMs + readMs + writeMs + CALL_TIMEOUT_OFFSET);
    }
}