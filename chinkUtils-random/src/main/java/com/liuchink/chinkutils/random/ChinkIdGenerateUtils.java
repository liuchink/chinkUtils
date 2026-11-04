package com.liuchink.chinkutils.random;

import com.google.common.collect.ImmutableList;

import java.security.SecureRandom;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicLong;

/**
 * ID / 短码 / 订单号 / 核销码 统一生成门面。
 *
 * <p>
 * 按场景选方法：
 * </p>
 * <ul>
 * <li>优惠券核销码、兑换码、提货码：{@link #generateRedeemCode(long)}</li>
 * <li>短链接、邀请码、内部短 ID：{@link #toSerialCodeByBase62(long, boolean)}</li>
 * <li>定长补位短码（取货码、柜码）：{@link #toSerialCodeByConverPosition(long, int)}</li>
 * <li>批次号、对账流水号：{@link #batchNumber(String)}</li>
 * <li>旧版订单号（兼容保留，新业务不建议用）：{@link #simpleOrderId()}、{@link #mixtureOrderId()}</li>
 * </ul>
 */
public final class ChinkIdGenerateUtils {

    /** 小写字母表，供字母数字混合订单号使用 */
    public static final List<String> ELE = new ImmutableList.Builder<String>().add("a", "b", "c", "d", "e", "f", "g",
        "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", "y", "z").build();

    /** 毫秒级时间格式：yyyyMMddHHmmssSSS，共 17 位 */
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSS");
    private static final ZoneId ZONE_ID = ZoneId.systemDefault();
    /** 单 JVM 内保证时间戳单调递增，避免同毫秒重复 */
    private static final AtomicLong LAST_MILLIS = new AtomicLong();

    // ==================== 核销码：序列号 + 加权签名 ====================
    /** 核销码字符表，去掉 0/O/1/I/L 等易混淆字符，最后一位 '!' 仅占位不产出 */
    private static final char[] REDEEM_DIGITS = {'2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F',
        'G', 'H', 'J', 'K', 'M', 'N', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', '!'};
    /** 实际有效进制为 31，保证 12 位定长 */
    private static final int REDEEM_RADIX = 31;
    private static final int REDEEM_SEQ_BITS = 32;
    private static final int REDEEM_NONCE_BITS = 4;
    private static final int REDEEM_CHECK_BITS = 14;
    private static final SecureRandom REDEEM_RANDOM = new SecureRandom();
    private static final AtomicLong REDEEM_SEQUENCE = new AtomicLong();
    /** 16 组权重，nonce 决定用哪一组，增加签名被逆向难度 */
    private static final int[][] REDEEM_WEIGHTS = new int[16][8];
    static {
        for (int g = 0; g < 16; g++) {
            for (int i = 0; i < 8; i++) {
                REDEEM_WEIGHTS[g][i] = REDEEM_RANDOM.nextInt(1024) + 1;
            }
        }
    }

    private ChinkIdGenerateUtils() {}

    /**
     * 定长补位短码：自定义 32 进制 + 分隔符 o + 随机补位。
     *
     * <p>
     * 适合：取货码、柜码、线下核销短码等需要固定长度、便于人工念读的场景。
     * </p>
     * <p>
     * 不适合：需要安全防伪的场景（无签名，可枚举）。
     * </p>
     */
    public static String toSerialCodeByConverPosition(long id, int length) {
        return CoverPosition.toSerialCode(id, length);
    }

    /**
     * Base62 短码：数字 + 大小写字母，可插入随机位打散连续 ID。
     *
     * <p>
     * 适合：短链接、邀请码、内部短 ID、对外不暴露自增主键的场景。
     * </p>
     * <p>
     * 不适合：安全敏感场景（随机位不是加密随机，仍可被穷举）。
     * </p>
     *
     * @param random true 时每 5 bit 插入 1 个随机 bit，打散连续编号
     */
    public static String toSerialCodeByBase62(long id, boolean random) {
        return Base.toBase62(id, random);
    }

    /**
     * Base62 解码：把短码还原为 long。
     *
     * <p>
     * 注意：仅对 {@code random=false} 生成的码可逆；带随机位的码解出来不是原始 id。
     * </p>
     */
    public static long toSerialCodeByBase10(String input) {
        return Base.toBase10(input);
    }

    /**
     * 批次号 / 对账流水号：前缀 + 17 位毫秒时间戳。
     *
     * <p>
     * 适合：批次编号、对账单号、日志追踪号等需要“前缀 + 时间可读”的场景。
     * </p>
     * <p>
     * 注意：仅单 JVM 内保证不重复；多实例部署需自行加节点前缀。
     * </p>
     */
    public static String batchNumber(String prefix) {
        Objects.requireNonNull(prefix, "prefix");
        return prefix + format(nextUniqueMillis());
    }

    /**
     * 字母数字混合订单号：时间戳 + 指定数量字母 + 指定数量数字。
     *
     * <p>
     * 适合：旧系统兼容、需要混合字符的订单号。
     * </p>
     * <p>
     * 新业务建议改用，定长纯数字、可排序、吞吐更高。
     * </p>
     */
    public static String mixtureOrderId(int strCount, int numCount) {
        if (strCount < 0 || numCount < 0) {
            throw new IllegalArgumentException("strCount and numCount must be non-negative");
        }
        StringBuilder orderId = new StringBuilder(17 + strCount + numCount);
        orderId.append(format(nextUniqueMillis()));
        for (int i = 0; i < strCount; i++) {
            orderId.append(ELE.get(ThreadLocalRandom.current().nextInt(ELE.size())));
        }
        orderId.append(randomNumbers(numCount));
        return orderId.toString();
    }

    /** 默认 4 字母 + 4 数字的混合订单号，见 {@link #mixtureOrderId(int, int)} */
    public static String mixtureOrderId() {
        return mixtureOrderId(4, 4);
    }

    /**
     * 简单订单号：17 位毫秒时间戳 + 指定数量随机数字。
     *
     * <p>
     * 适合：低并发单机系统的临时订单号。
     * </p>
     * <p>
     * 注意：多实例同毫秒可能重复，新业务建议改用
     * </p>
     */
    public static String simpleOrderId(int numCount) {
        if (numCount < 0) {
            throw new IllegalArgumentException("numCount must be non-negative");
        }
        return format(nextUniqueMillis()) + randomNumbers(numCount);
    }

    /** 默认 6 位随机数字的简单订单号，见 {@link #simpleOrderId(int)} */
    public static String simpleOrderId() {
        return simpleOrderId(6);
    }

    /**
     * 55 进制短码：纯进制转换，无随机无签名。
     *
     * <p>
     * 适合：内部系统间传递的短码、对外的非敏感资源编号。
     * </p>
     * <p>
     * 不适合：核销码、兑换码等需要防伪造的场景（可被直接枚举）。
     * </p>
     */
    public static String generateFfCode(long uid) {
        return FfCode.generateCode(uid);
    }

    /**
     * 旧版核销码：5 位随机 + 年份偏移 + 年内第几天偏移，共 8 位。
     *
     * <p>
     * 兼容保留。新业务建议改用 {@link #generateRedeemCode(long)}，带签名、防伪造。
     * </p>
     */
    public static String genVerifySaleCode() {
        return VerifySaleCode.genVerifySaleCode();
    }

    /**
     * 生成 12 位防伪核销码：序列号 + nonce + 加权签名。
     *
     * <p>
     * 适合：优惠券核销码、兑换码、提货码、票券码等需要“防伪造、防篡改、防枚举”的场景。
     * </p>
     * <p>
     * 使用要求：
     * </p>
     * <ul>
     * <li>调用方必须把 {@code bizId} 与该码入库绑定，核销时先查库再验签，双重兜底；</li>
     * <li>多实例部署时若需全局不重复，把 {@code REDEEM_SEQUENCE} 换成 Redis INCR；</li>
     * <li>“是否已核销”仍依赖数据库唯一约束或状态字段，签名本身不解决幂等。</li>
     * </ul>
     *
     * @param bizId 业务主体 ID（优惠券 ID、活动 ID、商品 ID 等），参与签名
     */
    public static String generateRedeemCode(long bizId) {
        long seq = REDEEM_SEQUENCE.incrementAndGet() & 0xFFFFFFFFL;
        int nonce = REDEEM_RANDOM.nextInt(16);
        int check = redeemChecksum(bizId, seq, nonce);
        return encodeRedeem(nonce, seq, check);
    }

    /** 对 bizId + seq 做按字节加权求和，取低 14 bit 作为校验签名 */
    private static int redeemChecksum(long bizId, long seq, int nonce) {
        int[] weights = REDEEM_WEIGHTS[nonce];
        long payload = ((bizId & 0xFFFFFFFFL) << 32) | (seq & 0xFFFFFFFFL);
        int sum = 0;
        for (int i = 0; i < 8; i++) {
            int group = (int)((payload >>> (60 - i * 8)) & 0xFF);
            sum += group * weights[i];
        }
        return sum & ((1 << REDEEM_CHECK_BITS) - 1);
    }

    /** 按 nonce + seq + check 拼成 12 位 31 进制字符串 */
    private static String encodeRedeem(int nonce, long seq, int check) {
        long value = ((long)nonce << (REDEEM_SEQ_BITS + REDEEM_CHECK_BITS)) | (seq << REDEEM_CHECK_BITS) | check;
        StringBuilder sb = new StringBuilder(12);
        for (int i = 0; i < 12; i++) {
            sb.append(REDEEM_DIGITS[(int)(value % REDEEM_RADIX)]);
            value /= REDEEM_RADIX;
        }
        return sb.reverse().toString();
    }

    /** 单 JVM 内单调递增的毫秒时间，避免同毫秒重复 */
    private static long nextUniqueMillis() {
        while (true) {
            long now = System.currentTimeMillis();
            long last = LAST_MILLIS.get();
            long next = Math.max(now, last + 1);
            if (LAST_MILLIS.compareAndSet(last, next)) {
                return next;
            }
        }
    }

    /** 毫秒时间戳格式化为 17 位字符串 */
    private static String format(long millis) {
        return FORMATTER.format(LocalDateTime.ofInstant(Instant.ofEpochMilli(millis), ZONE_ID));
    }

    /** 生成指定长度的纯数字随机串 */
    private static String randomNumbers(int count) {
        if (count == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder(count);
        for (int i = 0; i < count; i++) {
            sb.append(ThreadLocalRandom.current().nextInt(10));
        }
        return sb.toString();
    }
}