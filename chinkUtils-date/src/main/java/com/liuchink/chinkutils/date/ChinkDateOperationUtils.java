package com.liuchink.chinkutils.date;

import java.util.Calendar;
import java.util.Date;

import org.joda.time.*;
import org.joda.time.format.DateTimeFormat;
import org.joda.time.format.DateTimeFormatter;

import lombok.extern.slf4j.Slf4j;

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
     * @param date1 日期
     * @param date2 日期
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
     * @param date1 日期
     * @param date2 日期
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
     * @param date1 日期
     * @param date2 日期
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
     * @param date 日期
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
     * @param date 日期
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
     * @param date 日期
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
     * @param date 日期
     * @return boolean 比较结果
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static boolean isBeforeNow(Date date) {
        DateTime d1 = new DateTime(date);
        return d1.isBeforeNow();
    }

    /**
     * 给定的日期是否小于当前时间
     *
     * @param date 日期
     * @param dateFormat 日期格式
     * @return boolean 比较结果
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static boolean isBeforeNow(String date, String dateFormat) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        DateTime d1 = new DateTime(dateTimeFormatter.parseDateTime(date));
        return d1.isBeforeNow();
    }

    /**
     * 给定的日期时间否是等于当前时间
     *
     * @param date 日期
     * @return boolean 比较结果
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static boolean isEqualNow(Date date) {
        DateTime d1 = new DateTime(date);
        return d1.isEqualNow();
    }

    /**
     * 给定的日期时间否是等于当前时间
     *
     * @param date 日期
     * @param dateFormat 日期格式
     * @return boolean 比较结果
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static boolean isEqualNow(String date, String dateFormat) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        DateTime d1 = new DateTime(dateTimeFormatter.parseDateTime(date));
        return d1.isEqualNow();
    }

    /**
     * 给定的日期时间否是等于当前时间
     *
     * @param date 日期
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
     * @param date 日期
     * @param count 天数
     * @return 增加后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date addDays(Date date, int count) {
        DateTime dateTime = new DateTime(date);
        return dateTime.plusDays(count).toDate();
    }

    /**
     * 在日期date上增加count天
     *
     * @param date 日期
     * @param dateFormat 日期格式
     * @param count 天数
     * @return 增加后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date addDays(String date, String dateFormat, int count) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        DateTime dateTime = new DateTime(dateTimeFormatter.parseDateTime(date));
        return dateTime.plusDays(count).toDate();
    }

    /**
     * 在日期date上增加count天
     *
     * @param date 日期
     * @param count 天数
     * @return 增加后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date addDays(String date, int count) {
        return addDays(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS, count);
    }

    /**
     * 在日期date上增加count小时
     *
     * @param date 日期
     * @param count 小时
     * @return 增加后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date addHours(Date date, int count) {
        DateTime dateTime = new DateTime(date);
        return dateTime.plusHours(count).toDate();
    }

    /**
     * 在日期date上增加count小时
     *
     * @param date 日期
     * @param dateFormat 日期格式
     * @param count 小时
     * @return 增加后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date addHours(String date, String dateFormat, int count) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        DateTime dateTime = new DateTime(dateTimeFormatter.parseDateTime(date));
        return dateTime.plusHours(count).toDate();
    }

    /**
     * 在日期date上增加count小时
     *
     * @param date 日期
     * @param count 小时
     * @return 增加后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date addHours(String date, int count) {
        return addHours(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS, count);
    }

    /**
     * 在日期date上增加count毫秒
     *
     * @param date 日期
     * @param count 毫秒
     * @return 增加后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date addMilliseconds(Date date, int count) {
        DateTime dateTime = new DateTime(date);
        return dateTime.plusMillis(count).toDate();
    }

    /**
     * 在日期date上增加count毫秒
     *
     * @param date 日期
     * @param dateFormat dateFormat
     * @param count 毫秒
     * @return 增加后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date addMilliseconds(String date, String dateFormat, int count) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        DateTime dateTime = new DateTime(dateTimeFormatter.parseDateTime(date));
        return dateTime.plusMillis(count).toDate();
    }

    /**
     * 在日期date上增加count毫秒
     *
     * @param date 日期
     * @param count 毫秒
     * @return 增加后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date addMilliseconds(String date, int count) {
        return addMilliseconds(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS, count);
    }

    /**
     * 在日期date上增加count分钟
     *
     * @param date 日期
     * @param count 分钟
     * @return 增加后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date addMinutes(Date date, int count) {
        DateTime dateTime = new DateTime(date);
        return dateTime.plusMinutes(count).toDate();

    }

    /**
     * 在日期date上增加count分钟
     *
     * @param date 日期
     * @param dateFormat 日期格式
     * @param count 分钟
     * @return 增加后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date addMinutes(String date, String dateFormat, int count) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        DateTime dateTime = new DateTime(dateTimeFormatter.parseDateTime(date));
        return dateTime.plusMinutes(count).toDate();
    }

    /**
     * 在日期date上增加count分钟
     *
     * @param date 日期
     * @param count 分钟
     * @return 增加后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date addMinutes(String date, int count) {
        return addMinutes(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS, count);
    }

    /**
     * 在日期date上增加count月份
     *
     * @param date 日期
     * @param count 分钟
     * @return 增加后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date addMonths(Date date, int count) {
        DateTime dateTime = new DateTime(date);
        return dateTime.plusMonths(count).toDate();
    }

    /**
     * 在日期date上增加count分钟
     *
     * @param date 日期
     * @param dateFormat 日期格式
     * @param count 分钟
     * @return 增加后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date addMonths(String date, String dateFormat, int count) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        DateTime dateTime = new DateTime(dateTimeFormatter.parseDateTime(date));
        return dateTime.plusMonths(count).toDate();
    }

    /**
     * 在日期date上增加count分钟
     *
     * @param date 日期
     * @param count 分钟
     * @return 增加后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date addMonths(String date, int count) {
        return addMonths(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS, count);
    }

    /**
     * 在日期date上增加count秒
     *
     * @param date 日期
     * @param count 秒数
     * @return 增加后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date addSeconds(Date date, int count) {
        DateTime dateTime = new DateTime(date);
        return dateTime.plusSeconds(count).toDate();

    }

    /**
     * 在日期date上增加count秒
     *
     * @param date 日期
     * @param dateFormat 日期格式
     * @param count 秒数
     * @return 增加后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date addSeconds(String date, String dateFormat, int count) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        DateTime dateTime = new DateTime(dateTimeFormatter.parseDateTime(date));
        return dateTime.plusSeconds(count).toDate();
    }

    /**
     * 在日期date上增加count秒
     *
     * @param date 日期
     * @param count 秒数
     * @return 增加后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date addSeconds(String date, int count) {
        return addSeconds(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS, count);
    }

    /**
     * 在日期date上增加count星期
     *
     * @param date 日期
     * @param count 星期数
     * @return 增加后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date addWeeks(Date date, int count) {
        DateTime dateTime = new DateTime(date);
        return dateTime.plusWeeks(count).toDate();
    }

    /**
     * 在日期date上增加count分钟
     *
     * @param date 日期
     * @param dateFormat 日期格式
     * @param count 星期数
     * @return 增加后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date addWeeks(String date, String dateFormat, int count) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        DateTime dateTime = new DateTime(dateTimeFormatter.parseDateTime(date));
        return dateTime.plusWeeks(count).toDate();
    }

    /**
     * 在日期date上增加count星期
     *
     * @param date 日期
     * @param count 星期数
     * @return 增加后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date addWeeks(String date, int count) {
        return addWeeks(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS, count);
    }

    /**
     * 在日期date上增加count年
     *
     * @param date 日期
     * @param count 年数
     * @return 增加后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date addYears(Date date, int count) {
        DateTime dateTime = new DateTime(date);
        return dateTime.plusYears(count).toDate();
    }

    /**
     * 在日期date上增加count年
     *
     * @param date 日期
     * @param dateFormat 日期格式
     * @param count 年数
     * @return 增加后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date addYears(String date, String dateFormat, int count) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        DateTime dateTime = new DateTime(dateTimeFormatter.parseDateTime(date));
        return dateTime.plusYears(count).toDate();
    }

    /**
     * 在日期date上增加count年
     *
     * @param date 日期
     * @param count 年数
     * @return 增加后的日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date addYears(String date, int count) {
        return addYears(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS, count);
    }

    /**
     * 返回两个日期差多少年
     *
     * @param startDate 开始时间
     * @param endDate 结束时间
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
     * @param startDate 开始时间
     * @param endDate 结束时间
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
     * @param endDate 结束时间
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
     * @param startDate 开始时间
     * @param endDate 结束时间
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
     * @param startDate 开始时间
     * @param endDate 结束时间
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
     * @param endDate 结束时间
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
     * @param startDate 开始时间
     * @param endDate 结束时间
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
     * @param startDate 开始时间
     * @param endDate 结束时间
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
     * @param endDate 结束时间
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
     * @param startDate 开始时间
     * @param endDate 结束时间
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
     * @param startDate 开始时间
     * @param endDate 结束时间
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
     * @param endDate 结束时间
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
     * @param startDate 开始时间
     * @param endDate 结束时间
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
     * @param startDate 开始时间
     * @param endDate 结束时间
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
     * @param endDate 结束时间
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
     * @param startDate 开始时间
     * @param endDate 结束时间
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
     * @param startDate 开始时间
     * @param endDate 结束时间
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
     * @param endDate 结束时间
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
     * @param date1 日期
     * @param date2 日期
     * @return boolean 比较结果
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int compareTo(Date date1, Date date2) {
        LocalDateTime dateTime1 = new LocalDateTime(date1);
        LocalDateTime dateTime2 = new LocalDateTime(date2);
        return dateTime1.compareTo(dateTime2);
    }

    /**
     * 比较两个日期大小
     *
     * @param date1 日期
     * @param date2 日期
     * @param dateFormat 日期格式
     * @return boolean 比较结果
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int compareTo(String date1, String date2, String dateFormat) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        LocalDateTime dateTime1 = new LocalDateTime(dateTimeFormatter.parseDateTime(date1));
        LocalDateTime dateTime2 = new LocalDateTime(dateTimeFormatter.parseDateTime(date2));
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
     * @param startDate 开始时间
     * @param endDate 结束时间
     * @param date 比较的日期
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
     * @param startDate 开始时间
     * @param endDate 结束时间
     * @param date 比较的日期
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
     * @param endDate 结束时间
     * @param date 比较的日期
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
     * @param date 日期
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
     * @param date 日期
     * @param dateFormat 日期格式
     * @return boolean 比较结果
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static boolean isWorkDay(String date, String dateFormat) {
        Date date1 = ChinkDateFormatUtils.stringToDate(date, dateFormat).toDate();
        Calendar calendar = Calendar.getInstance();
        assert date1 != null;
        calendar.setTime(date1);
        int week = calendar.get(Calendar.DAY_OF_WEEK);
        return !(week == Calendar.SUNDAY || week == Calendar.SATURDAY);
    }

    /**
     * 判断日期是否为工作日(周六和周日为非工作日)
     *
     * @param date 日期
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
     * @param date 日期
     * @param count 天数
     * @return java.util.Date 减少后的天数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date subtractionDays(Date date, int count) {
        DateTime dateTime = new DateTime(date);
        return dateTime.minusDays(count).toDate();
    }

    /**
     * 在日期date上减少count天
     *
     * @param date 日期
     * @param dateFormat 日期格式
     * @param count 天数
     * @return java.util.Date 减少后的天数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date subtractionDays(String date, String dateFormat, int count) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        DateTime dateTime = new DateTime(dateTimeFormatter.parseDateTime(date));
        return dateTime.minusDays(count).toDate();
    }

    /**
     * 在日期date上减少count天
     *
     * @param date 日期
     * @param count 天数
     * @return java.util.Date 减少后的天数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date subtractionDays(String date, int count) {
        return subtractionDays(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS, count);
    }

    /**
     * 在日期date上减少count小时
     *
     * @param date 日期
     * @param count 小时
     * @return java.util.Date 减少后的小时
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date subtractionHours(Date date, int count) {
        DateTime dateTime = new DateTime(date);
        return dateTime.minusHours(count).toDate();
    }

    /**
     * 在日期date上减少count小时
     *
     * @param date 日期
     * @param dateFormat 日期格式
     * @param count 天数
     * @return java.util.Date 减少后的小时
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date subtractionHours(String date, String dateFormat, int count) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        DateTime dateTime = new DateTime(dateTimeFormatter.parseDateTime(date));
        return dateTime.minusHours(count).toDate();
    }

    /**
     * 在日期date上减少count小时
     *
     * @param date 日期
     * @param count 小时
     * @return java.util.Date 减少后的天数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date subtractionHours(String date, int count) {
        return subtractionHours(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS, count);
    }

    /**
     * 在日期date上减少count毫秒
     *
     * @param date 日期
     * @param count 毫秒
     * @return java.util.Date 减少后的毫秒
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date subtractionMilliseconds(Date date, int count) {
        DateTime dateTime = new DateTime(date);
        return dateTime.minusMillis(count).toDate();
    }

    /**
     * 在日期date上减少count毫秒
     *
     * @param date 日期
     * @param dateFormat 日期格式
     * @param count 毫秒
     * @return java.util.Date 减少后的毫秒
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date subtractionMilliseconds(String date, String dateFormat, int count) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        DateTime dateTime = new DateTime(dateTimeFormatter.parseDateTime(date));
        return dateTime.minusMillis(count).toDate();
    }

    /**
     * 在日期date上减少count毫秒
     *
     * @param date 日期
     * @param count 毫秒
     * @return java.util.Date 减少后的毫秒
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date subtractionMilliseconds(String date, int count) {
        return subtractionMilliseconds(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS, count);
    }

    /**
     * 在日期date上减少count分钟
     *
     * @param date 日期
     * @param count 分钟
     * @return java.util.Date 减少后的分钟
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date subtractionMinutes(Date date, int count) {
        DateTime dateTime = new DateTime(date);
        return dateTime.minusMinutes(count).toDate();
    }

    /**
     * 在日期date上减少count分钟
     *
     * @param date 日期
     * @param dateFormat 日期格式
     * @param count 分钟
     * @return java.util.Date 减少后的分钟数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date subtractionMinutes(String date, String dateFormat, int count) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        DateTime dateTime = new DateTime(dateTimeFormatter.parseDateTime(date));
        return dateTime.minusMinutes(count).toDate();
    }

    /**
     * 在日期date上减少count分钟
     *
     * @param date 日期
     * @param count 分钟
     * @return java.util.Date 减少后的分钟数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date subtractionMinutes(String date, int count) {
        return subtractionMinutes(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS, count);
    }

    /**
     * 在日期date上减少count月份
     *
     * @param date 日期
     * @param count 月份
     * @return java.util.Date 减少后的天数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date subtractionMonths(Date date, int count) {
        DateTime dateTime = new DateTime(date);
        return dateTime.minusMonths(count).toDate();
    }

    /**
     * 在日期date上减少count月份
     *
     * @param date 日期
     * @param dateFormat 日期格式
     * @param count 月份
     * @return java.util.Date 减少后的天数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date subtractionMonths(String date, String dateFormat, int count) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        DateTime dateTime = new DateTime(dateTimeFormatter.parseDateTime(date));
        return dateTime.minusMonths(count).toDate();
    }

    /**
     * 在日期date上减少count月份
     *
     * @param date 日期
     * @param count 月份
     * @return java.util.Date 减少后的天数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date subtractionMonths(String date, int count) {
        return subtractionMonths(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS, count);
    }

    /**
     * 在日期date上减少count秒数
     *
     * @param date 日期
     * @param count 秒数
     * @return java.util.Date 减少后的秒数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date subtractionSeconds(Date date, int count) {
        DateTime dateTime = new DateTime(date);
        return dateTime.minusSeconds(count).toDate();
    }

    /**
     * 在日期date上减少count秒数
     *
     * @param date 日期
     * @param dateFormat 日期格式
     * @param count 秒数
     * @return java.util.Date 减少后的秒数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date subtractionSeconds(String date, String dateFormat, int count) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        DateTime dateTime = new DateTime(dateTimeFormatter.parseDateTime(date));
        return dateTime.minusSeconds(count).toDate();
    }

    /**
     * 在日期date上减少count秒数
     *
     * @param date 日期
     * @param count 秒数
     * @return java.util.Date 减少后的秒数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date subtractionSeconds(String date, int count) {
        return subtractionSeconds(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS, count);
    }

    /**
     * 在日期date上减少count周
     *
     * @param date 日期
     * @param count 秒数
     * @return java.util.Date 减少后的秒数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date subtractionWeeks(Date date, int count) {
        DateTime dateTime = new DateTime(date);
        return dateTime.minusWeeks(count).toDate();
    }

    /**
     * 在日期date上减少count周
     *
     * @param date 日期
     * @param dateFormat 日期格式
     * @param count 周数
     * @return java.util.Date 减少后的秒数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date subtractionWeeks(String date, String dateFormat, int count) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        DateTime dateTime = new DateTime(dateTimeFormatter.parseDateTime(date));
        return dateTime.minusWeeks(count).toDate();
    }

    /**
     * 在日期date上减少count周
     *
     * @param date 日期
     * @param count 周数
     * @return java.util.Date 减少后的秒数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date subtractionWeeks(String date, int count) {
        return subtractionWeeks(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS, count);
    }

    /**
     * 在日期date上减少count年数
     *
     * @param date 日期
     * @param count 年数
     * @return java.util.Date 减少后的年数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date subtractionYears(Date date, int count) {
        DateTime dateTime = new DateTime(date);
        return dateTime.minusYears(count).toDate();
    }

    /**
     * 在日期date上减少count年数
     *
     * @param date 日期
     * @param dateFormat 日期格式
     * @param count 年数
     * @return java.util.Date 减少后的年数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date subtractionYears(String date, String dateFormat, int count) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        DateTime dateTime = new DateTime(dateTimeFormatter.parseDateTime(date));
        return dateTime.minusYears(count).toDate();
    }

    /**
     * 在日期date上减少count年数
     *
     * @param date 日期
     * @param count 年数
     * @return java.util.Date 减少后的年数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date subtractionYears(String date, int count) {
        return subtractionYears(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS, count);
    }
}
