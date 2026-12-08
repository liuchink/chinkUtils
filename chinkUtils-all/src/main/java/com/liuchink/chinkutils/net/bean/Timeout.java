package com.liuchink.chinkutils.net.bean;

import lombok.Value;
import lombok.experimental.Accessors;

import java.time.Duration;

/**
 * OkHttp 超时参数，单位毫秒。不可变，按值比较，可以直接当 OkHttpClient 缓存的 key 用。
 *
 * <p>
 * 四个字段对应 OkHttpClient 的四个超时： connectMs 建连（含 TLS 握手）；readMs 单次读间隔，不是整个响应的耗时； writeMs 单次写间隔； callMs 整次调用（含重定向和重试）的总时长，0
 * 表示不限。
 *
 * <p>
 * 大部分情况直接用场景常量就行，比如 {@link #API}、{@link #UPLOAD}。这些常量是单例，同一个值只会派生一份 OkHttpClient，散着手写数字会让 client 缓存命中率变差。
 *
 * <p>
 * 需要别的档位时用 {@link #of(Scene)}，要按配置放宽就 {@link #of(Scene, int)}。在现有档位上改一两个值，用
 * {@link #withReadMs(int)}、{@link #scale(int)} 这类派生方法，比重新拼四个数字清楚。 真要完全自定义，走
 * {@link #sameForAll(int)}、{@link #deriveCall(int, int, int)}、{@link #exact(int, int, int, int)}。
 *
 * <p>
 * 构造器是私有的，所有实例都从静态方法出来，负数和溢出校验不会被绕过。
 *
 * @author liuchink
 */
@Value
@Accessors(fluent = true)
public class Timeout {

    /** 总超时的安全余量：callMs = connectMs + readMs + writeMs + 这个值。 */
    public static final int CALL_TIMEOUT_OFFSET = 10000;
    /** OkHttp 的约定，0 表示这个维度不限制。 */
    public static final int NEVER = 0;
    /** 毫秒上限，超出就往这收敛，避免 int 溢出成负数。 */
    public static final int MAX_MS = Integer.MAX_VALUE;

    int connectMs;
    int readMs;
    int writeMs;
    int callMs;

    private Timeout(int connectMs, int readMs, int writeMs, int callMs) {
        this.connectMs = connectMs;
        this.readMs = readMs;
        this.writeMs = writeMs;
        this.callMs = callMs;
    }

    // ==================== 场景常量 ====================

    /** 探活、健康检查、幂等快速重试。 */
    public static final Timeout QUICK = Scene.QUICK.timeout();
    /** 常规 JSON 短接口。 */
    public static final Timeout API = Scene.API.timeout();
    /** 复杂查询、聚合统计、大 JSON 返回。 */
    public static final Timeout HEAVY = Scene.HEAVY.timeout();
    /** 走代理、网关或跨机房的调用。 */
    public static final Timeout GATEWAY = Scene.GATEWAY.timeout();
    /** 双向证书接口，TLS 握手比单向慢。 */
    public static final Timeout MUTUAL_SSL = Scene.MUTUAL_SSL.timeout();
    /** 表单和文件上传（multipart）。 */
    public static final Timeout UPLOAD = Scene.UPLOAD.timeout();
    /** 文件下载、导出。 */
    public static final Timeout DOWNLOAD = Scene.DOWNLOAD.timeout();
    /** 大文件双向传输、分片续传。 */
    public static final Timeout TRANSFER = Scene.TRANSFER.timeout();
    /** 长轮询、消息挂起接口。 */
    public static final Timeout LONG_POLLING = Scene.LONG_POLLING.timeout();
    /** SSE、流式返回这类长连接。 */
    public static final Timeout STREAM = Scene.STREAM.timeout();

    // ==================== 按场景构造 ====================

    /** 取场景对应的那一档，结果和场景常量相等。 */
    public static Timeout of(Scene scene) {
        return scene.timeout();
    }

    /** 取场景对应的那一档再整体缩放，percent 是百分比，150 表示放宽 50%。 */
    public static Timeout of(Scene scene, int percent) {
        return scene.timeout(percent);
    }

    // ==================== 按数值构造 ====================

    /** 三段超时用同一个值，总超时自动算。 */
    public static Timeout sameForAll(int ms) {
        int v = checkMs(ms, "ms");
        return new Timeout(v, v, v, sumCall(v, v, v));
    }

    /** 建连和读超时分开给，写超时默认跟读超时一样，总超时自动算。 */
    public static Timeout deriveCall(int connectMs, int readMs) {
        return deriveCall(connectMs, readMs, readMs);
    }

    /** 建连、读、写分开给，总超时按三段之和加余量自动算。 */
    public static Timeout deriveCall(int connectMs, int readMs, int writeMs) {
        int c = checkMs(connectMs, "connectMs");
        int r = checkMs(readMs, "readMs");
        int w = checkMs(writeMs, "writeMs");
        return new Timeout(c, r, w, sumCall(c, r, w));
    }

    /** 四个值都自己给，总超时不做推导。需要精确控制 callMs 时用这个。 */
    public static Timeout exact(int connectMs, int readMs, int writeMs, int callMs) {
        return new Timeout(checkMs(connectMs, "connectMs"), checkMs(readMs, "readMs"), checkMs(writeMs, "writeMs"),
            checkMs(callMs, "callMs"));
    }

    // ==================== 上传 / 下载 / 长轮询的定制入口 ====================

    /** 上传场景，只改写超时。总时长不限制，靠分段超时兜底。 */
    public static Timeout upload(int writeMs) {
        return new Timeout(Scene.UPLOAD.connectMs, Scene.UPLOAD.readMs, checkMs(writeMs, "writeMs"), NEVER);
    }

    /** 上传场景，改建连和写超时。 */
    public static Timeout upload(int connectMs, int writeMs) {
        return new Timeout(checkMs(connectMs, "connectMs"), Scene.UPLOAD.readMs, checkMs(writeMs, "writeMs"), NEVER);
    }

    /** 下载场景，只改读超时。总时长不限制，靠分段超时兜底。 */
    public static Timeout download(int readMs) {
        return new Timeout(Scene.DOWNLOAD.connectMs, checkMs(readMs, "readMs"), Scene.DOWNLOAD.writeMs, NEVER);
    }

    /** 下载场景，改建连和读超时。 */
    public static Timeout download(int connectMs, int readMs) {
        return new Timeout(checkMs(connectMs, "connectMs"), checkMs(readMs, "readMs"), Scene.DOWNLOAD.writeMs, NEVER);
    }

    /** 长轮询：读超时 = 服务端挂起时长 + 安全余量，总时长不限制。 */
    public static Timeout longPolling(int holdMs) {
        int read = addChecked(holdMs, CALL_TIMEOUT_OFFSET, "holdMs");
        return new Timeout(Scene.LONG_POLLING.connectMs, read, Scene.LONG_POLLING.writeMs, NEVER);
    }

    /** 只限建连，其余都不限制。本地联调用，线上别用。 */
    public static Timeout connectOnly(int connectMs) {
        return new Timeout(checkMs(connectMs, "connectMs"), NEVER, NEVER, NEVER);
    }

    /** 全部不限制，等价于 OkHttp 默认值。本地联调用，线上别用。 */
    public static Timeout noLimit() {
        return new Timeout(NEVER, NEVER, NEVER, NEVER);
    }

    // ==================== 派生方法 ====================

    /** 换建连超时，总超时重算。原来不限总时长的保持不限。 */
    public Timeout withConnectMs(int connectMs) {
        return autoCall(checkMs(connectMs, "connectMs"), readMs, writeMs);
    }

    /** 换读超时，总超时重算。 */
    public Timeout withReadMs(int readMs) {
        return autoCall(connectMs, checkMs(readMs, "readMs"), writeMs);
    }

    /** 换写超时，总超时重算。 */
    public Timeout withWriteMs(int writeMs) {
        return autoCall(connectMs, readMs, checkMs(writeMs, "writeMs"));
    }

    /** 读超时加一段余量。 */
    public Timeout extendReadMs(int extraMs) {
        return withReadMs(addChecked(readMs, extraMs, "extraMs"));
    }

    /** 写超时加一段余量。 */
    public Timeout extendWriteMs(int extraMs) {
        return withWriteMs(addChecked(writeMs, extraMs, "extraMs"));
    }

    /** 直接指定总超时，不走自动推导。 */
    public Timeout withCallMs(int callMs) {
        return new Timeout(connectMs, readMs, writeMs, checkMs(callMs, "callMs"));
    }

    /** 去掉总时长限制。 */
    public Timeout withoutCallLimit() {
        return withCallMs(NEVER);
    }

    /** 换个余量重算总超时。原来不限总时长的保持不限。 */
    public Timeout withCallOffset(int offsetMs) {
        if (callMs == NEVER) {
            return this;
        }
        int offset = checkMs(offsetMs, "offsetMs");
        return withCallMs(
            addChecked(addChecked(addChecked(connectMs, readMs, "readMs"), writeMs, "writeMs"), offset, "offsetMs"));
    }

    /** 整体缩放，percent 是百分比，200 表示翻倍。不限的维度保持不限。 */
    public Timeout scale(int percent) {
        if (percent <= 0) {
            throw new IllegalArgumentException("percent must be positive, but was " + percent);
        }
        return new Timeout(scaleMs(connectMs, percent), scaleMs(readMs, percent), scaleMs(writeMs, percent),
            callMs == NEVER ? NEVER : scaleMs(callMs, percent));
    }

    /** 整次调用是否不限总时长，日志和告警里判断用。 */
    public boolean callUnlimited() {
        return callMs == NEVER;
    }

    // ==================== 内部工具 ====================

    private Timeout autoCall(int newConnectMs, int newReadMs, int newWriteMs) {
        return new Timeout(newConnectMs, newReadMs, newWriteMs,
            callMs == NEVER ? NEVER : sumCall(newConnectMs, newReadMs, newWriteMs));
    }

    /** 三段之和加余量，溢出就往 MAX_MS 收敛，不会变成负数。 */
    private static int sumCall(int connectMs, int readMs, int writeMs) {
        long sum = (long)connectMs + readMs + writeMs + CALL_TIMEOUT_OFFSET;
        return sum > MAX_MS ? MAX_MS : (int)sum;
    }

    private static int addChecked(int base, int delta, String name) {
        if (delta < 0) {
            throw new IllegalArgumentException(name + " must not be negative, but was " + delta);
        }
        long sum = (long)base + delta;
        return sum > MAX_MS ? MAX_MS : (int)sum;
    }

    private static int scaleMs(int ms, int percent) {
        if (ms == NEVER) {
            return NEVER;
        }
        long scaled = ((long)ms * percent + 50) / 100;
        return scaled > MAX_MS ? MAX_MS : (int)scaled;
    }

    private static int checkMs(int ms, String name) {
        if (ms < 0) {
            throw new IllegalArgumentException(name + " must not be negative, but was " + ms);
        }
        return ms;
    }

    private static int toMs(Duration duration, String name) {
        if (duration == null) {
            throw new IllegalArgumentException(name + " must not be null");
        }
        long ms = duration.toMillis();
        if (ms < 0) {
            throw new IllegalArgumentException(name + " must not be negative, but was " + ms);
        }
        return ms > MAX_MS ? MAX_MS : (int)ms;
    }

    private static int clampMs(long ms) {
        if (ms < 0) {
            throw new IllegalArgumentException("timeout millis must not be negative, but was " + ms);
        }
        return ms > MAX_MS ? MAX_MS : (int)ms;
    }

    // ==================== 场景档位 ====================

    /**
     * 各业务的超时档位集中在这里维护，方便统一调整和灰度。 要按配置动态放宽用 {@code Timeout.of(Scene.HEAVY, 150)}，别在业务代码里另写数字。
     */
    public enum Scene {
        /** 探活、健康检查、幂等快速重试。 */
        QUICK(3000, 3000, 3000, 8000),
        /** 常规 JSON 短接口。 */
        API(5000, 10000, 5000, 25000),
        /** 复杂查询、聚合统计、大 JSON 返回。 */
        HEAVY(10000, 30000, 10000, 60000),
        /** 走代理、网关或跨机房的调用。 */
        GATEWAY(15000, 15000, 10000, 45000),
        /** 双向证书接口，TLS 握手比单向慢。 */
        MUTUAL_SSL(15000, 20000, 15000, 60000),
        /** 表单和文件上传。 */
        UPLOAD(10000, 15000, 120000, 180000),
        /** 文件下载、导出。 */
        DOWNLOAD(10000, 120000, 15000, 180000),
        /** 大文件双向传输、分片续传。 */
        TRANSFER(15000, 300000, 300000, NEVER),
        /** 长轮询、消息挂起接口。 */
        LONG_POLLING(10000, 60000, 10000, NEVER),
        /** SSE、流式返回这类长连接。 */
        STREAM(10000, NEVER, 10000, NEVER);

        private final int connectMs;
        private final int readMs;
        private final int writeMs;
        private final int callMs;

        Scene(int connectMs, int readMs, int writeMs, int callMs) {
            this.connectMs = connectMs;
            this.readMs = readMs;
            this.writeMs = writeMs;
            this.callMs = callMs;
        }

        public Timeout timeout() {
            return new Timeout(connectMs, readMs, writeMs, callMs);
        }

        public Timeout timeout(int percent) {
            return timeout().scale(percent);
        }

        public int connectMs() {
            return connectMs;
        }

        public int readMs() {
            return readMs;
        }

        public int writeMs() {
            return writeMs;
        }

        public int callMs() {
            return callMs;
        }
    }
}