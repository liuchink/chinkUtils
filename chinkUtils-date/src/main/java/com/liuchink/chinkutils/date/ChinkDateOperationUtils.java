package com.liuchink.chinkutils.date;

import lombok.extern.slf4j.Slf4j;
import org.joda.time.*;
import org.joda.time.format.DateTimeFormat;
import org.joda.time.format.DateTimeFormatter;

import java.time.ZoneId;
import java.util.Calendar;
import java.util.Date;

/**
 * 日期操作工具类，主要提供日期加、减、前、后等相关操作
 *
 * @author liugang
 * @since 2020/12/11 9:56
 */
@Slf4j
public class ChinkDateOperationUtils {

    private ChinkDateOperationUtils() {

    }

    /**
     * 给定的日期时间date1否是大于date2日期时间
     *
     * @param localDateTime1 日期
     * @param localDateTime2 日期
     * @return boolean 比较结果
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static boolean isAfter(java.time.LocalDateTime localDateTime1, java.time.LocalDateTime localDateTime2) {
        DateTime d1 = new DateTime(localDateTime1.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
        DateTime d2 = new DateTime(localDateTime2.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
        return d1.isAfter(d2);
    }

    /**
     * 给定的日期时间date1否是大于date2日期时间
     *
     * @param date1 日期
     * @param date2 日期
     * @return boolean 比较结果
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static boolean isAfter(Date date1, Date date2) {
        DateTime d1 = new DateTime(date1);
        DateTime d2 = new DateTime(date2);
        return d1.isAfter(d2);
    }

    /**
     * 给定的日期时间date1否是大于date2日期时间
     *
     * @param date1      日期
     * @param date2      日期
     * @param dateFormat 日期格式
     * @return boolean 比较结果
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static boolean isAfter(String date1, String date2, String dateFormat) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        DateTime d1 = new DateTime(dateTimeFormatter.parseDateTime(date1));
        DateTime d2 = new DateTime(dateTimeFormatter.parseDateTime(date2));
        return d1.isAfter(d2);
    }

    /**
     * 给定的日期时间date1否是大于date2日期时间
     *
     * @param date1 日期
     * @param date2 日期
     * @return boolean 比较结果
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static boolean isAfter(String date1, String date2) {
        return isAfter(date1, date2, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /**
     * 给定的日期时间date1否是小于date2日期时间
     *
     * @param localDateTime1 日期
     * @param localDateTime2 日期
     * @return boolean 比较结果
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static boolean isBefore(java.time.LocalDateTime localDateTime1, java.time.LocalDateTime localDateTime2) {
        DateTime d1 = new DateTime(localDateTime1.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
        DateTime d2 = new DateTime(localDateTime2.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
        return d1.isBefore(d2);
    }

    /**
     * 给定的日期时间date1否是小于date2日期时间
     *
     * @param date1 日期
     * @param date2 日期
     * @return boolean 比较结果
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static boolean isBefore(Date date1, Date date2) {
        DateTime d1 = new DateTime(date1);
        DateTime d2 = new DateTime(date2);
        return d1.isBefore(d2);
    }

    /**
     * 给定的日期时间date1否是小于date2日期时间
     *
     * @param date1      日期
     * @param date2      日期
     * @param dateFormat 日期格式
     * @return boolean 比较结果
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static boolean isBefore(String date1, String date2, String dateFormat) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        DateTime d1 = new DateTime(dateTimeFormatter.parseDateTime(date1));
        DateTime d2 = new DateTime(dateTimeFormatter.parseDateTime(date2));
        return d1.isBefore(d2);
    }

    /**
     * 给定的日期时间date1否是小于date2日期时间
     *
     * @param date1 日期
     * @param date2 日期
     * @return boolean 比较结果
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static boolean isBefore(String date1, String date2) {
        return isBefore(date1, date2, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /**
     * 给定的日期时间date1否是等于date2日期时间
     *
     * @param localDateTime1 日期
     * @param localDateTime2 日期
     * @return boolean 比较结果
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static boolean isEqual(java.time.LocalDateTime localDateTime1, java.time.LocalDateTime localDateTime2) {
        DateTime d1 = new DateTime(localDateTime1.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
        DateTime d2 = new DateTime(localDateTime2.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
        return d1.isEqual(d2);
    }

    /**
     * 给定的日期时间date1否是等于date2日期时间
     *
     * @param date1 日期
     * @param date2 日期
     * @return boolean 比较结果
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static boolean isEqual(Date date1, Date date2) {
        DateTime d1 = new DateTime(date1);
        DateTime d2 = new DateTime(date2);
        return d1.isEqual(d2);
    }

    /**
     * 给定的日期时间date1否是等于date2日期时间
     *
     * @param date1      日期
     * @param date2      日期
     * @param dateFormat 日期格式
     * @return boolean 比较结果
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static boolean isEqual(String date1, String date2, String dateFormat) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        DateTime d1 = new DateTime(dateTimeFormatter.parseDateTime(date1));
        DateTime d2 = new DateTime(dateTimeFormatter.parseDateTime(date2));
        return d1.isEqual(d2);
    }

    /**
     * 给定的日期时间date1否是等于date2日期时间
     *
     * @param date1 日期
     * @param date2 日期
     * @return boolean 比较结果
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static boolean isEqual(String date1, String date2) {
        return isEqual(date1, date2, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /**
     * 给定的日期时间否是大于当前时间
     *
     * @param localDateTime date
     * @return boolean 比较结果
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static boolean isAfterNow(java.time.LocalDateTime localDateTime) {
        DateTime d1 = new DateTime(localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
        return d1.isAfterNow();
    }

    /**
     * 给定的日期时间否是大于当前时间
     *
     * @param date date
     * @return boolean 比较结果
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static boolean isAfterNow(Date date) {
        DateTime d1 = new DateTime(date);
        return d1.isAfterNow();
    }

    /**
     * 给定的日期时间否是大于当前时间
     *
     * @param date       date
     * @param dateFormat 日期格式
     * @return boolean 比较结果
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static boolean isAfterNow(String date, String dateFormat) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        DateTime d1 = new DateTime(dateTimeFormatter.parseDateTime(date));
        return d1.isAfterNow();
    }

    /**
     * 给定的日期时间否是大于当前时间
     *
     * @param date date
     * @return boolean 比较结果
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static boolean isAfterNow(String date) {
        return isAfterNow(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /**
     * 给定的日期是否小于当前时间
     *
     * @param localDateTime date
     * @return boolean 比较结果
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static boolean isBeforeNow(java.time.LocalDateTime localDateTime) {
        DateTime d1 = new DateTime(localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
        return d1.isBeforeNow();
    }

    /**
     * 给定的日期是否小于当前时间
     *
     * @param date date
     * @return boolean 比较结果
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static boolean isBeforeNow(Date date) {
        return new DateTime(date).isBeforeNow();
    }

    /**
     * 给定的日期是否小于当前时间
     *
     * @param date       date
     * @param dateFormat 日期格式
     * @return boolean 比较结果
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static boolean isBeforeNow(String date, String dateFormat) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        return new DateTime(dateTimeFormatter.parseDateTime(date)).isBeforeNow();
    }

    /**
     * 给定的日期时间否是等于当前时间
     *
     * @param localDateTime date
     * @return boolean 比较结果
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static boolean isEqualNow(java.time.LocalDateTime localDateTime) {
        DateTime d1 = new DateTime(localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
        return d1.isEqualNow();
    }

    /**
     * 给定的日期时间否是等于当前时间
     *
     * @param date date
     * @return boolean 比较结果
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static boolean isEqualNow(Date date) {
        return new DateTime(date).isEqualNow();
    }

    /**
     * 给定的日期时间否是等于当前时间
     *
     * @param date       date
     * @param dateFormat 日期格式
     * @return boolean 比较结果
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static boolean isEqualNow(String date, String dateFormat) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        return new DateTime(dateTimeFormatter.parseDateTime(date)).isEqualNow();
    }

    /**
     * 给定的日期时间否是等于当前时间
     *
     * @param date date
     * @return boolean 比较结果
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static boolean isEqualNow(String date) {
        return isEqualNow(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /**
     * 在日期date上增加count天
     *
     * @param localDateTime date
     * @param count         天数
     * @return 增加后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime addDays(java.time.LocalDateTime localDateTime, int count) {
        return new DateTime(localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()).plusDays(count);
    }

    /**
     * 在日期date上增加count天
     *
     * @param date  date
     * @param count 天数
     * @return 增加后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime addDays(Date date, int count) {
        return new DateTime(date).plusDays(count);
    }

    /**
     * 在日期date上增加count天
     *
     * @param date       date
     * @param dateFormat 日期格式
     * @param count      天数
     * @return 增加后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime addDays(String date, String dateFormat, int count) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        return new DateTime(dateTimeFormatter.parseDateTime(date)).plusDays(count);
    }

    /**
     * 在日期date上增加count天
     *
     * @param date  date
     * @param count 天数
     * @return 增加后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime addDays(String date, int count) {
        return addDays(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS, count);
    }

    /**
     * 在日期date上增加count小时
     *
     * @param localDateTime date
     * @param count         小时
     * @return 增加后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime addHours(java.time.LocalDateTime localDateTime, int count) {
        return new DateTime(localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()).plusHours(count);
    }

    /**
     * 在日期date上增加count小时
     *
     * @param date  date
     * @param count 小时
     * @return 增加后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime addHours(Date date, int count) {
        return new DateTime(date).plusHours(count);
    }

    /**
     * 在日期date上增加count小时
     *
     * @param date       date
     * @param dateFormat 日期格式
     * @param count      小时
     * @return 增加后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime addHours(String date, String dateFormat, int count) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        return new DateTime(dateTimeFormatter.parseDateTime(date)).plusHours(count);
    }

    /**
     * 在日期date上增加count小时
     *
     * @param date  date
     * @param count 小时
     * @return 增加后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime addHours(String date, int count) {
        return addHours(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS, count);
    }

    /**
     * 在日期date上增加count毫秒
     *
     * @param localDateTime date
     * @param count         毫秒
     * @return 增加后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime addMilliseconds(java.time.LocalDateTime localDateTime, int count) {
        return new DateTime(localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()).plusMillis(count);
    }

    /**
     * 在日期date上增加count毫秒
     *
     * @param date  date
     * @param count 毫秒
     * @return 增加后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime addMilliseconds(Date date, int count) {
        return new DateTime(date).plusMillis(count);
    }

    /**
     * 在日期date上增加count毫秒
     *
     * @param date       date
     * @param dateFormat dateFormat
     * @param count      毫秒
     * @return 增加后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime addMilliseconds(String date, String dateFormat, int count) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        return new DateTime(dateTimeFormatter.parseDateTime(date)).plusMillis(count);
    }

    /**
     * 在日期date上增加count毫秒
     *
     * @param date  date
     * @param count 毫秒
     * @return 增加后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime addMilliseconds(String date, int count) {
        return addMilliseconds(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS, count);
    }

    /**
     * 在日期date上增加count分钟
     *
     * @param localDateTime date
     * @param count         分钟
     * @return 增加后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime addMinutes(java.time.LocalDateTime localDateTime, int count) {
        return new DateTime(localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()).plusMinutes(count);
    }

    /**
     * 在日期date上增加count分钟
     *
     * @param date  date
     * @param count 分钟
     * @return 增加后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime addMinutes(Date date, int count) {
        return new DateTime(date).plusMinutes(count);
    }

    /**
     * 在日期date上增加count分钟
     *
     * @param date       date
     * @param dateFormat 日期格式
     * @param count      分钟
     * @return 增加后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime addMinutes(String date, String dateFormat, int count) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        return new DateTime(dateTimeFormatter.parseDateTime(date)).plusMinutes(count);
    }

    /**
     * 在日期date上增加count分钟
     *
     * @param date  date
     * @param count 分钟
     * @return 增加后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime addMinutes(String date, int count) {
        return addMinutes(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS, count);
    }

    /**
     * 在日期date上增加count月份
     *
     * @param localDateTime date
     * @param count         分钟
     * @return 增加后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime addMonths(java.time.LocalDateTime localDateTime, int count) {
        return new DateTime(localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()).plusMonths(count);
    }

    /**
     * 在日期date上增加count月份
     *
     * @param date  date
     * @param count 分钟
     * @return 增加后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime addMonths(Date date, int count) {
        return new DateTime(date).plusMonths(count);
    }

    /**
     * 在日期date上增加count分钟
     *
     * @param date       date
     * @param dateFormat 日期格式
     * @param count      分钟
     * @return 增加后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime addMonths(String date, String dateFormat, int count) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        return new DateTime(dateTimeFormatter.parseDateTime(date)).plusMonths(count);
    }

    /**
     * 在日期date上增加count分钟
     *
     * @param date  date
     * @param count 分钟
     * @return 增加后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime addMonths(String date, int count) {
        return addMonths(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS, count);
    }

    /**
     * 在日期date上增加count秒
     *
     * @param localDateTime date
     * @param count         秒数
     * @return 增加后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime addSeconds(java.time.LocalDateTime localDateTime, int count) {
        return new DateTime(localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()).plusSeconds(count);
    }

    /**
     * 在日期date上增加count秒
     *
     * @param date  date
     * @param count 秒数
     * @return 增加后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime addSeconds(Date date, int count) {
        return new DateTime(date).plusSeconds(count);
    }

    /**
     * 在日期date上增加count秒
     *
     * @param date       date
     * @param dateFormat 日期格式
     * @param count      秒数
     * @return 增加后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime addSeconds(String date, String dateFormat, int count) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        return new DateTime(dateTimeFormatter.parseDateTime(date)).plusSeconds(count);
    }

    /**
     * 在日期date上增加count秒
     *
     * @param date  date
     * @param count 秒数
     * @return 增加后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime addSeconds(String date, int count) {
        return addSeconds(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS, count);
    }

    /**
     * 在日期date上增加count星期
     *
     * @param localDateTime date
     * @param count         星期数
     * @return 增加后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime addWeeks(java.time.LocalDateTime localDateTime, int count) {
        return new DateTime(localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()).plusWeeks(count);
    }

    /**
     * 在日期date上增加count星期
     *
     * @param date  date
     * @param count 星期数
     * @return 增加后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime addWeeks(Date date, int count) {
        return new DateTime(date).plusWeeks(count);
    }

    /**
     * 在日期date上增加count分钟
     *
     * @param date       date
     * @param dateFormat 日期格式
     * @param count      星期数
     * @return 增加后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime addWeeks(String date, String dateFormat, int count) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        return new DateTime(dateTimeFormatter.parseDateTime(date)).plusWeeks(count);
    }

    /**
     * 在日期date上增加count星期
     *
     * @param date  date
     * @param count 星期数
     * @return 增加后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime addWeeks(String date, int count) {
        return addWeeks(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS, count);
    }

    /**
     * 在日期date上增加count年
     *
     * @param localDateTime date
     * @param count         年数
     * @return 增加后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime addYears(java.time.LocalDateTime localDateTime, int count) {
        return new DateTime(localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()).plusYears(count);
    }

    /**
     * 在日期date上增加count年
     *
     * @param date  date
     * @param count 年数
     * @return 增加后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime addYears(Date date, int count) {
        return new DateTime(date).plusYears(count);
    }

    /**
     * 在日期date上增加count年
     *
     * @param date       date
     * @param dateFormat 日期格式
     * @param count      年数
     * @return 增加后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime addYears(String date, String dateFormat, int count) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        return new DateTime(dateTimeFormatter.parseDateTime(date)).plusYears(count);
    }

    /**
     * 在日期date上增加count年
     *
     * @param date  date
     * @param count 年数
     * @return 增加后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime addYears(String date, int count) {
        return addYears(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS, count);
    }

    /**
     * 返回两个日期差多少年
     *
     * @param localDateTime1 开始时间
     * @param localDateTime2 结束时间
     * @return 相差年数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int betweenYear(java.time.LocalDateTime localDateTime1, java.time.LocalDateTime localDateTime2) {
        DateTime dateTime1 = new DateTime(localDateTime1.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
        DateTime dateTime2 = new DateTime(localDateTime2.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
        return Years.yearsBetween(dateTime1, dateTime2).getYears();
    }

    /**
     * 返回两个日期差多少年
     *
     * @param startDate 开始时间
     * @param endDate   结束时间
     * @return 相差年数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int betweenYear(Date startDate, Date endDate) {
        DateTime dateTime1 = new DateTime(startDate);
        DateTime dateTime2 = new DateTime(endDate);
        return Years.yearsBetween(dateTime1, dateTime2).getYears();
    }

    /**
     * 返回两个日期差多少年
     *
     * @param startDate  开始时间
     * @param endDate    结束时间
     * @param dateFormat 日期格式
     * @return 相差年数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int betweenYear(String startDate, String endDate, String dateFormat) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        DateTime dateTime1 = new DateTime(dateTimeFormatter.parseDateTime(startDate));
        DateTime dateTime2 = new DateTime(dateTimeFormatter.parseDateTime(endDate));
        return Years.yearsBetween(dateTime1, dateTime2).getYears();
    }

    /**
     * 返回两个日期差多少年
     *
     * @param startDate 开始时间
     * @param endDate   结束时间
     * @return 相差年数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int betweenYear(String startDate, String endDate) {
        return betweenYear(startDate, endDate, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /**
     * 返回两个日期差多少月
     *
     * @param localDateTime1 开始时间
     * @param localDateTime2 结束时间
     * @return 相差月数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int betweenMonth(java.time.LocalDateTime localDateTime1, java.time.LocalDateTime localDateTime2) {
        DateTime dateTime1 = new DateTime(localDateTime1.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
        DateTime dateTime2 = new DateTime(localDateTime2.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
        return Months.monthsBetween(dateTime1, dateTime2).getMonths();
    }

    /**
     * 返回两个日期差多少月
     *
     * @param startDate 开始时间
     * @param endDate   结束时间
     * @return 相差月数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int betweenMonth(Date startDate, Date endDate) {
        DateTime dateTime1 = new DateTime(startDate);
        DateTime dateTime2 = new DateTime(endDate);
        return Months.monthsBetween(dateTime1, dateTime2).getMonths();
    }

    /**
     * 返回两个日期差多少月
     *
     * @param startDate  开始时间
     * @param endDate    结束时间
     * @param dateFormat 日期格式
     * @return 相差月数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int betweenMonth(String startDate, String endDate, String dateFormat) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        DateTime dateTime1 = new DateTime(dateTimeFormatter.parseDateTime(startDate));
        DateTime dateTime2 = new DateTime(dateTimeFormatter.parseDateTime(endDate));
        return Months.monthsBetween(dateTime1, dateTime2).getMonths();
    }

    /**
     * 返回两个日期差多少月
     *
     * @param startDate 开始时间
     * @param endDate   结束时间
     * @return 相差月数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int betweenMonth(String startDate, String endDate) {
        return betweenMonth(startDate, endDate, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /**
     * 返回两个日期差多少天
     *
     * @param localDateTime1 开始时间
     * @param localDateTime2 结束时间
     * @return 相差天数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int betweenDays(java.time.LocalDateTime localDateTime1, java.time.LocalDateTime localDateTime2) {
        DateTime dateTime1 = new DateTime(localDateTime1.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
        DateTime dateTime2 = new DateTime(localDateTime2.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
        return Days.daysBetween(dateTime1, dateTime2).getDays();
    }

    /**
     * 返回两个日期差多少天
     *
     * @param startDate 开始时间
     * @param endDate   结束时间
     * @return 相差天数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int betweenDays(Date startDate, Date endDate) {
        DateTime dateTime1 = new DateTime(startDate);
        DateTime dateTime2 = new DateTime(endDate);
        return Days.daysBetween(dateTime1, dateTime2).getDays();
    }

    /**
     * 返回两个日期差多少天
     *
     * @param startDate  开始时间
     * @param endDate    结束时间
     * @param dateFormat 日期格式
     * @return 相差天数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int betweenDays(String startDate, String endDate, String dateFormat) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        DateTime dateTime1 = new DateTime(dateTimeFormatter.parseDateTime(startDate));
        DateTime dateTime2 = new DateTime(dateTimeFormatter.parseDateTime(endDate));
        return Days.daysBetween(dateTime1, dateTime2).getDays();
    }

    /**
     * 返回两个日期差多少年
     *
     * @param startDate 开始时间
     * @param endDate   结束时间
     * @return 相差年数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int betweenDays(String startDate, String endDate) {
        return betweenDays(startDate, endDate, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /**
     * 返回两个日期差多少小时
     *
     * @param localDateTime1 开始时间
     * @param localDateTime2 结束时间
     * @return 相差小时数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int betweenHour(java.time.LocalDateTime localDateTime1, java.time.LocalDateTime localDateTime2) {
        DateTime dateTime1 = new DateTime(localDateTime1.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
        DateTime dateTime2 = new DateTime(localDateTime2.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
        return Hours.hoursBetween(dateTime1, dateTime2).getHours();
    }

    /**
     * 返回两个日期差多少小时
     *
     * @param startDate 开始时间
     * @param endDate   结束时间
     * @return 相差小时数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int betweenHour(Date startDate, Date endDate) {
        DateTime dateTime1 = new DateTime(startDate);
        DateTime dateTime2 = new DateTime(endDate);
        return Hours.hoursBetween(dateTime1, dateTime2).getHours();
    }

    /**
     * 返回两个日期差多少小时
     *
     * @param startDate  开始时间
     * @param endDate    结束时间
     * @param dateFormat 日期格式
     * @return 相差小时数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int betweenHour(String startDate, String endDate, String dateFormat) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        DateTime dateTime1 = new DateTime(dateTimeFormatter.parseDateTime(startDate));
        DateTime dateTime2 = new DateTime(dateTimeFormatter.parseDateTime(endDate));
        return Hours.hoursBetween(dateTime1, dateTime2).getHours();
    }

    /**
     * 返回两个日期差多少小时
     *
     * @param startDate 开始时间
     * @param endDate   结束时间
     * @return 相差小时数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int betweenHour(String startDate, String endDate) {
        return betweenHour(startDate, endDate, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /**
     * 返回两个日期差多少分钟数
     *
     * @param localDateTime1 开始时间
     * @param localDateTime2 结束时间
     * @return 相差分钟数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int betweenMinute(java.time.LocalDateTime localDateTime1, java.time.LocalDateTime localDateTime2) {
        DateTime dateTime1 = new DateTime(localDateTime1.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
        DateTime dateTime2 = new DateTime(localDateTime2.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
        return Minutes.minutesBetween(dateTime1, dateTime2).getMinutes();
    }

    /**
     * 返回两个日期差多少分钟
     *
     * @param startDate 开始时间
     * @param endDate   结束时间
     * @return 相差分钟数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int betweenMinute(Date startDate, Date endDate) {
        DateTime dateTime1 = new DateTime(startDate);
        DateTime dateTime2 = new DateTime(endDate);
        return Minutes.minutesBetween(dateTime1, dateTime2).getMinutes();
    }

    /**
     * 返回两个日期差多少分钟
     *
     * @param startDate  开始时间
     * @param endDate    结束时间
     * @param dateFormat 日期格式
     * @return 相差分钟数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int betweenMinute(String startDate, String endDate, String dateFormat) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        DateTime dateTime1 = new DateTime(dateTimeFormatter.parseDateTime(startDate));
        DateTime dateTime2 = new DateTime(dateTimeFormatter.parseDateTime(endDate));
        return Minutes.minutesBetween(dateTime1, dateTime2).getMinutes();
    }

    /**
     * 返回两个日期差多少分钟
     *
     * @param startDate 开始时间
     * @param endDate   结束时间
     * @return 相差分钟数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int betweenMinute(String startDate, String endDate) {
        return betweenMinute(startDate, endDate, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /**
     * 返回两个日期差多少秒
     *
     * @param localDateTime1 开始时间
     * @param localDateTime2 结束时间
     * @return 相差分钟数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int betweenSecond(java.time.LocalDateTime localDateTime1, java.time.LocalDateTime localDateTime2) {
        DateTime dateTime1 = new DateTime(localDateTime1.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
        DateTime dateTime2 = new DateTime(localDateTime2.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
        return Seconds.secondsBetween(dateTime1, dateTime2).getSeconds();
    }

    /**
     * 返回两个日期差多少秒
     *
     * @param startDate 开始时间
     * @param endDate   结束时间
     * @return 相差分钟数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int betweenSecond(Date startDate, Date endDate) {
        DateTime dateTime1 = new DateTime(startDate);
        DateTime dateTime2 = new DateTime(endDate);
        return Seconds.secondsBetween(dateTime1, dateTime2).getSeconds();
    }

    /**
     * 返回两个日期差多少秒
     *
     * @param startDate  开始时间
     * @param endDate    结束时间
     * @param dateFormat 日期格式
     * @return 相差秒数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int betweenSecond(String startDate, String endDate, String dateFormat) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        DateTime dateTime1 = new DateTime(dateTimeFormatter.parseDateTime(startDate));
        DateTime dateTime2 = new DateTime(dateTimeFormatter.parseDateTime(endDate));
        return Seconds.secondsBetween(dateTime1, dateTime2).getSeconds();
    }

    /**
     * 返回两个日期差多少秒
     *
     * @param startDate 开始时间
     * @param endDate   结束时间
     * @return 相差分钟数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int betweenSecond(String startDate, String endDate) {
        return betweenSecond(startDate, endDate, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /**
     * 比较两个日期大小
     *
     * @param localDateTime1 日期
     * @param localDateTime2 日期
     * @return boolean 比较结果
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int compareTo(java.time.LocalDateTime localDateTime1, java.time.LocalDateTime localDateTime2) {
        DateTime d1 = new DateTime(localDateTime1.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
        DateTime d2 = new DateTime(localDateTime2.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
        return d1.compareTo(d2);
    }

    /**
     * 比较两个日期大小
     *
     * @param date1 日期
     * @param date2 日期
     * @return boolean 比较结果
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int compareTo(Date date1, Date date2) {
        DateTime dateTime1 = new DateTime(date1);
        DateTime dateTime2 = new DateTime(date2);
        return dateTime1.compareTo(dateTime2);
    }

    /**
     * 比较两个日期大小
     *
     * @param date1      日期
     * @param date2      日期
     * @param dateFormat 日期格式
     * @return boolean 比较结果
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int compareTo(String date1, String date2, String dateFormat) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        DateTime dateTime1 = new DateTime(dateTimeFormatter.parseDateTime(date1));
        DateTime dateTime2 = new DateTime(dateTimeFormatter.parseDateTime(date2));
        return dateTime1.compareTo(dateTime2);
    }

    /**
     * 比较两个日期大小
     *
     * @param date1 日期
     * @param date2 日期
     * @return boolean 比较结果
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int compareTo(String date1, String date2) {
        return compareTo(date1, date2, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /**
     * 判断给定的日期是否在开始日期与结束日期之间
     *
     * @param localDateTime1 开始时间
     * @param localDateTime2 结束时间
     * @param localDateTime  比较的日期
     * @return boolean 比较结果
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static boolean contains(java.time.LocalDateTime localDateTime1, java.time.LocalDateTime localDateTime2, java.time.LocalDateTime localDateTime) {
        DateTime dateTime1 = new DateTime(localDateTime1.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
        DateTime dateTime2 = new DateTime(localDateTime2.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
        DateTime dateTime3 = new DateTime(localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
        Interval interval = new Interval(dateTime1, dateTime2);
        return interval.contains(dateTime3);
    }

    /**
     * 判断给定的日期是否在开始日期与结束日期之间
     *
     * @param startDate 开始时间
     * @param endDate   结束时间
     * @param date      比较的日期
     * @return boolean 比较结果
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static boolean contains(Date startDate, Date endDate, Date date) {
        DateTime dateTime1 = new DateTime(startDate);
        DateTime dateTime2 = new DateTime(endDate);
        DateTime dateTime3 = new DateTime(date);
        Interval interval = new Interval(dateTime1, dateTime2);
        return interval.contains(dateTime3);
    }

    /**
     * 判断给定的日期是否在开始日期与结束日期之间
     *
     * @param startDate  开始时间
     * @param endDate    结束时间
     * @param date       比较的日期
     * @param dateFormat 日期格式
     * @return boolean 比较结果
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static boolean contains(String startDate, String endDate, String date, String dateFormat) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        DateTime dateTime1 = new DateTime(dateTimeFormatter.parseDateTime(startDate));
        DateTime dateTime2 = new DateTime(dateTimeFormatter.parseDateTime(endDate));
        DateTime dateTime3 = new DateTime(dateTimeFormatter.parseDateTime(date));
        Interval interval = new Interval(dateTime1, dateTime2);
        return interval.contains(dateTime3);
    }

    /**
     * 判断给定的日期是否在开始日期与结束日期之间
     *
     * @param startDate 开始时间
     * @param endDate   结束时间
     * @param date      比较的日期
     * @return boolean 比较结果
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static boolean contains(String startDate, String endDate, String date) {
        return contains(startDate, endDate, date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /**
     * 判断日期是否为工作日(周六和周日为非工作日)
     *
     * @param localDateTime date
     * @return boolean 比较结果
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static boolean isWorkDay(java.time.LocalDateTime localDateTime) {
        DateTime dt = new DateTime(localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
        int week = dt.getDayOfWeek();
        // Joda-Time 中 Monday is 1, Sunday is 7
        return !(week == DateTimeConstants.SUNDAY || week == DateTimeConstants.SATURDAY);
    }

    /**
     * 判断日期是否为工作日(周六和周日为非工作日)
     *
     * @param date date
     * @return boolean 比较结果
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static boolean isWorkDay(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        int week = calendar.get(Calendar.DAY_OF_WEEK);
        return !(week == Calendar.SUNDAY || week == Calendar.SATURDAY);
    }

    /**
     * 判断日期是否为工作日(周六和周日为非工作日)
     *
     * @param date       date
     * @param dateFormat 日期格式
     * @return boolean 比较结果
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static boolean isWorkDay(String date, String dateFormat) {
        Date toDate =
                ChinkDateFormatUtils.toDateTime(ChinkDateFormatUtils.toDateTime(date).toString(dateFormat)).toDate();
        Calendar calendar = Calendar.getInstance();
        assert toDate != null;
        calendar.setTime(toDate);
        int week = calendar.get(Calendar.DAY_OF_WEEK);
        return !(week == Calendar.SUNDAY || week == Calendar.SATURDAY);
    }

    /**
     * 判断日期是否为工作日(周六和周日为非工作日)
     *
     * @param date date
     * @return boolean 比较结果
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static boolean isWorkDay(String date) {
        return isWorkDay(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /**
     * 在日期date上减少count天
     *
     * @param localDateTime date
     * @param count         天数
     * @return java.util.Date 减少后的天数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime subtractionDays(java.time.LocalDateTime localDateTime, int count) {
        return new DateTime(localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()).minusDays(count);
    }

    /**
     * 在日期date上减少count天
     *
     * @param date  date
     * @param count 天数
     * @return java.util.Date 减少后的天数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime subtractionDays(Date date, int count) {
        return new DateTime(date).minusDays(count);
    }

    /**
     * 在日期date上减少count天
     *
     * @param date       date
     * @param dateFormat 日期格式
     * @param count      天数
     * @return java.util.Date 减少后的天数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime subtractionDays(String date, String dateFormat, int count) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        return new DateTime(dateTimeFormatter.parseDateTime(date)).minusDays(count);
    }

    /**
     * 在日期date上减少count天
     *
     * @param date  date
     * @param count 天数
     * @return java.util.Date 减少后的天数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime subtractionDays(String date, int count) {
        return subtractionDays(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS, count);
    }

    /**
     * 在日期date上减少count小时
     *
     * @param localDateTime date
     * @param count         小时
     * @return java.util.Date 减少后的小时
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime subtractionHours(java.time.LocalDateTime localDateTime, int count) {
        return new DateTime(localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()).minusHours(count);
    }

    /**
     * 在日期date上减少count小时
     *
     * @param date  date
     * @param count 小时
     * @return java.util.Date 减少后的小时
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime subtractionHours(Date date, int count) {
        return new DateTime(date).minusHours(count);
    }

    /**
     * 在日期date上减少count小时
     *
     * @param date       date
     * @param dateFormat 日期格式
     * @param count      天数
     * @return java.util.Date 减少后的小时
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime subtractionHours(String date, String dateFormat, int count) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        return new DateTime(dateTimeFormatter.parseDateTime(date)).minusHours(count);
    }

    /**
     * 在日期date上减少count小时
     *
     * @param date  date
     * @param count 小时
     * @return java.util.Date 减少后的天数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime subtractionHours(String date, int count) {
        return subtractionHours(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS, count);
    }

    /**
     * 在日期date上减少count毫秒
     *
     * @param localDateTime date
     * @param count         毫秒
     * @return java.util.Date 减少后的毫秒
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime subtractionMilliseconds(java.time.LocalDateTime localDateTime, int count) {
        return new DateTime(localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()).minusMillis(count);
    }

    /**
     * 在日期date上减少count毫秒
     *
     * @param date  date
     * @param count 毫秒
     * @return java.util.Date 减少后的毫秒
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime subtractionMilliseconds(Date date, int count) {
        return new DateTime(date).minusMillis(count);
    }

    /**
     * 在日期date上减少count毫秒
     *
     * @param date       date
     * @param dateFormat 日期格式
     * @param count      毫秒
     * @return java.util.Date 减少后的毫秒
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime subtractionMilliseconds(String date, String dateFormat, int count) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        return new DateTime(dateTimeFormatter.parseDateTime(date)).minusMillis(count);
    }

    /**
     * 在日期date上减少count毫秒
     *
     * @param date  date
     * @param count 毫秒
     * @return java.util.Date 减少后的毫秒
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime subtractionMilliseconds(String date, int count) {
        return subtractionMilliseconds(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS, count);
    }

    /**
     * 在日期date上减少count分钟
     *
     * @param localDateTime date
     * @param count         分钟
     * @return java.util.Date 减少后的分钟
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime subtractionMinutes(java.time.LocalDateTime localDateTime, int count) {
        return new DateTime(localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()).minusMinutes(count);
    }

    /**
     * 在日期date上减少count分钟
     *
     * @param date  date
     * @param count 分钟
     * @return java.util.Date 减少后的分钟数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime subtractionMinutes(Date date, int count) {
        return new DateTime(date).minusMinutes(count);
    }

    /**
     * 在日期date上减少count分钟
     *
     * @param date       date
     * @param dateFormat 日期格式
     * @param count      分钟
     * @return java.util.Date 减少后的分钟数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime subtractionMinutes(String date, String dateFormat, int count) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        return new DateTime(dateTimeFormatter.parseDateTime(date)).minusMinutes(count);
    }

    /**
     * 在日期date上减少count分钟
     *
     * @param date  date
     * @param count 分钟
     * @return java.util.Date 减少后的分钟数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime subtractionMinutes(String date, int count) {
        return subtractionMinutes(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS, count);
    }

    /**
     * 在日期date上减少count月份
     *
     * @param localDateTime date
     * @param count         月份
     * @return java.util.Date 减少后的天数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime subtractionMonths(java.time.LocalDateTime localDateTime, int count) {
        return new DateTime(localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()).minusMonths(count);
    }

    /**
     * 在日期date上减少count月份
     *
     * @param date  date
     * @param count 月份
     * @return java.util.Date 减少后的天数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime subtractionMonths(Date date, int count) {
        return new DateTime(date).minusMonths(count);
    }

    /**
     * 在日期date上减少count月份
     *
     * @param date       date
     * @param dateFormat 日期格式
     * @param count      月份
     * @return java.util.Date 减少后的天数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime subtractionMonths(String date, String dateFormat, int count) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        return new DateTime(dateTimeFormatter.parseDateTime(date)).minusMonths(count);
    }

    /**
     * 在日期date上减少count月份
     *
     * @param date  date
     * @param count 月份
     * @return java.util.Date 减少后的天数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime subtractionMonths(String date, int count) {
        return subtractionMonths(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS, count);
    }

    /**
     * 在日期date上减少count秒数
     *
     * @param localDateTime date
     * @param count         秒数
     * @return java.util.Date 减少后的秒数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime subtractionSeconds(java.time.LocalDateTime localDateTime, int count) {
        return new DateTime(localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()).minusSeconds(count);
    }

    /**
     * 在日期date上减少count秒数
     *
     * @param date  date
     * @param count 秒数
     * @return java.util.Date 减少后的秒数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime subtractionSeconds(Date date, int count) {
        return new DateTime(date).minusSeconds(count);
    }

    /**
     * 在日期date上减少count秒数
     *
     * @param date       date
     * @param dateFormat 日期格式
     * @param count      秒数
     * @return java.util.Date 减少后的秒数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime subtractionSeconds(String date, String dateFormat, int count) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        return new DateTime(dateTimeFormatter.parseDateTime(date)).minusSeconds(count);
    }

    /**
     * 在日期date上减少count秒数
     *
     * @param date  date
     * @param count 秒数
     * @return java.util.Date 减少后的秒数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime subtractionSeconds(String date, int count) {
        return subtractionSeconds(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS, count);
    }

    /**
     * 在日期date上减少count周
     *
     * @param localDateTime date
     * @param count         秒数
     * @return java.util.Date 减少后的秒数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime subtractionWeeks(java.time.LocalDateTime localDateTime, int count) {
        return new DateTime(localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()).minusWeeks(count);
    }

    /**
     * 在日期date上减少count周
     *
     * @param date  date
     * @param count 秒数
     * @return java.util.Date 减少后的秒数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime subtractionWeeks(Date date, int count) {
        return new DateTime(date).minusWeeks(count);
    }

    /**
     * 在日期date上减少count周
     *
     * @param date       date
     * @param dateFormat 日期格式
     * @param count      周数
     * @return java.util.Date 减少后的秒数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime subtractionWeeks(String date, String dateFormat, int count) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        return new DateTime(dateTimeFormatter.parseDateTime(date)).minusWeeks(count);
    }

    /**
     * 在日期date上减少count周
     *
     * @param date  date
     * @param count 周数
     * @return java.util.Date 减少后的秒数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime subtractionWeeks(String date, int count) {
        return subtractionWeeks(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS, count);
    }

    /**
     * 在日期date上减少count年数
     *
     * @param localDateTime date
     * @param count         年数
     * @return java.util.Date 减少后的年数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime subtractionYears(java.time.LocalDateTime localDateTime, int count) {
        return new DateTime(localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()).minusYears(count);
    }

    /**
     * 在日期date上减少count年数
     *
     * @param date  date
     * @param count 年数
     * @return java.util.Date 减少后的年数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime subtractionYears(Date date, int count) {
        return new DateTime(date).minusYears(count);
    }

    /**
     * 在日期date上减少count年数
     *
     * @param date       date
     * @param dateFormat 日期格式
     * @param count      年数
     * @return java.util.Date 减少后的年数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime subtractionYears(String date, String dateFormat, int count) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        return new DateTime(dateTimeFormatter.parseDateTime(date)).minusYears(count);
    }

    /**
     * 在日期date上减少count年数
     *
     * @param date  date
     * @param count 年数
     * @return java.util.Date 减少后的年数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime subtractionYears(String date, int count) {
        return subtractionYears(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS, count);
    }
}