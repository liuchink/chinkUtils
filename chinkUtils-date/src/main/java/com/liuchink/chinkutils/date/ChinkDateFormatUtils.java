package com.liuchink.chinkutils.date;

import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.time.StopWatch;
import org.joda.time.DateTime;
import org.joda.time.Seconds;
import org.joda.time.format.DateTimeFormat;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;

/**
 * 日期格式化工具类
 *
 * @author liugang
 * @since 2020/12/11 9:56
 */
@Slf4j
public class ChinkDateFormatUtils {

    public static final String DATEFORMAT_YYYY = "yyyy";
    public static final String DATEFORMAT_YYYY_MM = "yyyy-MM";
    public static final String DATEFORMAT_YYYYIMM = "yyyy/MM";
    public static final String DATEFORMAT_YYYYMM = "yyyyMM";
    public static final String DATEFORMAT_YYYY_MM_DD = "yyyy-MM-dd";
    public static final String DATEFORMAT_YYYYIMMIDD = "yyyy/MM/dd";
    public static final String DATEFORMAT_YYYYMMDD = "yyyyMMdd";
    public static final String DATEFORMAT_YYYY_MM_DD_HH_MM_SS = "yyyy-MM-dd HH:mm:ss";
    public static final String DATEFORMAT_YYYYIMMIDD_HH_MM_SS = "yyyy/MM/dd HH:mm:ss";
    public static final String DATEFORMAT_YYYYMMDDHHMMSS = "yyyyMMddHHmmss";
    public static final String DATEFORMAT_YYYY_MM_DD_HH_MM_SS_SSS = "yyyy-MM-dd HH:mm:ss SSS";
    public static final String DATEFORMAT_YYYYIMMIDD_HH_MM_SS_SSS = "yyyy/MM/dd HH:mm:ss SSS";
    public static final String DATEFORMAT_YYYYMMDDHHMMSSSSS = "yyyyMMddHHmmssSSS";
    public static final String DATEFORMAT_HH_MM = "HH:mm";
    public static final String DATEFORMAT_HH_MM_SS = "HH:mm:ss";
    public static final int ONE_YEAR_DAY = 365;
    public static final int ONE_DAY_HOURS = 24;
    public static final int ONE_MINUTE_SECOND = 60;
    public static final int ONE_HOUR_SECOND = 3600;
    public static final int MONTH_31 = 31;
    public static final int MONTH_30 = 30;
    public static final int MONTH_28 = 28;

    private ChinkDateFormatUtils() {}

    /**
     * 将给定的日期类型转换成字符串类型
     *
     * @param date date
     * @return java.lang.String 转换后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime toDateTime(Date date) {
        return new DateTime(date);
    }

    /**
     * 将给定的日期类型转换成字符串类型
     *
     * @param date date
     * @return java.lang.String 转换后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime toDateTime(String date) {
        return new DateTime(date);
    }

    /**
     * 将给定的日期类型转换成字符串类型
     *
     * @param date date
     * @return java.lang.String 转换后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime toDateTime(Long date) {
        return new DateTime(date);
    }

    /**
     * 将给定的日期类型转换成字符串类型
     *
     * @param date date
     * @return java.lang.String 转换后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime toDateTime(String date, String dateFormat) {
        return DateTime.parse(date, DateTimeFormat.forPattern(dateFormat));
    }

    /**
     * 将给定的日期类型转换成字符串类型
     *
     * @param localDateTime localDateTime
     * @return java.lang.String 转换后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime toDateTime(LocalDateTime localDateTime) {
        return new DateTime(localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
    }

    /**
     * 将给定的日期类型转换成字符串类型
     *
     * @param localDateTime localDateTime
     * @return java.lang.String 转换后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date toDate(LocalDateTime localDateTime) {
        return Date.from(localDateTime.atZone(ZoneId.systemDefault()).toInstant());
    }

    /**
     *
     * 转换
     *
     * @param dateTime dateTime
     *
     * @return java.time.LocalDateTime
     * @author liugang
     * @since 2026/1/15 13:43
     */
    public static LocalDateTime toLocalDateTime(DateTime dateTime) {
        return LocalDateTime.ofInstant(java.time.Instant.ofEpochMilli(dateTime.getMillis()), ZoneId.systemDefault());
    }

    /**
     *
     * 转换
     *
     * @param date date
     *
     * @return java.time.LocalDateTime
     * @author liugang
     * @since 2026/1/15 13:43
     */
    public static LocalDateTime toLocalDateTime(Date date) {
        return date.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
    }

    /**
     *
     * 转换
     *
     * @param date date
     *
     * @return java.time.LocalDateTime
     * @author liugang
     * @since 2026/1/15 13:43
     */
    public static LocalDateTime toLocalDateTime(String date, String dateFormat) {
        return LocalDateTime.parse(date, DateTimeFormatter.ofPattern(dateFormat));
    }

    /**
     *
     * 转换
     *
     * @param date date
     *
     * @return java.time.LocalDateTime
     * @author liugang
     * @since 2026/1/15 13:43
     */
    public static LocalDateTime toLocalDateTime(String date) {
        return LocalDateTime.parse(date);
    }

    /**
     *
     * LocalDateTime格式化
     *
     * @param localDateTime localDateTime
     *
     * @return java.time.LocalDateTime
     * @author liugang
     * @since 2026/1/15 13:43
     */
    public static String formateLocalDateTime(LocalDateTime localDateTime) {
        return DateTimeFormatter.ofPattern(DATEFORMAT_YYYY_MM_DD_HH_MM_SS).format(localDateTime);
    }

    /**
     *
     * LocalDateTime格式化
     *
     * @param localDateTime localDateTime
     *
     * @return java.time.LocalDateTime
     * @author liugang
     * @since 2026/1/15 13:43
     */
    public static String formateLocalDateTime(LocalDateTime localDateTime, String dateFormat) {
        return DateTimeFormatter.ofPattern(dateFormat).format(localDateTime);
    }

    /**
     * 根据给定的秒数，格式化为HH:mm:ss格式
     *
     * @param secondValue 秒数
     * @return java.lang.String 格式化后的字符串
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static String formatSecond(int secondValue) {
        Seconds seconds = Seconds.seconds(secondValue);
        int hours = seconds.toStandardHours().getHours();
        int minutes = seconds.toStandardMinutes().getMinutes() % ONE_MINUTE_SECOND;
        int second = secondValue % ONE_HOUR_SECOND % ONE_MINUTE_SECOND;
        return hours + ":" + minutes + ":" + second;
    }

    /**
     * 简单时间计数器，没有具体功能，只是作为样例代码记录
     */
    private void stopWatch() {
        StopWatch st = new StopWatch();
        st.start();
        // 具体业务逻辑
        st.stop();
        log.debug("花费时间：" + st.getTime() + "毫秒");
    }
}
