package com.liuchink.chinkutils.date;

import cn.hutool.core.convert.Convert;
import lombok.extern.slf4j.Slf4j;
import org.joda.time.DateTime;
import org.joda.time.LocalDateTime;
import org.joda.time.format.DateTimeFormat;

import java.time.ZoneId;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Objects;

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
     * @param date date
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
     * @param localDateTime localDateTime1
     * @return int 年份
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getYear(java.time.LocalDateTime localDateTime) {
        return new DateTime(localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()).getYear();
    }

    /**
     * 获取给定日期的年份
     *
     * @param date date
     * @param dateFormat 日期格式
     * @return int 年份
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getYear(String date, String dateFormat) {
        return new DateTime(DateTimeFormat.forPattern(dateFormat).parseDateTime(date)).getYear();
    }

    /**
     * 获取给定日期的年份
     *
     * @param date date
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
     * @param date date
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
     * @param localDateTime localDateTime1
     * @return int 月份
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getMonthOfYear(java.time.LocalDateTime localDateTime) {
        return new DateTime(localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()).getMonthOfYear();
    }

    /**
     * 获取给定日期的月份
     *
     * @param date date
     * @param dateFormat 日期格式
     * @return int 月份
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getMonthOfYear(String date, String dateFormat) {
        return new DateTime(DateTimeFormat.forPattern(dateFormat).parseDateTime(date)).getMonthOfYear();
    }

    /**
     * 获取给定日期的月份
     *
     * @param date date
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
     * @param date date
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
     * @param localDateTime localDateTime1
     * @return int 周数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getWeekOfYear(java.time.LocalDateTime localDateTime) {
        return new DateTime(localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli())
            .getWeekOfWeekyear();
    }

    /**
     * 获取给定日期是所在当年的第几周
     *
     * @param date date
     * @param dateFormat 日期格式
     * @return int 周数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getWeekOfYear(String date, String dateFormat) {
        return new DateTime(DateTimeFormat.forPattern(dateFormat).parseDateTime(date)).getWeekOfWeekyear();
    }

    /**
     * 获取给定日期是所在当年的第几周
     *
     * @param date date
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
     * @param date date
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
     * @param localDateTime localDateTime1
     * @return int 天数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getDayOfYear(java.time.LocalDateTime localDateTime) {
        return new DateTime(localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()).getDayOfYear();
    }

    /**
     * 获取给定日期是当年的第几天
     *
     * @param date date
     * @param dateFormat 日期格式
     * @return int 天数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getDayOfYear(String date, String dateFormat) {
        return new DateTime(DateTimeFormat.forPattern(dateFormat).parseDateTime(date)).getDayOfYear();
    }

    /**
     * 获取给定日期是当年的第几天
     *
     * @param date date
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
     * @param date date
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
     * @param localDateTime localDateTime1
     * @return int 周数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getWeekOfMonth(java.time.LocalDateTime localDateTime) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()));
        return calendar.get(Calendar.WEEK_OF_MONTH);
    }

    /**
     * 获取给定日期在当月是第几周
     *
     * @param date date
     * @param dateFormat 日期格式
     * @return int 周数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getWeekOfMonth(String date, String dateFormat) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(Objects.requireNonNull(
            ChinkDateFormatUtils.toDateTime(ChinkDateFormatUtils.toDateTime(date).toString(dateFormat)).toDate()));
        return calendar.get(Calendar.WEEK_OF_MONTH);
    }

    /**
     * 获取给定日期在当月是第几周
     *
     * @param date date
     * @return int 周数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getWeekOfMonth(String date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(Objects.requireNonNull(ChinkDateFormatUtils.toDateTime(date).toDate()));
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
     * @param date date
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
     * @param localDateTime localDateTime1
     * @return int 天数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getDayOfMonth(java.time.LocalDateTime localDateTime) {
        return new DateTime(localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()).getDayOfMonth();
    }

    /**
     * 获取给定日期在当月是第几天
     *
     * @param date date
     * @param dateFormat 日期格式
     * @return int 天数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getDayOfMonth(String date, String dateFormat) {
        return new DateTime(DateTimeFormat.forPattern(dateFormat).parseDateTime(date)).getDayOfMonth();
    }

    /**
     * 获取给定日期在当月是第几天
     *
     * @param date date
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
     * @param date date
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
     * @param localDateTime localDateTime1
     * @return int 星期几
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getDayOfWeek(java.time.LocalDateTime localDateTime) {
        return new DateTime(localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()).getDayOfWeek();
    }

    /**
     * 获取给定日期是星期几
     *
     * @param date date
     * @param dateFormat 日期格式
     * @return int 星期几
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getDayOfWeek(String date, String dateFormat) {
        return new DateTime(DateTimeFormat.forPattern(dateFormat).parseDateTime(date)).getDayOfWeek();

    }

    /**
     * 获取给定日期是星期几
     *
     * @param date date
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
     * @param date date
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
     * @param localDateTime localDateTime1
     * @return int 小时
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getHourOfDay(java.time.LocalDateTime localDateTime) {
        return new DateTime(localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()).getHourOfDay();
    }

    /**
     * 获取给定日期的小时
     *
     * @param date date
     * @param dateFormat 日期格式
     * @return int 小时
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getHourOfDay(String date, String dateFormat) {
        return new DateTime(DateTimeFormat.forPattern(dateFormat).parseDateTime(date)).getHourOfDay();
    }

    /**
     * 获取给定日期的小时
     *
     * @param date date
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
     * @param date date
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
     * @param localDateTime localDateTime1
     * @return int 分钟数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getMinuteOfDay(java.time.LocalDateTime localDateTime) {
        return new DateTime(localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()).getMinuteOfHour();
    }

    /**
     * 获取给定日期的分钟
     *
     * @param date date
     * @param dateFormat 日期格式
     * @return int 分钟数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getMinuteOfDay(String date, String dateFormat) {
        return new DateTime(DateTimeFormat.forPattern(dateFormat).parseDateTime(date)).getMinuteOfHour();

    }

    /**
     * 获取给定日期的分钟
     *
     * @param date date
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
     * @param date date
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
     * @param localDateTime localDateTime1
     * @return int 秒数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getSecondOfDay(java.time.LocalDateTime localDateTime) {
        return new DateTime(localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli())
            .getSecondOfMinute();
    }

    /**
     * 获取给定日期的秒数
     *
     * @param date date
     * @param dateFormat 日期格式
     * @return int 秒数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getSecondOfDay(String date, String dateFormat) {
        return new DateTime(DateTimeFormat.forPattern(dateFormat).parseDateTime(date)).getSecondOfMinute();

    }

    /**
     * 获取给定日期的秒数
     *
     * @param date date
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
     * @param date date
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
     * @param localDateTime localDateTime1
     * @return int 天数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getDayOfYearMaxVaule(java.time.LocalDateTime localDateTime) {
        return new DateTime(localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()).dayOfYear()
            .getMaximumValue();
    }

    /**
     * 获取给定日期一年多有多少天
     *
     * @param date date
     * @param dateFormat 日期格式
     * @return int 天数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getDayOfYearMaxVaule(String date, String dateFormat) {
        return new DateTime(DateTimeFormat.forPattern(dateFormat).parseDateTime(date)).dayOfYear().getMaximumValue();
    }

    /**
     * 获取给定日期一年多有多少天
     *
     * @param date date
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
     * @param date date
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
     * @param localDateTime localDateTime1
     * @return int 天数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getDayOfMonthMaxVaule(java.time.LocalDateTime localDateTime) {
        return new DateTime(localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()).dayOfMonth()
            .getMaximumValue();
    }

    /**
     * 获取给定日期一月多有多少天
     *
     * @param date date
     * @param dateFormat 日期格式
     * @return int 天数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getDayOfMonthMaxVaule(String date, String dateFormat) {
        return new DateTime(DateTimeFormat.forPattern(dateFormat).parseDateTime(date)).dayOfMonth().getMaximumValue();
    }

    /**
     * 获取给定日期一月多有多少天
     *
     * @param date date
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
     * @param date date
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
     * @param localDateTime localDateTime1
     * @return int 天数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getDayOfWeekMaxVaule(java.time.LocalDateTime localDateTime) {
        return new DateTime(localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()).dayOfWeek()
            .getMaximumValue();
    }

    /**
     * 获取给定日期一周多有多少天
     *
     * @param date date
     * @param dateFormat 日期格式
     * @return int 天数
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static int getDayOfWeekMaxVaule(String date, String dateFormat) {
        return new DateTime(DateTimeFormat.forPattern(dateFormat).parseDateTime(date)).dayOfWeek().getMaximumValue();

    }

    /**
     * 获取给定日期一周多有多少天
     *
     * @param date date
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

    /**
     * 获取当前日期时间
     *
     * @return DateTime 当前日期时间
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime getNowDateTime() {
        return new DateTime();
    }

    /**
     * 时间戳转日期时间类型
     *
     * @param timeStamp 时间戳
     * @return int 日期时间
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime getTimeStampToDate(long timeStamp) {
        if (Convert.toStr(timeStamp).length() == 10) {
            timeStamp = timeStamp * 1000L;
        }
        LocalDateTime localDateTime = new LocalDateTime(timeStamp);
        return localDateTime.toDateTime();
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
     * @param date date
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
     * @param localDateTime localDateTime1
     * @return int 时间戳
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static long getTimeStampByMilliSecond(java.time.LocalDateTime localDateTime) {
        return new DateTime(localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()).getMillis();
    }

    /**
     * 获取给定日期的时间戳-毫秒
     *
     * @param date date
     * @param dateFormat 日期格式
     * @return int 时间戳
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static long getTimeStampByMilliSecond(String date, String dateFormat) {
        return new DateTime(DateTimeFormat.forPattern(dateFormat).parseDateTime(date)).getMillis();
    }

    /**
     * 获取给定日期的时间戳-毫秒
     *
     * @param date date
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
     * @param date date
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
     * @param localDateTime localDateTime1
     * @return long 时间戳
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static long getTimeStampBySecond(java.time.LocalDateTime localDateTime) {
        return new DateTime(localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()).getMillis() / 1000;
    }

    /**
     * 获取给定日期的时间戳
     *
     * @param date date
     * @param dateFormat 日期时间
     * @return long 时间戳
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static long getTimeStampBySecond(String date, String dateFormat) {
        return new DateTime(DateTimeFormat.forPattern(dateFormat).parseDateTime(date)).getMillis() / 1000;
    }

    /**
     * 获取给定日期的时间戳
     *
     * @param date date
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
     * @param date date
     * @return java.util.Date 日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime getStartDayOfYear(Date date) {
        return new DateTime(date).dayOfYear().withMinimumValue().millisOfDay().withMinimumValue();

    }

    /**
     * 返回给定日期的年份第一天
     *
     * @param localDateTime localDateTime1
     * @return java.util.Date 日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime getStartDayOfYear(java.time.LocalDateTime localDateTime) {
        return new DateTime(localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()).dayOfYear()
            .withMinimumValue().millisOfDay().withMinimumValue();
    }

    /**
     * 返回给定日期的年份第一天
     *
     * @param date date
     * @param dateFormat 日期格式
     * @return java.util.Date 日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime getStartDayOfYear(String date, String dateFormat) {
        return new DateTime(DateTimeFormat.forPattern(dateFormat).parseDateTime(date)).dayOfYear().withMinimumValue()
            .millisOfDay().withMinimumValue();
    }

    /**
     * 返回给定日期的年份第一天
     *
     * @param date date
     * @return java.util.Date 日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime getStartDayOfYear(String date) {
        return getStartDayOfYear(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /**
     * 返回给定日期的年份第一天
     *
     * @return java.util.Date 日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime getStartDayOfYear() {
        return getStartDayOfYear(new Date());
    }

    /**
     * 返回给定日期的年份第一天
     *
     * @param date date
     * @return java.util.Date 日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime getStartDayOfMonth(Date date) {
        return new DateTime(date).dayOfMonth().withMinimumValue().millisOfDay().withMinimumValue();

    }

    /**
     * 返回给定日期的年份第一天
     *
     * @param localDateTime localDateTime1
     * @return java.util.Date 日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime getStartDayOfMonth(java.time.LocalDateTime localDateTime) {
        return new DateTime(localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()).dayOfMonth()
            .withMinimumValue().millisOfDay().withMinimumValue();
    }

    /**
     * 返回给定日期的年份第一天
     *
     * @param date date
     * @param dateFormat 日期格式
     * @return java.util.Date 日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime getStartDayOfMonth(String date, String dateFormat) {
        return new DateTime(DateTimeFormat.forPattern(dateFormat).parseDateTime(date)).dayOfMonth().withMinimumValue()
            .millisOfDay().withMinimumValue();
    }

    /**
     * 返回给定日期的月份份第一天
     *
     * @param date date
     * @return java.util.Date 日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime getStartDayOfMonth(String date) {
        return getStartDayOfMonth(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /**
     * 返回给定日期的月份份第一天
     *
     * @return java.util.Date 日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime getStartDayOfMonth() {
        return getStartDayOfMonth(new Date());
    }

    /**
     * 返回给定日期的季度第一天
     *
     * @return DateTime 日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime getStartDayOfQuarter() {
        return getStartDayOfQuarter(new Date());
    }

    /**
     * 返回给定日期的季度第一天
     *
     * @param date date
     * @return DateTime 日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime getStartDayOfQuarter(Date date) {
        int month = new DateTime(date).getMonthOfYear();
        if (month >= 1 && month <= 3) {
            return getStartDayOfYear();
        } else if (month >= 4 && month <= 6) {
            return getStartDayOfYear().plusMonths(3);
        } else if (month >= 7 && month <= 9) {
            return getStartDayOfYear().plusMonths(6);
        } else if (month >= 10 && month <= 12) {
            return getStartDayOfYear().plusMonths(9);
        }
        return getNowDateTime().toDateTime();
    }

    /**
     * 返回给定日期的季度第一天
     *
     * @param localDateTime localDateTime
     * @return DateTime 日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime getStartDayOfQuarter(java.time.LocalDateTime localDateTime) {
        int month =
            new DateTime(localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()).getMonthOfYear();
        if (month >= 1 && month <= 3) {
            return getStartDayOfYear();
        } else if (month >= 4 && month <= 6) {
            return getStartDayOfYear().plusMonths(3);
        } else if (month >= 7 && month <= 9) {
            return getStartDayOfYear().plusMonths(6);
        } else if (month >= 10 && month <= 12) {
            return getStartDayOfYear().plusMonths(9);
        }
        return getNowDateTime().toDateTime();
    }

    /**
     * 返回给定日期的季度第一天
     *
     * @param date date
     * @param dateFormat 日期格式
     * @return DateTime 日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime getStartDayOfQuarter(String date, String dateFormat) {
        final int month = new DateTime(DateTimeFormat.forPattern(dateFormat).parseDateTime(date)).getMonthOfYear();
        if (month >= 1 && month <= 3) {
            return getStartDayOfYear();
        } else if (month >= 4 && month <= 6) {
            return getStartDayOfYear().plusMonths(3);
        } else if (month >= 7 && month <= 9) {
            return getStartDayOfYear().plusMonths(6);
        } else if (month >= 10 && month <= 12) {
            return getStartDayOfYear().plusMonths(9);
        }
        return getNowDateTime().toDateTime();
    }

    /**
     * 返回给定日期的季度第一天
     *
     * @param date date
     * @return DateTime 日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime getStartDayOfQuarter(String date) {
        return getStartDayOfQuarter(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /**
     * 返回给定日期的星期第一天
     *
     * @param date date
     * @return java.util.Date 日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime getStartDayOfWeek(Date date) {
        return new DateTime(date).dayOfWeek().withMinimumValue().millisOfDay().withMinimumValue();
    }

    /**
     * 返回给定日期的星期第一天
     *
     * @param localDateTime localDateTime1
     * @return java.util.Date 日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime getStartDayOfWeek(java.time.LocalDateTime localDateTime) {
        return new DateTime(localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()).dayOfWeek()
            .withMinimumValue().millisOfDay().withMinimumValue();
    }

    /**
     * 返回给定日期的星期第一天
     *
     * @param date date
     * @param dateFormat 日期格式
     * @return java.util.Date 日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime getStartDayOfWeek(String date, String dateFormat) {
        return new DateTime(DateTimeFormat.forPattern(dateFormat).parseDateTime(date)).dayOfWeek().withMinimumValue()
            .millisOfDay().withMinimumValue();

    }

    /**
     * 返回给定日期的星期第一天
     *
     * @param date date
     * @return java.util.Date 日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime getStartDayOfWeek(String date) {
        return getStartDayOfWeek(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /**
     * 返回给定日期的星期第一天
     *
     * @return java.util.Date 日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime getStartDayOfWeek() {
        return getStartDayOfWeek(new Date());
    }

    /**
     * 返回给定日期的00:00:00时间
     *
     * @param date date
     * @return java.util.Date 日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime getStartTimeOfDay(Date date) {
        return new DateTime(date).withTimeAtStartOfDay();
    }

    /**
     * 返回给定日期的00:00:00时间
     *
     * @param localDateTime localDateTime1
     * @return java.util.Date 日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime getStartTimeOfDay(java.time.LocalDateTime localDateTime) {
        return new DateTime(localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli())
            .withTimeAtStartOfDay();
    }

    /**
     * 返回给定日期的00:00:00时间
     *
     * @return java.util.Date 日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime getStartTimeOfDay() {
        return getStartTimeOfDay(new Date());
    }

    /**
     * 返回给定日期的00:00:00时间
     *
     * @param date date
     * @param dateFormat 日期格式
     * @return java.util.Date 日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime getStartTimeOfDay(String date, String dateFormat) {
        return new DateTime(DateTimeFormat.forPattern(dateFormat).parseDateTime(date)).withTimeAtStartOfDay();

    }

    /**
     * 返回给定日期的00:00:00时间
     *
     * @param date date
     * @return java.util.Date 日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime getStartTimeOfDay(String date) {
        return getStartTimeOfDay(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /**
     * 返回给定日期的年份最后一天
     *
     * @param date date
     * @return java.util.Date 日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime getEndDayOfYear(Date date) {
        return new DateTime(date).dayOfYear().withMaximumValue().millisOfDay().withMaximumValue();
    }

    /**
     * 返回给定日期的年份最后一天
     *
     * @param localDateTime localDateTime1
     * @return java.util.Date 日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime getEndDayOfYear(java.time.LocalDateTime localDateTime) {
        return new DateTime(localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()).dayOfYear()
            .withMaximumValue().millisOfDay().withMaximumValue();
    }

    /**
     * 返回给定日期的年份最后一天
     *
     * @param date date
     * @param dateFormat 日期格式
     * @return java.util.Date 日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime getEndDayOfYear(String date, String dateFormat) {
        return new DateTime(DateTimeFormat.forPattern(dateFormat).parseDateTime(date)).dayOfYear().withMaximumValue()
            .millisOfDay().withMaximumValue();
    }

    /**
     * 返回给定日期的年份最后一天
     *
     * @param date date
     * @return java.util.Date 日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime getEndDayOfYear(String date) {
        return getEndDayOfYear(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /**
     * 返回给定日期的年份最后一天
     *
     * @return java.util.Date 日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime getEndDayOfYear() {
        return getEndDayOfYear(new Date());
    }

    /**
     * 返回给定日期的年份最后一天
     *
     * @param date date
     * @return java.util.Date 日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime getEndDayOfMonth(Date date) {
        return new DateTime(date).dayOfMonth().withMaximumValue().millisOfDay().withMaximumValue();
    }

    /**
     * 返回给定日期的年份最后一天
     *
     * @param localDateTime localDateTime1
     * @return java.util.Date 日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime getEndDayOfMonth(java.time.LocalDateTime localDateTime) {
        return new DateTime(localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()).dayOfMonth()
            .withMaximumValue().millisOfDay().withMaximumValue();
    }

    /**
     * 返回给定日期的月份最后一天
     *
     * @param date date
     * @param dateFormat 日期格式
     * @return java.util.Date 日期时间
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime getEndDayOfMonth(String date, String dateFormat) {
        return new DateTime(DateTimeFormat.forPattern(dateFormat).parseDateTime(date)).dayOfMonth().withMaximumValue()
            .millisOfDay().withMaximumValue();
    }

    /**
     * 返回给定日期的月份最后一天
     *
     * @param date date
     * @return java.util.Date 日期时间
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime getEndDayOfMonth(String date) {
        return getEndDayOfMonth(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /**
     * 返回给定日期的月份最后一天
     *
     * @return java.util.Date 日期时间
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime getEndDayOfMonth() {
        return getEndDayOfMonth(new Date());
    }

    /**
     * 返回给定日期的本周最后一天
     *
     * @param date date
     * @return java.util.Date 日期时间
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime getEndDayOfWeek(Date date) {
        return new DateTime(date).dayOfWeek().withMaximumValue().millisOfDay().withMaximumValue();
    }

    /**
     * 返回给定日期的本周最后一天
     *
     * @param localDateTime localDateTime1
     * @return java.util.Date 日期时间
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime getEndDayOfWeek(java.time.LocalDateTime localDateTime) {
        return new DateTime(localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()).dayOfWeek()
            .withMaximumValue().millisOfDay().withMaximumValue();
    }

    /**
     * 返回给定日期的本周最后一天
     *
     * @param date date
     * @param dateFormat 日期格式
     * @return java.util.Date 日期时间
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime getEndDayOfWeek(String date, String dateFormat) {
        return new DateTime(DateTimeFormat.forPattern(dateFormat).parseDateTime(date)).dayOfWeek().withMaximumValue()
            .millisOfDay().withMaximumValue();

    }

    /**
     * 返回给定日期的本周最后一天
     *
     * @return java.util.Date 日期时间
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime getEndDayOfWeek() {
        return getEndDayOfWeek(new Date());
    }

    /**
     * 返回给定日期的当天最后一天
     *
     * @param date date
     * @return java.util.Date 日期时间
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime getEndTimeOfDay(Date date) {
        return new DateTime(date).millisOfDay().withMaximumValue();
    }

    /**
     * 返回给定日期的当天最后一天
     *
     * @param localDateTime localDateTime1
     * @return java.util.Date 日期时间
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime getEndTimeOfDay(java.time.LocalDateTime localDateTime) {
        return new DateTime(localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()).millisOfDay()
            .withMaximumValue();
    }

    /**
     * 返回给定日期的当天最后一天
     *
     * @param date date
     * @param dateFormat 日期格式
     * @return java.util.Date 日期时间
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime getEndTimeOfDay(String date, String dateFormat) {
        return new DateTime(DateTimeFormat.forPattern(dateFormat).parseDateTime(date)).millisOfDay().withMaximumValue();

    }

    /**
     * 返回给定日期的当天最后一天
     *
     * @param date date
     * @return java.util.Date 日期时间
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime getEndTimeOfDay(String date) {
        return getEndTimeOfDay(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /**
     * 返回给定日期的当天最后一天
     *
     * @return java.util.Date 日期时间
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime getEndTimeOfDay() {
        return getEndTimeOfDay(new Date());
    }

    /**
     * 返回给定日期的季度最后一天
     *
     * @return DateTime 日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime getEndDayOfQuarter() {
        return getEndDayOfQuarter(new Date());
    }

    /**
     *
     * 返回给定日期的季度最后一天
     *
     * @param date date
     *
     * @return org.joda.time.DateTime
     * @author liugang
     * @since 2026/1/16 16:32
     */
    public static DateTime getEndDayOfQuarter(Date date) {
        int month = new DateTime(date).getMonthOfYear();
        if (month >= 1 && month <= 3) {
            return getEndDayOfYear().plusMonths(-9);
        } else if (month >= 4 && month <= 6) {
            return getEndDayOfYear().plusMonths(-6);
        } else if (month >= 7 && month <= 9) {
            return getEndDayOfYear().plusMonths(-7);
        } else if (month >= 10 && month <= 12) {
            return getEndDayOfYear();
        }
        return getNowDateTime().toDateTime();
    }

    /**
     * 返回给定日期的季度最后一天
     *
     * @param localDateTime localDateTime
     * @return DateTime 日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime getEndDayOfQuarter(java.time.LocalDateTime localDateTime) {
        int month =
            new DateTime(localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()).getMonthOfYear();
        if (month >= 1 && month <= 3) {
            return getEndDayOfYear().plusMonths(-9);
        } else if (month >= 4 && month <= 6) {
            return getEndDayOfYear().plusMonths(-6);
        } else if (month >= 7 && month <= 9) {
            return getEndDayOfYear().plusMonths(-7);
        } else if (month >= 10 && month <= 12) {
            return getEndDayOfYear();
        }
        return getNowDateTime().toDateTime();
    }

    /**
     * 返回给定日期的季度最后一天
     *
     * @param date date
     * @param dateFormat 日期格式
     * @return DateTime 日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime getEndDayOfQuarter(String date, String dateFormat) {
        final DateTime dateTime = new DateTime(DateTimeFormat.forPattern(dateFormat).parseDateTime(date));
        final int month = dateTime.getMonthOfYear();
        if (month >= 1 && month <= 3) {
            return getEndDayOfYear().plusMonths(-9);
        } else if (month >= 4 && month <= 6) {
            return getEndDayOfYear().plusMonths(-6);
        } else if (month >= 7 && month <= 9) {
            return getEndDayOfYear().plusMonths(-7);
        } else if (month >= 10 && month <= 12) {
            return getEndDayOfYear();
        }
        return getNowDateTime().toDateTime();
    }

    /**
     * 返回给定日期的季度最后一天
     *
     * @param date date
     * @return DateTime 日期
     * @author liugang
     * @since 2020/12/11 9:56
     */
    public static DateTime getEndDayOfQuarter(String date) {
        return getEndDayOfQuarter(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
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