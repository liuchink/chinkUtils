package com.liuchink.chinkutils.date;

import org.joda.time.DateTime;
import org.joda.time.Weeks;
import org.joda.time.format.DateTimeFormat;

import java.time.LocalDateTime;
import java.time.Year;
import java.time.ZoneId;
import java.util.Date;

/**
 * 日期时间工具类-获取日期时间值
 *
 * @author liuchink
 * @since 2020/12/11 9:56
 */
public class ChinkDateValueUtils {

    private static final ZoneId ZONE = ZoneId.systemDefault();

    private ChinkDateValueUtils() {}

    private static DateTime toJoda(LocalDateTime ldt) {
        return new DateTime(ldt.atZone(ZONE).toInstant().toEpochMilli());
    }

    private static DateTime parse(String date, String dateFormat) {
        return DateTimeFormat.forPattern(dateFormat).parseDateTime(date);
    }

    private static int weekOfMonth(DateTime dt) {
        DateTime firstDay = dt.withDayOfMonth(1).withTimeAtStartOfDay();
        DateTime target = dt.withTimeAtStartOfDay();
        return Weeks.weeksBetween(firstDay, target).getWeeks() + 1;
    }

    private static DateTime startOfQuarter(DateTime dt) {
        int month = dt.getMonthOfYear();
        int startMonth = ((month - 1) / 3) * 3 + 1;
        return dt.withDayOfMonth(1).withMonthOfYear(startMonth).withTimeAtStartOfDay();
    }

    private static DateTime endOfQuarter(DateTime dt) {
        int month = dt.getMonthOfYear();
        int endMonth = ((month - 1) / 3 + 1) * 3;
        return dt.withDayOfMonth(1).withMonthOfYear(endMonth).dayOfMonth().withMaximumValue().millisOfDay()
            .withMaximumValue();
    }

    // ==================== getYear ====================

    /** 获取给定日期的年份 */
    public static int getYear(Date date) {
        return new DateTime(date).getYear();
    }

    /** 获取给定日期的年份 */
    public static int getYear(LocalDateTime localDateTime) {
        return toJoda(localDateTime).getYear();
    }

    /** 获取给定日期的年份（自定义格式） */
    public static int getYear(String date, String dateFormat) {
        return parse(date, dateFormat).getYear();
    }

    /** 获取给定日期的年份（默认格式 yyyy-MM-dd HH:mm:ss） */
    public static int getYear(String date) {
        return getYear(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /** 获取当前年份 */
    public static int getYear() {
        return getYear(new Date());
    }

    // ==================== getMonthOfYear ====================

    /** 获取给定日期的月份（1-12） */
    public static int getMonthOfYear(Date date) {
        return new DateTime(date).getMonthOfYear();
    }

    /** 获取给定日期的月份（1-12） */
    public static int getMonthOfYear(LocalDateTime localDateTime) {
        return toJoda(localDateTime).getMonthOfYear();
    }

    /** 获取给定日期的月份（1-12，自定义格式） */
    public static int getMonthOfYear(String date, String dateFormat) {
        return parse(date, dateFormat).getMonthOfYear();
    }

    /** 获取给定日期的月份（1-12，默认格式 yyyy-MM-dd HH:mm:ss） */
    public static int getMonthOfYear(String date) {
        return getMonthOfYear(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /** 获取当前月份 */
    public static int getMonthOfYear() {
        return getMonthOfYear(new Date());
    }

    // ==================== getWeekOfYear ====================

    /** 获取给定日期是所在年的第几周（ISO-8601） */
    public static int getWeekOfYear(Date date) {
        return new DateTime(date).getWeekOfWeekyear();
    }

    /** 获取给定日期是所在年的第几周（ISO-8601） */
    public static int getWeekOfYear(LocalDateTime localDateTime) {
        return toJoda(localDateTime).getWeekOfWeekyear();
    }

    /** 获取给定日期是所在年的第几周（ISO-8601，自定义格式） */
    public static int getWeekOfYear(String date, String dateFormat) {
        return parse(date, dateFormat).getWeekOfWeekyear();
    }

    /** 获取给定日期是所在年的第几周（ISO-8601，默认格式 yyyy-MM-dd HH:mm:ss） */
    public static int getWeekOfYear(String date) {
        return getWeekOfYear(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /** 获取当前日期是所在年的第几周 */
    public static int getWeekOfYear() {
        return getWeekOfYear(new Date());
    }

    // ==================== getDayOfYear ====================

    /** 获取给定日期是当年的第几天 */
    public static int getDayOfYear(Date date) {
        return new DateTime(date).getDayOfYear();
    }

    /** 获取给定日期是当年的第几天 */
    public static int getDayOfYear(LocalDateTime localDateTime) {
        return toJoda(localDateTime).getDayOfYear();
    }

    /** 获取给定日期是当年的第几天（自定义格式） */
    public static int getDayOfYear(String date, String dateFormat) {
        return parse(date, dateFormat).getDayOfYear();
    }

    /** 获取给定日期是当年的第几天（默认格式 yyyy-MM-dd HH:mm:ss） */
    public static int getDayOfYear(String date) {
        return getDayOfYear(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /** 获取当前日期是当年的第几天 */
    public static int getDayOfYear() {
        return getDayOfYear(new Date());
    }

    // ==================== getWeekOfMonth ====================

    /** 获取给定日期在当月是第几周（自然周，从每月 1 日所在周算第 1 周） */
    public static int getWeekOfMonth(Date date) {
        return weekOfMonth(new DateTime(date));
    }

    /** 获取给定日期在当月是第几周（自然周，从每月 1 日所在周算第 1 周） */
    public static int getWeekOfMonth(LocalDateTime localDateTime) {
        return weekOfMonth(toJoda(localDateTime));
    }

    /** 获取给定日期在当月是第几周（自定义格式） */
    public static int getWeekOfMonth(String date, String dateFormat) {
        return weekOfMonth(parse(date, dateFormat));
    }

    /** 获取给定日期在当月是第几周（默认格式 yyyy-MM-dd HH:mm:ss） */
    public static int getWeekOfMonth(String date) {
        return getWeekOfMonth(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /** 获取当前日期在当月是第几周 */
    public static int getWeekOfMonth() {
        return getWeekOfMonth(new Date());
    }

    // ==================== getDayOfMonth ====================

    /** 获取给定日期在当月是第几天 */
    public static int getDayOfMonth(Date date) {
        return new DateTime(date).getDayOfMonth();
    }

    /** 获取给定日期在当月是第几天 */
    public static int getDayOfMonth(LocalDateTime localDateTime) {
        return toJoda(localDateTime).getDayOfMonth();
    }

    /** 获取给定日期在当月是第几天（自定义格式） */
    public static int getDayOfMonth(String date, String dateFormat) {
        return parse(date, dateFormat).getDayOfMonth();
    }

    /** 获取给定日期在当月是第几天（默认格式 yyyy-MM-dd HH:mm:ss） */
    public static int getDayOfMonth(String date) {
        return getDayOfMonth(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /** 获取当前日期在当月是第几天 */
    public static int getDayOfMonth() {
        return getDayOfMonth(new Date());
    }

    // ==================== getDayOfWeek ====================

    /** 获取给定日期是星期几（ISO-8601：周一=1 ... 周日=7） */
    public static int getDayOfWeek(Date date) {
        return new DateTime(date).getDayOfWeek();
    }

    /** 获取给定日期是星期几（ISO-8601：周一=1 ... 周日=7） */
    public static int getDayOfWeek(LocalDateTime localDateTime) {
        return toJoda(localDateTime).getDayOfWeek();
    }

    /** 获取给定日期是星期几（自定义格式） */
    public static int getDayOfWeek(String date, String dateFormat) {
        return parse(date, dateFormat).getDayOfWeek();
    }

    /** 获取给定日期是星期几（默认格式 yyyy-MM-dd HH:mm:ss） */
    public static int getDayOfWeek(String date) {
        return getDayOfWeek(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /** 获取当前日期是星期几 */
    public static int getDayOfWeek() {
        return getDayOfWeek(new Date());
    }

    // ==================== getHourOfDay ====================

    /** 获取给定日期的小时（0-23） */
    public static int getHourOfDay(Date date) {
        return new DateTime(date).getHourOfDay();
    }

    /** 获取给定日期的小时（0-23） */
    public static int getHourOfDay(LocalDateTime localDateTime) {
        return toJoda(localDateTime).getHourOfDay();
    }

    /** 获取给定日期的小时（自定义格式） */
    public static int getHourOfDay(String date, String dateFormat) {
        return parse(date, dateFormat).getHourOfDay();
    }

    /** 获取给定日期的小时（默认格式 yyyy-MM-dd HH:mm:ss） */
    public static int getHourOfDay(String date) {
        return getHourOfDay(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /** 获取当前小时 */
    public static int getHourOfDay() {
        return getHourOfDay(new Date());
    }

    // ==================== getMinuteOfDay ====================

    /** 获取给定日期的分钟（0-59） */
    public static int getMinuteOfDay(Date date) {
        return new DateTime(date).getMinuteOfHour();
    }

    /** 获取给定日期的分钟（0-59） */
    public static int getMinuteOfDay(LocalDateTime localDateTime) {
        return toJoda(localDateTime).getMinuteOfHour();
    }

    /** 获取给定日期的分钟（自定义格式） */
    public static int getMinuteOfDay(String date, String dateFormat) {
        return parse(date, dateFormat).getMinuteOfHour();
    }

    /** 获取给定日期的分钟（默认格式 yyyy-MM-dd HH:mm:ss） */
    public static int getMinuteOfDay(String date) {
        return getMinuteOfDay(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /** 获取当前分钟 */
    public static int getMinuteOfDay() {
        return getMinuteOfDay(new Date());
    }

    // ==================== getSecondOfDay ====================

    /** 获取给定日期的秒数（0-59） */
    public static int getSecondOfDay(Date date) {
        return new DateTime(date).getSecondOfMinute();
    }

    /** 获取给定日期的秒数（0-59） */
    public static int getSecondOfDay(LocalDateTime localDateTime) {
        return toJoda(localDateTime).getSecondOfMinute();
    }

    /** 获取给定日期的秒数（自定义格式） */
    public static int getSecondOfDay(String date, String dateFormat) {
        return parse(date, dateFormat).getSecondOfMinute();
    }

    /** 获取给定日期的秒数（默认格式 yyyy-MM-dd HH:mm:ss） */
    public static int getSecondOfDay(String date) {
        return getSecondOfDay(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /** 获取当前秒数 */
    public static int getSecondOfDay() {
        return getSecondOfDay(new Date());
    }

    // ==================== getDayOfYearMaxValue ====================

    /** 获取给定日期所在年一共有多少天（365 或 366） */
    public static int getDayOfYearMaxValue() {
        return getDayOfYearMaxValue(new Date());
    }

    /** 获取给定日期所在年一共有多少天（365 或 366） */
    public static int getDayOfYearMaxValue(Date date) {
        return new DateTime(date).dayOfYear().getMaximumValue();
    }

    /** 获取给定日期所在年一共有多少天（365 或 366） */
    public static int getDayOfYearMaxValue(LocalDateTime localDateTime) {
        return toJoda(localDateTime).dayOfYear().getMaximumValue();
    }

    /** 获取给定日期所在年一共有多少天（自定义格式） */
    public static int getDayOfYearMaxValue(String date, String dateFormat) {
        return parse(date, dateFormat).dayOfYear().getMaximumValue();
    }

    /** 获取给定日期所在年一共有多少天（默认格式 yyyy-MM-dd HH:mm:ss） */
    public static int getDayOfYearMaxValue(String date) {
        return getDayOfYearMaxValue(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /** @deprecated 拼写错误，使用 {@link #getDayOfYearMaxValue()} */
    @Deprecated
    public static int getDayOfYearMaxVaule() {
        return getDayOfYearMaxValue();
    }

    /** @deprecated 拼写错误，使用 {@link #getDayOfYearMaxValue(Date)} */
    @Deprecated
    public static int getDayOfYearMaxVaule(Date date) {
        return getDayOfYearMaxValue(date);
    }

    /** @deprecated 拼写错误，使用 {@link #getDayOfYearMaxValue(LocalDateTime)} */
    @Deprecated
    public static int getDayOfYearMaxVaule(LocalDateTime localDateTime) {
        return getDayOfYearMaxValue(localDateTime);
    }

    /** @deprecated 拼写错误，使用 {@link #getDayOfYearMaxValue(String, String)} */
    @Deprecated
    public static int getDayOfYearMaxVaule(String date, String dateFormat) {
        return getDayOfYearMaxValue(date, dateFormat);
    }

    /** @deprecated 拼写错误，使用 {@link #getDayOfYearMaxValue(String)} */
    @Deprecated
    public static int getDayOfYearMaxVaule(String date) {
        return getDayOfYearMaxValue(date);
    }

    // ==================== getDayOfMonthMaxValue ====================

    /** 获取给定日期所在月一共有多少天（28/29/30/31） */
    public static int getDayOfMonthMaxValue() {
        return getDayOfMonthMaxValue(new Date());
    }

    /** 获取给定日期所在月一共有多少天（28/29/30/31） */
    public static int getDayOfMonthMaxValue(Date date) {
        return new DateTime(date).dayOfMonth().getMaximumValue();
    }

    /** 获取给定日期所在月一共有多少天（28/29/30/31） */
    public static int getDayOfMonthMaxValue(LocalDateTime localDateTime) {
        return toJoda(localDateTime).dayOfMonth().getMaximumValue();
    }

    /** 获取给定日期所在月一共有多少天（自定义格式） */
    public static int getDayOfMonthMaxValue(String date, String dateFormat) {
        return parse(date, dateFormat).dayOfMonth().getMaximumValue();
    }

    /** 获取给定日期所在月一共有多少天（默认格式 yyyy-MM-dd HH:mm:ss） */
    public static int getDayOfMonthMaxValue(String date) {
        return getDayOfMonthMaxValue(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /** @deprecated 拼写错误，使用 {@link #getDayOfMonthMaxValue()} */
    @Deprecated
    public static int getDayOfMonthMaxVaule() {
        return getDayOfMonthMaxValue();
    }

    /** @deprecated 拼写错误，使用 {@link #getDayOfMonthMaxValue(Date)} */
    @Deprecated
    public static int getDayOfMonthMaxVaule(Date date) {
        return getDayOfMonthMaxValue(date);
    }

    /** @deprecated 拼写错误，使用 {@link #getDayOfMonthMaxValue(LocalDateTime)} */
    @Deprecated
    public static int getDayOfMonthMaxVaule(LocalDateTime localDateTime) {
        return getDayOfMonthMaxValue(localDateTime);
    }

    /** @deprecated 拼写错误，使用 {@link #getDayOfMonthMaxValue(String, String)} */
    @Deprecated
    public static int getDayOfMonthMaxVaule(String date, String dateFormat) {
        return getDayOfMonthMaxValue(date, dateFormat);
    }

    /** @deprecated 拼写错误，使用 {@link #getDayOfMonthMaxValue(String)} */
    @Deprecated
    public static int getDayOfMonthMaxVaule(String date) {
        return getDayOfMonthMaxValue(date);
    }

    // ==================== getDayOfWeekMaxValue ====================

    /** 获取一周一共有多少天（固定为 7） */
    public static int getDayOfWeekMaxValue() {
        return getDayOfWeekMaxValue(new Date());
    }

    /** 获取一周一共有多少天（固定为 7） */
    public static int getDayOfWeekMaxValue(Date date) {
        return new DateTime(date).dayOfWeek().getMaximumValue();
    }

    /** 获取一周一共有多少天（固定为 7） */
    public static int getDayOfWeekMaxValue(LocalDateTime localDateTime) {
        return toJoda(localDateTime).dayOfWeek().getMaximumValue();
    }

    /** 获取一周一共有多少天（固定为 7，自定义格式） */
    public static int getDayOfWeekMaxValue(String date, String dateFormat) {
        return parse(date, dateFormat).dayOfWeek().getMaximumValue();
    }

    /** 获取一周一共有多少天（固定为 7，默认格式 yyyy-MM-dd HH:mm:ss） */
    public static int getDayOfWeekMaxValue(String date) {
        return getDayOfWeekMaxValue(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /** @deprecated 拼写错误，使用 {@link #getDayOfWeekMaxValue()} */
    @Deprecated
    public static int getDayOfWeekMaxVaule() {
        return getDayOfWeekMaxValue();
    }

    /** @deprecated 拼写错误，使用 {@link #getDayOfWeekMaxValue(Date)} */
    @Deprecated
    public static int getDayOfWeekMaxVaule(Date date) {
        return getDayOfWeekMaxValue(date);
    }

    /** @deprecated 拼写错误，使用 {@link #getDayOfWeekMaxValue(LocalDateTime)} */
    @Deprecated
    public static int getDayOfWeekMaxVaule(LocalDateTime localDateTime) {
        return getDayOfWeekMaxValue(localDateTime);
    }

    /** @deprecated 拼写错误，使用 {@link #getDayOfWeekMaxValue(String, String)} */
    @Deprecated
    public static int getDayOfWeekMaxVaule(String date, String dateFormat) {
        return getDayOfWeekMaxValue(date, dateFormat);
    }

    /** @deprecated 拼写错误，使用 {@link #getDayOfWeekMaxValue(String)} */
    @Deprecated
    public static int getDayOfWeekMaxVaule(String date) {
        return getDayOfWeekMaxValue(date);
    }

    // ==================== getNowDateTime / getTimeStampToDate ====================

    /** 获取当前日期时间 */
    public static DateTime getNowDateTime() {
        return new DateTime();
    }

    /** 时间戳转日期时间（自动识别 10 位秒级 / 13 位毫秒级） */
    public static DateTime getTimeStampToDate(long timeStamp) {
        if (timeStamp > 0 && timeStamp < 100000000000L) {
            timeStamp = timeStamp * 1000L;
        }
        return new DateTime(timeStamp);
    }

    // ==================== getTimeStampByMilliSecond ====================

    /** 获取当前毫秒时间戳 */
    public static long getTimeStampByMilliSecond() {
        return getTimeStampByMilliSecond(new Date());
    }

    /** 获取给定日期的毫秒时间戳 */
    public static long getTimeStampByMilliSecond(Date date) {
        return new DateTime(date).getMillis();
    }

    /** 获取给定日期的毫秒时间戳 */
    public static long getTimeStampByMilliSecond(LocalDateTime localDateTime) {
        return toJoda(localDateTime).getMillis();
    }

    /** 获取给定日期的毫秒时间戳（自定义格式） */
    public static long getTimeStampByMilliSecond(String date, String dateFormat) {
        return parse(date, dateFormat).getMillis();
    }

    /** 获取给定日期的毫秒时间戳（默认格式 yyyy-MM-dd HH:mm:ss） */
    public static long getTimeStampByMilliSecond(String date) {
        return getTimeStampByMilliSecond(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    // ==================== getTimeStampBySecond ====================

    /** 获取当前秒级时间戳 */
    public static long getTimeStampBySecond() {
        return getTimeStampBySecond(new Date());
    }

    /** 获取给定日期的秒级时间戳 */
    public static long getTimeStampBySecond(Date date) {
        return new DateTime(date).getMillis() / 1000;
    }

    /** 获取给定日期的秒级时间戳 */
    public static long getTimeStampBySecond(LocalDateTime localDateTime) {
        return toJoda(localDateTime).getMillis() / 1000;
    }

    /** 获取给定日期的秒级时间戳（自定义格式） */
    public static long getTimeStampBySecond(String date, String dateFormat) {
        return parse(date, dateFormat).getMillis() / 1000;
    }

    /** 获取给定日期的秒级时间戳（默认格式 yyyy-MM-dd HH:mm:ss） */
    public static long getTimeStampBySecond(String date) {
        return getTimeStampBySecond(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    // ==================== getStartDayOfYear ====================

    /** 获取给定日期所在年的第一天（1 月 1 日 00:00:00.000） */
    public static DateTime getStartDayOfYear(Date date) {
        return new DateTime(date).dayOfYear().withMinimumValue().withTimeAtStartOfDay();
    }

    /** 获取给定日期所在年的第一天（1 月 1 日 00:00:00.000） */
    public static DateTime getStartDayOfYear(LocalDateTime localDateTime) {
        return toJoda(localDateTime).dayOfYear().withMinimumValue().withTimeAtStartOfDay();
    }

    /** 获取给定日期所在年的第一天（自定义格式） */
    public static DateTime getStartDayOfYear(String date, String dateFormat) {
        return parse(date, dateFormat).dayOfYear().withMinimumValue().withTimeAtStartOfDay();
    }

    /** 获取给定日期所在年的第一天（默认格式 yyyy-MM-dd HH:mm:ss） */
    public static DateTime getStartDayOfYear(String date) {
        return getStartDayOfYear(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /** 获取当前年第一天 */
    public static DateTime getStartDayOfYear() {
        return getStartDayOfYear(new Date());
    }

    // ==================== getStartDayOfMonth ====================

    /** 获取给定日期所在月的第一天（1 日 00:00:00.000） */
    public static DateTime getStartDayOfMonth(Date date) {
        return new DateTime(date).dayOfMonth().withMinimumValue().withTimeAtStartOfDay();
    }

    /** 获取给定日期所在月的第一天（1 日 00:00:00.000） */
    public static DateTime getStartDayOfMonth(LocalDateTime localDateTime) {
        return toJoda(localDateTime).dayOfMonth().withMinimumValue().withTimeAtStartOfDay();
    }

    /** 获取给定日期所在月的第一天（自定义格式） */
    public static DateTime getStartDayOfMonth(String date, String dateFormat) {
        return parse(date, dateFormat).dayOfMonth().withMinimumValue().withTimeAtStartOfDay();
    }

    /** 获取给定日期所在月的第一天（默认格式 yyyy-MM-dd HH:mm:ss） */
    public static DateTime getStartDayOfMonth(String date) {
        return getStartDayOfMonth(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /** 获取当前月第一天 */
    public static DateTime getStartDayOfMonth() {
        return getStartDayOfMonth(new Date());
    }

    // ==================== getStartDayOfQuarter ====================

    /** 获取当前日期所在季度的第一天 */
    public static DateTime getStartDayOfQuarter() {
        return getStartDayOfQuarter(new Date());
    }

    /** 获取给定日期所在季度的第一天 */
    public static DateTime getStartDayOfQuarter(Date date) {
        return startOfQuarter(new DateTime(date));
    }

    /** 获取给定日期所在季度的第一天 */
    public static DateTime getStartDayOfQuarter(LocalDateTime localDateTime) {
        return startOfQuarter(toJoda(localDateTime));
    }

    /** 获取给定日期所在季度的第一天（自定义格式） */
    public static DateTime getStartDayOfQuarter(String date, String dateFormat) {
        return startOfQuarter(parse(date, dateFormat));
    }

    /** 获取给定日期所在季度的第一天（默认格式 yyyy-MM-dd HH:mm:ss） */
    public static DateTime getStartDayOfQuarter(String date) {
        return getStartDayOfQuarter(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    // ==================== getStartDayOfWeek ====================

    /** 获取给定日期所在周的第一天（ISO-8601，周一 00:00:00.000） */
    public static DateTime getStartDayOfWeek(Date date) {
        return new DateTime(date).dayOfWeek().withMinimumValue().withTimeAtStartOfDay();
    }

    /** 获取给定日期所在周的第一天（ISO-8601，周一 00:00:00.000） */
    public static DateTime getStartDayOfWeek(LocalDateTime localDateTime) {
        return toJoda(localDateTime).dayOfWeek().withMinimumValue().withTimeAtStartOfDay();
    }

    /** 获取给定日期所在周的第一天（自定义格式） */
    public static DateTime getStartDayOfWeek(String date, String dateFormat) {
        return parse(date, dateFormat).dayOfWeek().withMinimumValue().withTimeAtStartOfDay();
    }

    /** 获取给定日期所在周的第一天（默认格式 yyyy-MM-dd HH:mm:ss） */
    public static DateTime getStartDayOfWeek(String date) {
        return getStartDayOfWeek(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /** 获取当前周第一天 */
    public static DateTime getStartDayOfWeek() {
        return getStartDayOfWeek(new Date());
    }

    // ==================== getStartTimeOfDay ====================

    /** 获取给定日期的当天开始时刻（00:00:00.000） */
    public static DateTime getStartTimeOfDay(Date date) {
        return new DateTime(date).withTimeAtStartOfDay();
    }

    /** 获取给定日期的当天开始时刻（00:00:00.000） */
    public static DateTime getStartTimeOfDay(LocalDateTime localDateTime) {
        return toJoda(localDateTime).withTimeAtStartOfDay();
    }

    /** 获取给定日期的当天开始时刻（自定义格式） */
    public static DateTime getStartTimeOfDay(String date, String dateFormat) {
        return parse(date, dateFormat).withTimeAtStartOfDay();
    }

    /** 获取给定日期的当天开始时刻（默认格式 yyyy-MM-dd HH:mm:ss） */
    public static DateTime getStartTimeOfDay(String date) {
        return getStartTimeOfDay(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /** 获取今天的开始时刻 */
    public static DateTime getStartTimeOfDay() {
        return getStartTimeOfDay(new Date());
    }

    // ==================== getEndDayOfYear ====================

    /** 获取给定日期所在年的最后一天（12 月 31 日 23:59:59.999） */
    public static DateTime getEndDayOfYear(Date date) {
        return new DateTime(date).dayOfYear().withMaximumValue().millisOfDay().withMaximumValue();
    }

    /** 获取给定日期所在年的最后一天（12 月 31 日 23:59:59.999） */
    public static DateTime getEndDayOfYear(LocalDateTime localDateTime) {
        return toJoda(localDateTime).dayOfYear().withMaximumValue().millisOfDay().withMaximumValue();
    }

    /** 获取给定日期所在年的最后一天（自定义格式） */
    public static DateTime getEndDayOfYear(String date, String dateFormat) {
        return parse(date, dateFormat).dayOfYear().withMaximumValue().millisOfDay().withMaximumValue();
    }

    /** 获取给定日期所在年的最后一天（默认格式 yyyy-MM-dd HH:mm:ss） */
    public static DateTime getEndDayOfYear(String date) {
        return getEndDayOfYear(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /** 获取当前年最后一天 */
    public static DateTime getEndDayOfYear() {
        return getEndDayOfYear(new Date());
    }

    // ==================== getEndDayOfMonth ====================

    /** 获取给定日期所在月的最后一天（23:59:59.999） */
    public static DateTime getEndDayOfMonth(Date date) {
        return new DateTime(date).dayOfMonth().withMaximumValue().millisOfDay().withMaximumValue();
    }

    /** 获取给定日期所在月的最后一天（23:59:59.999） */
    public static DateTime getEndDayOfMonth(LocalDateTime localDateTime) {
        return toJoda(localDateTime).dayOfMonth().withMaximumValue().millisOfDay().withMaximumValue();
    }

    /** 获取给定日期所在月的最后一天（自定义格式） */
    public static DateTime getEndDayOfMonth(String date, String dateFormat) {
        return parse(date, dateFormat).dayOfMonth().withMaximumValue().millisOfDay().withMaximumValue();
    }

    /** 获取给定日期所在月的最后一天（默认格式 yyyy-MM-dd HH:mm:ss） */
    public static DateTime getEndDayOfMonth(String date) {
        return getEndDayOfMonth(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /** 获取当前月最后一天 */
    public static DateTime getEndDayOfMonth() {
        return getEndDayOfMonth(new Date());
    }

    // ==================== getEndDayOfWeek ====================

    /** 获取给定日期所在周的最后一天（ISO-8601，周日 23:59:59.999） */
    public static DateTime getEndDayOfWeek(Date date) {
        return new DateTime(date).dayOfWeek().withMaximumValue().millisOfDay().withMaximumValue();
    }

    /** 获取给定日期所在周的最后一天（ISO-8601，周日 23:59:59.999） */
    public static DateTime getEndDayOfWeek(LocalDateTime localDateTime) {
        return toJoda(localDateTime).dayOfWeek().withMaximumValue().millisOfDay().withMaximumValue();
    }

    /** 获取给定日期所在周的最后一天（自定义格式） */
    public static DateTime getEndDayOfWeek(String date, String dateFormat) {
        return parse(date, dateFormat).dayOfWeek().withMaximumValue().millisOfDay().withMaximumValue();
    }

    /** 获取给定日期所在周的最后一天（默认格式 yyyy-MM-dd HH:mm:ss） */
    public static DateTime getEndDayOfWeek(String date) {
        return getEndDayOfWeek(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /** 获取当前周最后一天 */
    public static DateTime getEndDayOfWeek() {
        return getEndDayOfWeek(new Date());
    }

    // ==================== getEndTimeOfDay ====================

    /** 获取给定日期的当天最后时刻（23:59:59.999） */
    public static DateTime getEndTimeOfDay(Date date) {
        return new DateTime(date).millisOfDay().withMaximumValue();
    }

    /** 获取给定日期的当天最后时刻（23:59:59.999） */
    public static DateTime getEndTimeOfDay(LocalDateTime localDateTime) {
        return toJoda(localDateTime).millisOfDay().withMaximumValue();
    }

    /** 获取给定日期的当天最后时刻（自定义格式） */
    public static DateTime getEndTimeOfDay(String date, String dateFormat) {
        return parse(date, dateFormat).millisOfDay().withMaximumValue();
    }

    /** 获取给定日期的当天最后时刻（默认格式 yyyy-MM-dd HH:mm:ss） */
    public static DateTime getEndTimeOfDay(String date) {
        return getEndTimeOfDay(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    /** 获取今天的最后时刻 */
    public static DateTime getEndTimeOfDay() {
        return getEndTimeOfDay(new Date());
    }

    // ==================== getEndDayOfQuarter ====================

    /** 获取当前日期所在季度的最后一天（23:59:59.999） */
    public static DateTime getEndDayOfQuarter() {
        return getEndDayOfQuarter(new Date());
    }

    /** 获取给定日期所在季度的最后一天（23:59:59.999） */
    public static DateTime getEndDayOfQuarter(Date date) {
        return endOfQuarter(new DateTime(date));
    }

    /** 获取给定日期所在季度的最后一天（23:59:59.999） */
    public static DateTime getEndDayOfQuarter(LocalDateTime localDateTime) {
        return endOfQuarter(toJoda(localDateTime));
    }

    /** 获取给定日期所在季度的最后一天（自定义格式） */
    public static DateTime getEndDayOfQuarter(String date, String dateFormat) {
        return endOfQuarter(parse(date, dateFormat));
    }

    /** 获取给定日期所在季度的最后一天（默认格式 yyyy-MM-dd HH:mm:ss） */
    public static DateTime getEndDayOfQuarter(String date) {
        return getEndDayOfQuarter(date, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    }

    // ==================== isLeapYear ====================

    /** 判断给定年份是否为闰年 */
    public static boolean isLeapYear(int year) {
        return Year.isLeap(year);
    }
}