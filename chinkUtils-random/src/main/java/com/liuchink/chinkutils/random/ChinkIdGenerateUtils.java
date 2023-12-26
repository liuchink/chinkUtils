package com.liuchink.chinkutils.random;

import java.util.List;

import com.google.common.collect.ImmutableList;
import com.liuchink.chinkutils.date.ChinkDateFormatUtils;
import com.liuchink.chinkutils.date.ChinkDateValueUtils;

import cn.hutool.core.util.RandomUtil;
import lombok.extern.slf4j.Slf4j;

/**
 * id生成器
 *
 * @author liugang
 * @since 2018/8/1 21:54
 */
@Slf4j
public final class ChinkIdGenerateUtils {
    public static final List<String> ELE = new ImmutableList.Builder<String>().add("a", "b", "c", "d", "e", "f", "g",
        "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", "y", "z").build();

    /**
     * 根据ID生成指定位数字符串
     *
     * @param id id
     * @param length length
     * @return java.lang.String
     * @author liugang
     * @since 2017-05-17 15:59
     */

    public static String toSerialCodeByConverPosition(long id, int length) {
        return CoverPosition.toSerialCode(id, length);
    }

    /**
     * 根据ID生成字符串
     *
     * @param id id
     * @param random random
     * @return java.lang.String
     * @author liugang
     * @since 2019/3/8 23:55
     */
    public static String toSerialCodeByBase62(long id, boolean random) {
        return Base.toBase62(id, random);
    }

    /**
     * 根据ID生成数字编码
     *
     * @param input input
     * @return long
     * @author liugang
     * @since 2019/3/8 23:57
     */
    public static long toSerialCodeByBase10(String input) {
        return Base.toBase10(input);
    }

    /**
     * 生成批次号码
     *
     * @param prefix prefix
     * @return java.lang.String
     * @throws InterruptedException InterruptedException
     * @author liugang
     * @since 2019/4/11 11:14
     */
    public static synchronized String batchNumber(String prefix) throws InterruptedException {
        Thread.sleep(1);
        return prefix
            + ChinkDateValueUtils.getNowDateTime().toString(ChinkDateFormatUtils.DATEFORMAT_YYYYMMDDHHMMSSSSS);
    }

    /**
     * 字母数字混合订单编号生成器
     *
     * @param strCount strCount
     * @param numCount numCount
     * @return java.lang.String
     * @throws InterruptedException InterruptedException
     * @author liugang
     * @since 2019/7/10 21:23
     */
    public static synchronized String mixtureOrderId(int strCount, int numCount) throws InterruptedException {
        Thread.sleep(3);
        StringBuilder orderId = new StringBuilder();
        orderId
            .append(ChinkDateValueUtils.getNowDateTime().toString(ChinkDateFormatUtils.DATEFORMAT_YYYYMMDDHHMMSSSSS));
        for (int i = 0; i < strCount; i++) {
            orderId.append(RandomUtil.randomEle(ELE));
        }
        orderId.append(RandomUtil.randomNumbers(numCount));
        return orderId.toString();
    }

    /**
     * 字母数字混合订单编号生成器
     *
     * @return java.lang.String
     * @throws InterruptedException InterruptedException
     * @author liugang
     * @since 2019/7/10 21:26
     */
    public static synchronized String mixtureOrderId() throws InterruptedException {
        return mixtureOrderId(4, 4);
    }

    /**
     * 简单订单编号生成器
     *
     * @param numCount numCount
     * @return java.lang.String
     * @throws InterruptedException InterruptedException
     * @author liugang
     * @since 2019/7/10 21:27
     */
    public static synchronized String simpleOrderId(int numCount) throws InterruptedException {
        Thread.sleep(3);
        return ChinkDateValueUtils.getNowDateTime().toString(ChinkDateFormatUtils.DATEFORMAT_YYYYMMDDHHMMSSSSS)
            + RandomUtil.randomNumbers(numCount);
    }

    /**
     * 简单订单编号生成器
     *
     * @return java.lang.String
     * @throws InterruptedException InterruptedException
     * @author liugang
     * @since 2019/7/10 21:28
     */
    public static synchronized String simpleOrderId() throws InterruptedException {
        return simpleOrderId(6);
    }

    /**
     * 码生成
     *
     * @param uid uid a
     * @return java.lang.String
     * @author liugang
     * @since 2019/7/10 21:28
     */
    public static synchronized String generateFfCode(long uid) {
        return FfCode.generateCode(uid);
    }

    /**
     * 码生成
     *
     * @return java.lang.String
     * @author liugang
     * @since 2019/7/10 21:28
     */
    public static synchronized String genVerifySaleCode() {
        return VerifySaleCode.genVerifySaleCode();
    }
}
