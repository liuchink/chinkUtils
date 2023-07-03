package com.liuchink.chinkutils.date;

import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Objects;

import org.joda.time.DateTime;
import org.joda.time.LocalDateTime;
import org.joda.time.format.DateTimeFormat;
import org.joda.time.format.DateTimeFormatter;

import cn.hutool.core.convert.Convert;
import lombok.extern.slf4j.Slf4j;

/**
 * 日期时间工具类-获取日期时间值
 *
 * @author liugang
 * @since 2020/12/11 9:56
 */
@Slf4j
public class ChinkDateValueUtils {

    private ChinkDateValueUtils() {

    }

    /**
     * 获取给定日期的年份
     *
     * @param date 日期
     * @return int 年份
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getYear(Date date) {
        return new DateTime(date).getYear();
    }

    /**
     * 获取给定日期的年份
     *
     * @param date 日期
     * @param dateFormat 日期格式
     * @return int 年份
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getYear(String date, String dateFormat) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        return new DateTime(dateTimeFormatter.parseDateTime(date)).getYear();
    }

    /**
     * 获取给定日期的年份
     *
     * @param date 日期
     * @return int 年份
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getYear(String date) {
        return getYear(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /**
     * 获取给定日期的年份
     *
     * @return int 年份
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getYear() {
        return getYear(new Date());
    }

    /**
     * 获取给定日期的月份
     *
     * @param date 日期
     * @return int 月份
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getMonthOfYear(Date date) {
        return new DateTime(date).getMonthOfYear();
    }

    /**
     * 获取给定日期的月份
     *
     * @param date 日期
     * @param dateFormat 日期格式
     * @return int 月份
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getMonthOfYear(String date, String dateFormat) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        return new DateTime(dateTimeFormatter.parseDateTime(date)).getMonthOfYear();
    }

    /**
     * 获取给定日期的月份
     *
     * @param date 日期
     * @return int 月份
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getMonthOfYear(String date) {
        return getMonthOfYear(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /**
     * 获取给定日期的月份
     *
     * @return int 月份
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getMonthOfYear() {
        return getMonthOfYear(new Date());
    }

    /**
     * 获取给定日期是所在当年的第几周
     *
     * @param date 日期
     * @return int 周数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getWeekOfYear(Date date) {
        return new DateTime(date).getWeekOfWeekyear();
    }

    /**
     * 获取给定日期是所在当年的第几周
     *
     * @param date 日期
     * @param dateFormat 日期格式
     * @return int 周数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getWeekOfYear(String date, String dateFormat) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        return new DateTime(dateTimeFormatter.parseDateTime(date)).getWeekOfWeekyear();
    }

    /**
     * 获取给定日期是所在当年的第几周
     *
     * @param date 日期
     * @return int 周数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getWeekOfYear(String date) {
        return getWeekOfYear(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /**
     * 获取给定日期是所在当年的第几周
     *
     * @return int 周数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getWeekOfYear() {
        return getWeekOfYear(new Date());
    }

    /**
     * 获取给定日期是当年的第几天
     *
     * @param date 日期
     * @return int 天数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getDayOfYear(Date date) {
        return new DateTime(date).getDayOfYear();
    }

    /**
     * 获取给定日期是当年的第几天
     *
     * @param date 日期
     * @param dateFormat 日期格式
     * @return int 天数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getDayOfYear(String date, String dateFormat) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        return new DateTime(dateTimeFormatter.parseDateTime(date)).getDayOfYear();
    }

    /**
     * 获取给定日期是当年的第几天
     *
     * @param date 日期
     * @return int 天数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getDayOfYear(String date) {
        return getDayOfYear(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /**
     * 获取给定日期是当年的第几天
     *
     * @return int 天数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getDayOfYear() {
        return getDayOfYear(new Date());
    }

    /**
     * 获取给定日期在当月是第几周
     *
     * @param date 日期
     * @return int 周数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getWeekOfMonth(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        return calendar.get(Calendar.WEEK_OF_MONTH);

    }

    /**
     * 获取给定日期在当月是第几周
     *
     * @param date 日期
     * @param dateFormat 日期格式
     * @return int 周数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getWeekOfMonth(String date, String dateFormat) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(Objects.requireNonNull(ChinkDateFormatUtils.stringToDate(date, dateFormat)).toDate());
        return calendar.get(Calendar.WEEK_OF_MONTH);
    }

    /**
     * 获取给定日期在当月是第几周
     *
     * @param date 日期
     * @return int 周数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getWeekOfMonth(String date) {
        Calendar calendar = Calendar.getInstance();
        calendar
            .setTime(Objects
                .requireNonNull(
                    ChinkDateFormatUtils.stringToDate(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS))
                .toDate());
        return calendar.get(Calendar.WEEK_OF_MONTH);
    }

    /**
     * 获取给定日期在当月是第几周
     *
     * @return int 周数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getWeekOfMonth() {
        return getWeekOfMonth(new Date());
    }

    /**
     * 获取给定日期在当月是第几天
     *
     * @return int 天数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getDayOfMonth() {
        return getDayOfMonth(new Date());
    }

    /**
     * 获取给定日期在当月是第几天
     *
     * @param date 日期
     * @return int 天数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getDayOfMonth(Date date) {
        return new DateTime(date).getDayOfMonth();
    }

    /**
     * 获取给定日期在当月是第几天
     *
     * @param date 日期
     * @param dateFormat 日期格式
     * @return int 天数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getDayOfMonth(String date, String dateFormat) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        return new DateTime(dateTimeFormatter.parseDateTime(date)).getDayOfMonth();
    }

    /**
     * 获取给定日期在当月是第几天
     *
     * @param date 日期
     * @return int 天数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getDayOfMonth(String date) {
        return getDayOfMonth(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /**
     * 获取给定日期是星期几
     *
     * @return int 星期几
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getDayOfWeek() {
        return getDayOfWeek(new Date());
    }

    /**
     * 获取给定日期是星期几
     *
     * @param date 日期
     * @return int 星期几
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getDayOfWeek(Date date) {
        return new DateTime(date).getDayOfWeek();

    }

    /**
     * 获取给定日期是星期几
     *
     * @param date 日期
     * @param dateFormat 日期格式
     * @return int 星期几
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getDayOfWeek(String date, String dateFormat) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        return new DateTime(dateTimeFormatter.parseDateTime(date)).getDayOfWeek();

    }

    /**
     * 获取给定日期是星期几
     *
     * @param date 日期
     * @return int 星期几
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getDayOfWeek(String date) {
        return getDayOfWeek(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /**
     * 获取给定日期的小时
     *
     * @param date 日期
     * @return int 小时
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getHourOfDay(Date date) {
        return new DateTime(date).getHourOfDay();
    }

    /**
     * 获取给定日期的小时
     *
     * @param date 日期
     * @param dateFormat 日期格式
     * @return int 小时
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getHourOfDay(String date, String dateFormat) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        return new DateTime(dateTimeFormatter.parseDateTime(date)).getHourOfDay();
    }

    /**
     * 获取给定日期的小时
     *
     * @param date 日期
     * @return int 小时
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getHourOfDay(String date) {
        return getHourOfDay(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /**
     * 获取给定日期的小时
     *
     * @return int 小时
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getHourOfDay() {
        return getHourOfDay(new Date());
    }

    /**
     * 获取给定日期的分钟
     *
     * @param date 日期
     * @return int 分钟数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getMinuteOfDay(Date date) {
        return new DateTime(date).getMinuteOfHour();
    }

    /**
     * 获取给定日期的分钟
     *
     * @param date 日期
     * @param dateFormat 日期格式
     * @return int 分钟数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getMinuteOfDay(String date, String dateFormat) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        return new DateTime(dateTimeFormatter.parseDateTime(date)).getMinuteOfHour();

    }

    /**
     * 获取给定日期的分钟
     *
     * @param date 日期
     * @return int 分钟数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getMinuteOfDay(String date) {
        return getMinuteOfDay(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /**
     * 获取给定日期的分钟
     *
     * @return int 分钟数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getMinuteOfDay() {
        return getMinuteOfDay(new Date());
    }

    /**
     * 获取给定日期的秒数
     *
     * @param date 日期
     * @return int 秒数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getSecondOfDay(Date date) {
        return new DateTime(date).getSecondOfMinute();
    }

    /**
     * 获取给定日期的秒数
     *
     * @param date 日期
     * @param dateFormat 日期格式
     * @return int 秒数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getSecondOfDay(String date, String dateFormat) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        return new DateTime(dateTimeFormatter.parseDateTime(date)).getSecondOfMinute();

    }

    /**
     * 获取给定日期的秒数
     *
     * @param date 日期
     * @return int 秒数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getSecondOfDay(String date) {
        return getSecondOfDay(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /**
     * 获取给定日期的秒数
     *
     * @return int 秒数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getSecondOfDay() {
        return getSecondOfDay(new Date());
    }

    /**
     * 获取给定日期一年多有多少天
     *
     * @return int 天数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getDayOfYearMaxVaule() {
        return getDayOfYearMaxVaule(new Date());

    }

    /**
     * 获取给定日期一年多有多少天
     *
     * @param date 日期
     * @return int 天数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getDayOfYearMaxVaule(Date date) {
        return new DateTime(date).dayOfYear().getMaximumValue();

    }

    /**
     * 获取给定日期一年多有多少天
     *
     * @param date 日期
     * @param dateFormat 日期格式
     * @return int 天数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getDayOfYearMaxVaule(String date, String dateFormat) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        DateTime dateTime = new DateTime(dateTimeFormatter.parseDateTime(date));
        return dateTime.dayOfYear().getMaximumValue();
    }

    /**
     * 获取给定日期一年多有多少天
     *
     * @param date 日期
     * @return int 天数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getDayOfYearMaxVaule(String date) {
        return getDayOfYearMaxVaule(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /**
     * 获取给定日期一月多有多少天
     *
     * @return int 天数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getDayOfMonthMaxVaule() {
        return getDayOfMonthMaxVaule(new Date());
    }

    /**
     * 获取给定日期一月多有多少天
     *
     * @param date 日期
     * @return int 天数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getDayOfMonthMaxVaule(Date date) {
        return new DateTime(date).dayOfMonth().getMaximumValue();
    }

    /**
     * 获取给定日期一月多有多少天
     *
     * @param date 日期
     * @param dateFormat 日期格式
     * @return int 天数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getDayOfMonthMaxVaule(String date, String dateFormat) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        DateTime dateTime = new DateTime(dateTimeFormatter.parseDateTime(date));
        return dateTime.dayOfMonth().getMaximumValue();
    }

    /**
     * 获取给定日期一月多有多少天
     *
     * @param date 日期
     * @return int 天数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getDayOfMonthMaxVaule(String date) {
        return getDayOfMonthMaxVaule(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /**
     * 获取给定日期一周多有多少天
     *
     * @return int 天数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getDayOfWeekMaxVaule() {
        return getDayOfMonthMaxVaule(new Date());
    }

    /**
     * 获取给定日期一周多有多少天
     *
     * @param date 日期
     * @return int 天数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getDayOfWeekMaxVaule(Date date) {
        return new DateTime(date).dayOfWeek().getMaximumValue();
    }

    /**
     * 获取给定日期一周多有多少天
     *
     * @param date 日期
     * @param dateFormat 日期格式
     * @return int 天数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getDayOfWeekMaxVaule(String date, String dateFormat) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        DateTime dateTime = new DateTime(dateTimeFormatter.parseDateTime(date));
        return dateTime.dayOfWeek().getMaximumValue();

    }

    /**
     * 获取给定日期一周多有多少天
     *
     * @param date 日期
     * @return int 天数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getDayOfWeekMaxVaule(String date) {
        return getDayOfWeekMaxVaule(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /**
     * 获取当前日期时间
     *
     * @return int 日期时间
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static String getNowDateTime() {
        return getNowDateTime(ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /**
     * 返回指定格式的日期时间
     *
     * @param dateFormat 日期格式
     * @return int 日期时间
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static String getNowDateTime(String dateFormat) {
        return LocalDateTime.now().toString(dateFormat);

    }

    /**
     * 时间戳转日期时间类型
     *
     * @param timeStamp 时间戳
     * @return int 日期时间
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date getTimeStampToDate(long timeStamp) {
        if (Convert.toStr(timeStamp).length() == 10) {
            timeStamp = timeStamp * 1000L;
        }
        LocalDateTime localDateTime = new LocalDateTime(timeStamp);
        return localDateTime.toDate();
    }

    /**
     * 获取给定日期的时间戳-毫秒
     *
     * @return int 时间戳
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static long getTimeStampByMilliSecond() {
        return getTimeStampByMilliSecond(new Date());
    }

    /**
     * 获取给定日期的时间戳-毫秒
     *
     * @param date 日期
     * @return int 时间戳
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static long getTimeStampByMilliSecond(Date date) {
        return new DateTime(date).getMillis();
    }

    /**
     * 获取给定日期的时间戳-毫秒
     *
     * @param date 日期
     * @param dateFormat 日期格式
     * @return int 时间戳
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static long getTimeStampByMilliSecond(String date, String dateFormat) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        return new DateTime(dateTimeFormatter.parseDateTime(date)).getMillis();
    }

    /**
     * 获取给定日期的时间戳-毫秒
     *
     * @param date 日期
     * @return int 时间戳
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static long getTimeStampByMilliSecond(String date) {
        return getTimeStampByMilliSecond(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /**
     * 获取给定日期的时间戳
     *
     * @return int 时间戳
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static long getTimeStampBySecond() {
        return getTimeStampBySecond(new Date());
    }

    /**
     * 获取给定日期的时间戳
     *
     * @param date 日期
     * @return int 时间戳
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static long getTimeStampBySecond(Date date) {
        return new DateTime(date).getMillis() / 1000;
    }

    /**
     * 获取给定日期的时间戳
     *
     * @param date 日期
     * @param dateFormat 日期时间
     * @return long 时间戳
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static long getTimeStampBySecond(String date, String dateFormat) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        return new DateTime(dateTimeFormatter.parseDateTime(date)).getMillis() / 1000;
    }

    /**
     * 获取给定日期的时间戳
     *
     * @param date 日期
     * @return long 时间戳
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static long getTimeStampBySecond(String date) {
        return getTimeStampBySecond(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /**
     * 返回给定日期的年份第一天
     *
     * @param date 日期
     * @return java.util.Date 日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date getStartDayOfYear(Date date) {
        DateTime dateTime = new DateTime(date);
        return dateTime.dayOfYear().withMinimumValue().millisOfDay().withMinimumValue().toDate();

    }

    /**
     * 返回给定日期的年份第一天
     *
     * @param date 日期
     * @param dateFormat 日期格式
     * @return java.util.Date 日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date getStartDayOfYear(String date, String dateFormat) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        return new DateTime(dateTimeFormatter.parseDateTime(date)).dayOfYear().withMinimumValue().millisOfDay()
            .withMinimumValue().toDate();
    }

    /**
     * 返回给定日期的年份第一天
     *
     * @param date 日期
     * @return java.util.Date 日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date getStartDayOfYear(String date) {
        return getStartDayOfYear(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /**
     * 返回给定日期的年份第一天
     *
     * @return java.util.Date 日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date getStartDayOfYear() {
        return getStartDayOfYear(new Date());
    }

    /**
     * 返回给定日期的年份第一天
     *
     * @param date 日期
     * @return java.util.Date 日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date getStartDayOfMonth(Date date) {
        DateTime dateTime = new DateTime(date);
        return dateTime.dayOfMonth().withMinimumValue().millisOfDay().withMinimumValue().toDate();

    }

    /**
     * 返回给定日期的年份第一天
     *
     * @param date 日期
     * @param dateFormat 日期格式
     * @return java.util.Date 日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date getStartDayOfMonth(String date, String dateFormat) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        return new DateTime(dateTimeFormatter.parseDateTime(date)).dayOfMonth().withMinimumValue().millisOfDay()
            .withMinimumValue().toDate();
    }

    /**
     * 返回给定日期的月份份第一天
     *
     * @param date 日期
     * @return java.util.Date 日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date getStartDayOfMonth(String date) {
        return getStartDayOfMonth(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /**
     * 返回给定日期的月份份第一天
     *
     * @return java.util.Date 日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date getStartDayOfMonth() {
        return getStartDayOfMonth(new Date());
    }

    /**
     * 返回给定日期的星期第一天
     *
     * @param date 日期
     * @return java.util.Date 日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date getStartDayOfWeek(Date date) {
        DateTime dateTime = new DateTime(date);
        return dateTime.dayOfWeek().withMinimumValue().millisOfDay().withMinimumValue().toDate();
    }

    /**
     * 返回给定日期的星期第一天
     *
     * @param date 日期
     * @param dateFormat 日期格式
     * @return java.util.Date 日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date getStartDayOfWeek(String date, String dateFormat) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        return new DateTime(dateTimeFormatter.parseDateTime(date)).dayOfWeek().withMinimumValue().millisOfDay()
            .withMinimumValue().toDate();

    }

    /**
     * 返回给定日期的星期第一天
     *
     * @param date 日期
     * @return java.util.Date 日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date getStartDayOfWeek(String date) {
        return getStartDayOfWeek(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /**
     * 返回给定日期的星期第一天
     *
     * @return java.util.Date 日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date getStartDayOfWeek() {
        return getStartDayOfWeek(new Date());
    }

    /**
     * 返回给定日期的00:00:00时间
     *
     * @param date 日期
     * @return java.util.Date 日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date getStartTimeOfDay(Date date) {
        DateTime dateTime = new DateTime(date);
        return dateTime.withTimeAtStartOfDay().toDate();
    }

    /**
     * 返回给定日期的00:00:00时间
     *
     * @return java.util.Date 日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date getStartTimeOfDay() {
        return getStartTimeOfDay(new Date());
    }

    /**
     * 返回给定日期的00:00:00时间
     *
     * @param date 日期
     * @param dateFormat 日期格式
     * @return java.util.Date 日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date getStartTimeOfDay(String date, String dateFormat) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        return new DateTime(dateTimeFormatter.parseDateTime(date)).withTimeAtStartOfDay().toDate();

    }

    /**
     * 返回给定日期的00:00:00时间
     *
     * @param date 日期
     * @return java.util.Date 日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date getStartTimeOfDay(String date) {
        return getStartTimeOfDay(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /**
     * 返回给定日期的年份最后一天
     *
     * @param date 日期
     * @return java.util.Date 日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date getEndDayOfYear(Date date) {
        DateTime dateTime = new DateTime(date);
        return dateTime.dayOfYear().withMaximumValue().millisOfDay().withMaximumValue().toDate();
    }

    /**
     * 返回给定日期的年份最后一天
     *
     * @param date 日期
     * @param dateFormat 日期格式
     * @return java.util.Date 日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date getEndDayOfYear(String date, String dateFormat) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        return new DateTime(dateTimeFormatter.parseDateTime(date)).dayOfYear().withMaximumValue().millisOfDay()
            .withMaximumValue().toDate();
    }

    /**
     * 返回给定日期的年份最后一天
     *
     * @param date 日期
     * @return java.util.Date 日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date getEndDayOfYear(String date) {
        return getEndDayOfYear(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /**
     * 返回给定日期的年份最后一天
     *
     * @return java.util.Date 日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date getEndDayOfYear() {
        return getEndDayOfYear(new Date());
    }

    /**
     * 返回给定日期的年份最后一天
     *
     * @param date 日期
     * @return java.util.Date 日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date getEndDayOfMonth(Date date) {
        DateTime dateTime = new DateTime(date);
        return dateTime.dayOfMonth().withMaximumValue().millisOfDay().withMaximumValue().toDate();
    }

    /**
     * 返回给定日期的月份最后一天
     *
     * @param date 日期
     * @param dateFormat 日期格式
     * @return java.util.Date 日期时间
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date getEndDayOfMonth(String date, String dateFormat) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        return new DateTime(dateTimeFormatter.parseDateTime(date)).dayOfMonth().withMaximumValue().millisOfDay()
            .withMaximumValue().toDate();
    }

    /**
     * 返回给定日期的月份最后一天
     *
     * @param date 日期
     * @return java.util.Date 日期时间
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date getEndDayOfMonth(String date) {
        return getEndDayOfMonth(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /**
     * 返回给定日期的月份最后一天
     *
     * @return java.util.Date 日期时间
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date getEndDayOfMonth() {
        return getEndDayOfMonth(new Date());
    }

    /**
     * 返回给定日期的本周最后一天
     *
     * @param date 日期
     * @return java.util.Date 日期时间
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date getEndDayOfWeek(Date date) {
        DateTime dateTime = new DateTime(date);
        return dateTime.dayOfWeek().withMaximumValue().millisOfDay().withMaximumValue().toDate();
    }

    /**
     * 返回给定日期的本周最后一天
     *
     * @param date 日期
     * @param dateFormat 日期格式
     * @return java.util.Date 日期时间
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date getEndDayOfWeek(String date, String dateFormat) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        return new DateTime(dateTimeFormatter.parseDateTime(date)).dayOfWeek().withMaximumValue().millisOfDay()
            .withMaximumValue().toDate();

    }

    /**
     * 返回给定日期的本周最后一天
     *
     * @return java.util.Date 日期时间
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date getEndDayOfWeek() {
        return getEndDayOfWeek(new Date());
    }

    /**
     * 返回给定日期的当天最后一天
     *
     * @param date 日期
     * @return java.util.Date 日期时间
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date getEndTimeOfDay(Date date) {
        DateTime dateTime = new DateTime(date);
        return dateTime.millisOfDay().withMaximumValue().toDate();
    }

    /**
     * 返回给定日期的当天最后一天
     *
     * @param date 日期
     * @param dateFormat 日期格式
     * @return java.util.Date 日期时间
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date getEndTimeOfDay(String date, String dateFormat) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormat.forPattern(dateFormat);
        return new DateTime(dateTimeFormatter.parseDateTime(date)).millisOfDay().withMaximumValue().toDate();

    }

    /**
     * 返回给定日期的当天最后一天
     *
     * @param date 日期
     * @return java.util.Date 日期时间
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date getEndTimeOfDay(String date) {
        return getEndTimeOfDay(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /**
     * 返回给定日期的当天最后一天
     *
     * @return java.util.Date 日期时间
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static Date getEndTimeOfDay() {
        return getEndTimeOfDay(new Date());
    }

    /**
     * 是否闰年
     *
     * @param year 年份
     * @return java.util.Date 结果
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static boolean isLeapYear(int year) {
        return new GregorianCalendar().isLeapYear(year);
    }

}
