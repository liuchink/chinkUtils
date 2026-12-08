package com.liuchink.chinkutils.date;

import org.joda.time.*;
import org.joda.time.format.DateTimeFormat;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;

/**
 * 日期操作工具类
 *
 * @author liuchink
 * @since 2020/12/11 9:56
 */
public class ChinkDateOperationUtils {

    private static final ZoneId ZONE = ZoneId.systemDefault();

    private ChinkDateOperationUtils() {}

    private static DateTime toJoda(LocalDateTime ldt) {
        return ldt == null ? null : new DateTime(ldt.atZone(ZONE).toInstant().toEpochMilli());
    }

    private static DateTime toJoda(Date date) {
        return date == null ? null : new DateTime(date);
    }

    private static DateTime toJoda(String date) {
        return date == null ? null : ChinkDateFormatUtils.toDateTime(date);
    }

    private static DateTime toJoda(String date, String format) {
        return date == null ? null : DateTime.parse(date, DateTimeFormat.forPattern(format));
    }

    // ==================== isAfter ====================

    /** 判断第一个时间是否在第二个时间之后 */
    public static boolean isAfter(LocalDateTime t1, LocalDateTime t2) {
        return isAfter(toJoda(t1), toJoda(t2));
    }

    /** 判断第一个时间是否在第二个时间之后 */
    public static boolean isAfter(Date t1, Date t2) {
        return isAfter(toJoda(t1), toJoda(t2));
    }

    /** 判断第一个时间是否在第二个时间之后（默认格式 yyyy-MM-dd HH:mm:ss） */
    public static boolean isAfter(String t1, String t2) {
        return isAfter(toJoda(t1), toJoda(t2));
    }

    /** 判断第一个时间是否在第二个时间之后（自定义格式） */
    public static boolean isAfter(String t1, String t2, String format) {
        return isAfter(toJoda(t1, format), toJoda(t2, format));
    }

    /** 判断第一个时间是否在第二个时间之后 */
    public static boolean isAfter(DateTime t1, DateTime t2) {
        return t1 != null && t2 != null && t1.isAfter(t2);
    }

    // ==================== isBefore ====================

    /** 判断第一个时间是否在第二个时间之前 */
    public static boolean isBefore(LocalDateTime t1, LocalDateTime t2) {
        return isBefore(toJoda(t1), toJoda(t2));
    }

    /** 判断第一个时间是否在第二个时间之前 */
    public static boolean isBefore(Date t1, Date t2) {
        return isBefore(toJoda(t1), toJoda(t2));
    }

    /** 判断第一个时间是否在第二个时间之前（默认格式 yyyy-MM-dd HH:mm:ss） */
    public static boolean isBefore(String t1, String t2) {
        return isBefore(toJoda(t1), toJoda(t2));
    }

    /** 判断第一个时间是否在第二个时间之前（自定义格式） */
    public static boolean isBefore(String t1, String t2, String format) {
        return isBefore(toJoda(t1, format), toJoda(t2, format));
    }

    /** 判断第一个时间是否在第二个时间之前 */
    public static boolean isBefore(DateTime t1, DateTime t2) {
        return t1 != null && t2 != null && t1.isBefore(t2);
    }

    // ==================== isEqual ====================

    /** 判断两个时间是否完全相等（毫秒级） */
    public static boolean isEqual(LocalDateTime t1, LocalDateTime t2) {
        return isEqual(toJoda(t1), toJoda(t2));
    }

    /** 判断两个时间是否完全相等（毫秒级） */
    public static boolean isEqual(Date t1, Date t2) {
        return isEqual(toJoda(t1), toJoda(t2));
    }

    /** 判断两个时间是否完全相等（默认格式 yyyy-MM-dd HH:mm:ss） */
    public static boolean isEqual(String t1, String t2) {
        return isEqual(toJoda(t1), toJoda(t2));
    }

    /** 判断两个时间是否完全相等（自定义格式） */
    public static boolean isEqual(String t1, String t2, String format) {
        return isEqual(toJoda(t1, format), toJoda(t2, format));
    }

    /** 判断两个时间是否完全相等（毫秒级） */
    public static boolean isEqual(DateTime t1, DateTime t2) {
        return t1 != null && t2 != null && t1.isEqual(t2);
    }

    // ==================== isAfterNow ====================

    /** 判断给定时间是否在当前时间之后 */
    public static boolean isAfterNow(LocalDateTime ldt) {
        return isAfterNow(toJoda(ldt));
    }

    /** 判断给定时间是否在当前时间之后 */
    public static boolean isAfterNow(Date date) {
        return isAfterNow(toJoda(date));
    }

    /** 判断给定时间是否在当前时间之后（默认格式 yyyy-MM-dd HH:mm:ss） */
    public static boolean isAfterNow(String date) {
        return isAfterNow(toJoda(date));
    }

    /** 判断给定时间是否在当前时间之后（自定义格式） */
    public static boolean isAfterNow(String date, String format) {
        return isAfterNow(toJoda(date, format));
    }

    /** 判断给定时间是否在当前时间之后 */
    public static boolean isAfterNow(DateTime dt) {
        return dt != null && dt.isAfterNow();
    }

    // ==================== isBeforeNow ====================

    /** 判断给定时间是否在当前时间之前 */
    public static boolean isBeforeNow(LocalDateTime ldt) {
        return isBeforeNow(toJoda(ldt));
    }

    /** 判断给定时间是否在当前时间之前 */
    public static boolean isBeforeNow(Date date) {
        return isBeforeNow(toJoda(date));
    }

    /** 判断给定时间是否在当前时间之前（默认格式 yyyy-MM-dd HH:mm:ss） */
    public static boolean isBeforeNow(String date) {
        return isBeforeNow(toJoda(date));
    }

    /** 判断给定时间是否在当前时间之前（自定义格式） */
    public static boolean isBeforeNow(String date, String format) {
        return isBeforeNow(toJoda(date, format));
    }

    /** 判断给定时间是否在当前时间之前 */
    public static boolean isBeforeNow(DateTime dt) {
        return dt != null && dt.isBeforeNow();
    }

    // ==================== isEqualNow ====================

    /** 判断给定时间是否与当前时间完全相等（毫秒级） */
    public static boolean isEqualNow(LocalDateTime ldt) {
        return isEqualNow(toJoda(ldt));
    }

    /** 判断给定时间是否与当前时间完全相等（毫秒级） */
    public static boolean isEqualNow(Date date) {
        return isEqualNow(toJoda(date));
    }

    /** 判断给定时间是否与当前时间完全相等（默认格式 yyyy-MM-dd HH:mm:ss） */
    public static boolean isEqualNow(String date) {
        return isEqualNow(toJoda(date));
    }

    /** 判断给定时间是否与当前时间完全相等（自定义格式） */
    public static boolean isEqualNow(String date, String format) {
        return isEqualNow(toJoda(date, format));
    }

    /** 判断给定时间是否与当前时间完全相等（毫秒级） */
    public static boolean isEqualNow(DateTime dt) {
        return dt != null && dt.isEqualNow();
    }

    // ==================== addDays ====================

    /** 在给定日期上增加指定天数 */
    public static DateTime addDays(LocalDateTime ldt, int count) {
        return addDays(toJoda(ldt), count);
    }

    /** 在给定日期上增加指定天数 */
    public static DateTime addDays(Date date, int count) {
        return addDays(toJoda(date), count);
    }

    /** 在给定日期上增加指定天数（默认格式 yyyy-MM-dd HH:mm:ss） */
    public static DateTime addDays(String date, int count) {
        return addDays(toJoda(date), count);
    }

    /** 在给定日期上增加指定天数（自定义格式） */
    public static DateTime addDays(String date, String format, int count) {
        return addDays(toJoda(date, format), count);
    }

    /** 在给定日期上增加指定天数 */
    public static DateTime addDays(DateTime dt, int count) {
        return dt == null ? null : dt.plusDays(count);
    }

    // ==================== addHours ====================

    /** 在给定日期上增加指定小时数 */
    public static DateTime addHours(LocalDateTime ldt, int count) {
        return addHours(toJoda(ldt), count);
    }

    /** 在给定日期上增加指定小时数 */
    public static DateTime addHours(Date date, int count) {
        return addHours(toJoda(date), count);
    }

    /** 在给定日期上增加指定小时数（默认格式 yyyy-MM-dd HH:mm:ss） */
    public static DateTime addHours(String date, int count) {
        return addHours(toJoda(date), count);
    }

    /** 在给定日期上增加指定小时数（自定义格式） */
    public static DateTime addHours(String date, String format, int count) {
        return addHours(toJoda(date, format), count);
    }

    /** 在给定日期上增加指定小时数 */
    public static DateTime addHours(DateTime dt, int count) {
        return dt == null ? null : dt.plusHours(count);
    }

    // ==================== addMilliseconds ====================

    /** 在给定日期上增加指定毫秒数 */
    public static DateTime addMilliseconds(LocalDateTime ldt, int count) {
        return addMilliseconds(toJoda(ldt), count);
    }

    /** 在给定日期上增加指定毫秒数 */
    public static DateTime addMilliseconds(Date date, int count) {
        return addMilliseconds(toJoda(date), count);
    }

    /** 在给定日期上增加指定毫秒数（默认格式 yyyy-MM-dd HH:mm:ss） */
    public static DateTime addMilliseconds(String date, int count) {
        return addMilliseconds(toJoda(date), count);
    }

    /** 在给定日期上增加指定毫秒数（自定义格式） */
    public static DateTime addMilliseconds(String date, String format, int count) {
        return addMilliseconds(toJoda(date, format), count);
    }

    /** 在给定日期上增加指定毫秒数 */
    public static DateTime addMilliseconds(DateTime dt, int count) {
        return dt == null ? null : dt.plusMillis(count);
    }

    // ==================== addMinutes ====================

    /** 在给定日期上增加指定分钟数 */
    public static DateTime addMinutes(LocalDateTime ldt, int count) {
        return addMinutes(toJoda(ldt), count);
    }

    /** 在给定日期上增加指定分钟数 */
    public static DateTime addMinutes(Date date, int count) {
        return addMinutes(toJoda(date), count);
    }

    /** 在给定日期上增加指定分钟数（默认格式 yyyy-MM-dd HH:mm:ss） */
    public static DateTime addMinutes(String date, int count) {
        return addMinutes(toJoda(date), count);
    }

    /** 在给定日期上增加指定分钟数（自定义格式） */
    public static DateTime addMinutes(String date, String format, int count) {
        return addMinutes(toJoda(date, format), count);
    }

    /** 在给定日期上增加指定分钟数 */
    public static DateTime addMinutes(DateTime dt, int count) {
        return dt == null ? null : dt.plusMinutes(count);
    }

    // ==================== addMonths ====================

    /** 在给定日期上增加指定月数 */
    public static DateTime addMonths(LocalDateTime ldt, int count) {
        return addMonths(toJoda(ldt), count);
    }

    /** 在给定日期上增加指定月数 */
    public static DateTime addMonths(Date date, int count) {
        return addMonths(toJoda(date), count);
    }

    /** 在给定日期上增加指定月数（默认格式 yyyy-MM-dd HH:mm:ss） */
    public static DateTime addMonths(String date, int count) {
        return addMonths(toJoda(date), count);
    }

    /** 在给定日期上增加指定月数（自定义格式） */
    public static DateTime addMonths(String date, String format, int count) {
        return addMonths(toJoda(date, format), count);
    }

    /** 在给定日期上增加指定月数 */
    public static DateTime addMonths(DateTime dt, int count) {
        return dt == null ? null : dt.plusMonths(count);
    }

    // ==================== addSeconds ====================

    /** 在给定日期上增加指定秒数 */
    public static DateTime addSeconds(LocalDateTime ldt, int count) {
        return addSeconds(toJoda(ldt), count);
    }

    /** 在给定日期上增加指定秒数 */
    public static DateTime addSeconds(Date date, int count) {
        return addSeconds(toJoda(date), count);
    }

    /** 在给定日期上增加指定秒数（默认格式 yyyy-MM-dd HH:mm:ss） */
    public static DateTime addSeconds(String date, int count) {
        return addSeconds(toJoda(date), count);
    }

    /** 在给定日期上增加指定秒数（自定义格式） */
    public static DateTime addSeconds(String date, String format, int count) {
        return addSeconds(toJoda(date, format), count);
    }

    /** 在给定日期上增加指定秒数 */
    public static DateTime addSeconds(DateTime dt, int count) {
        return dt == null ? null : dt.plusSeconds(count);
    }

    // ==================== addWeeks ====================

    /** 在给定日期上增加指定周数 */
    public static DateTime addWeeks(LocalDateTime ldt, int count) {
        return addWeeks(toJoda(ldt), count);
    }

    /** 在给定日期上增加指定周数 */
    public static DateTime addWeeks(Date date, int count) {
        return addWeeks(toJoda(date), count);
    }

    /** 在给定日期上增加指定周数（默认格式 yyyy-MM-dd HH:mm:ss） */
    public static DateTime addWeeks(String date, int count) {
        return addWeeks(toJoda(date), count);
    }

    /** 在给定日期上增加指定周数（自定义格式） */
    public static DateTime addWeeks(String date, String format, int count) {
        return addWeeks(toJoda(date, format), count);
    }

    /** 在给定日期上增加指定周数 */
    public static DateTime addWeeks(DateTime dt, int count) {
        return dt == null ? null : dt.plusWeeks(count);
    }

    // ==================== addYears ====================

    /** 在给定日期上增加指定年数 */
    public static DateTime addYears(LocalDateTime ldt, int count) {
        return addYears(toJoda(ldt), count);
    }

    /** 在给定日期上增加指定年数 */
    public static DateTime addYears(Date date, int count) {
        return addYears(toJoda(date), count);
    }

    /** 在给定日期上增加指定年数（默认格式 yyyy-MM-dd HH:mm:ss） */
    public static DateTime addYears(String date, int count) {
        return addYears(toJoda(date), count);
    }

    /** 在给定日期上增加指定年数（自定义格式） */
    public static DateTime addYears(String date, String format, int count) {
        return addYears(toJoda(date, format), count);
    }

    /** 在给定日期上增加指定年数 */
    public static DateTime addYears(DateTime dt, int count) {
        return dt == null ? null : dt.plusYears(count);
    }

    // ==================== subtractionDays ====================

    /** 在给定日期上减少指定天数 */
    public static DateTime subtractionDays(LocalDateTime ldt, int count) {
        return subtractionDays(toJoda(ldt), count);
    }

    /** 在给定日期上减少指定天数 */
    public static DateTime subtractionDays(Date date, int count) {
        return subtractionDays(toJoda(date), count);
    }

    /** 在给定日期上减少指定天数（默认格式 yyyy-MM-dd HH:mm:ss） */
    public static DateTime subtractionDays(String date, int count) {
        return subtractionDays(toJoda(date), count);
    }

    /** 在给定日期上减少指定天数（自定义格式） */
    public static DateTime subtractionDays(String date, String format, int count) {
        return subtractionDays(toJoda(date, format), count);
    }

    /** 在给定日期上减少指定天数 */
    public static DateTime subtractionDays(DateTime dt, int count) {
        return dt == null ? null : dt.minusDays(count);
    }

    // ==================== subtractionHours ====================

    /** 在给定日期上减少指定小时数 */
    public static DateTime subtractionHours(LocalDateTime ldt, int count) {
        return subtractionHours(toJoda(ldt), count);
    }

    /** 在给定日期上减少指定小时数 */
    public static DateTime subtractionHours(Date date, int count) {
        return subtractionHours(toJoda(date), count);
    }

    /** 在给定日期上减少指定小时数（默认格式 yyyy-MM-dd HH:mm:ss） */
    public static DateTime subtractionHours(String date, int count) {
        return subtractionHours(toJoda(date), count);
    }

    /** 在给定日期上减少指定小时数（自定义格式） */
    public static DateTime subtractionHours(String date, String format, int count) {
        return subtractionHours(toJoda(date, format), count);
    }

    /** 在给定日期上减少指定小时数 */
    public static DateTime subtractionHours(DateTime dt, int count) {
        return dt == null ? null : dt.minusHours(count);
    }

    // ==================== subtractionMilliseconds ====================

    /** 在给定日期上减少指定毫秒数 */
    public static DateTime subtractionMilliseconds(LocalDateTime ldt, int count) {
        return subtractionMilliseconds(toJoda(ldt), count);
    }

    /** 在给定日期上减少指定毫秒数 */
    public static DateTime subtractionMilliseconds(Date date, int count) {
        return subtractionMilliseconds(toJoda(date), count);
    }

    /** 在给定日期上减少指定毫秒数（默认格式 yyyy-MM-dd HH:mm:ss） */
    public static DateTime subtractionMilliseconds(String date, int count) {
        return subtractionMilliseconds(toJoda(date), count);
    }

    /** 在给定日期上减少指定毫秒数（自定义格式） */
    public static DateTime subtractionMilliseconds(String date, String format, int count) {
        return subtractionMilliseconds(toJoda(date, format), count);
    }

    /** 在给定日期上减少指定毫秒数 */
    public static DateTime subtractionMilliseconds(DateTime dt, int count) {
        return dt == null ? null : dt.minusMillis(count);
    }

    // ==================== subtractionMinutes ====================

    /** 在给定日期上减少指定分钟数 */
    public static DateTime subtractionMinutes(LocalDateTime ldt, int count) {
        return subtractionMinutes(toJoda(ldt), count);
    }

    /** 在给定日期上减少指定分钟数 */
    public static DateTime subtractionMinutes(Date date, int count) {
        return subtractionMinutes(toJoda(date), count);
    }

    /** 在给定日期上减少指定分钟数（默认格式 yyyy-MM-dd HH:mm:ss） */
    public static DateTime subtractionMinutes(String date, int count) {
        return subtractionMinutes(toJoda(date), count);
    }

    /** 在给定日期上减少指定分钟数（自定义格式） */
    public static DateTime subtractionMinutes(String date, String format, int count) {
        return subtractionMinutes(toJoda(date, format), count);
    }

    /** 在给定日期上减少指定分钟数 */
    public static DateTime subtractionMinutes(DateTime dt, int count) {
        return dt == null ? null : dt.minusMinutes(count);
    }

    // ==================== subtractionMonths ====================

    /** 在给定日期上减少指定月数 */
    public static DateTime subtractionMonths(LocalDateTime ldt, int count) {
        return subtractionMonths(toJoda(ldt), count);
    }

    /** 在给定日期上减少指定月数 */
    public static DateTime subtractionMonths(Date date, int count) {
        return subtractionMonths(toJoda(date), count);
    }

    /** 在给定日期上减少指定月数（默认格式 yyyy-MM-dd HH:mm:ss） */
    public static DateTime subtractionMonths(String date, int count) {
        return subtractionMonths(toJoda(date), count);
    }

    /** 在给定日期上减少指定月数（自定义格式） */
    public static DateTime subtractionMonths(String date, String format, int count) {
        return subtractionMonths(toJoda(date, format), count);
    }

    /** 在给定日期上减少指定月数 */
    public static DateTime subtractionMonths(DateTime dt, int count) {
        return dt == null ? null : dt.minusMonths(count);
    }

    // ==================== subtractionSeconds ====================

    /** 在给定日期上减少指定秒数 */
    public static DateTime subtractionSeconds(LocalDateTime ldt, int count) {
        return subtractionSeconds(toJoda(ldt), count);
    }

    /** 在给定日期上减少指定秒数 */
    public static DateTime subtractionSeconds(Date date, int count) {
        return subtractionSeconds(toJoda(date), count);
    }

    /** 在给定日期上减少指定秒数（默认格式 yyyy-MM-dd HH:mm:ss） */
    public static DateTime subtractionSeconds(String date, int count) {
        return subtractionSeconds(toJoda(date), count);
    }

    /** 在给定日期上减少指定秒数（自定义格式） */
    public static DateTime subtractionSeconds(String date, String format, int count) {
        return subtractionSeconds(toJoda(date, format), count);
    }

    /** 在给定日期上减少指定秒数 */
    public static DateTime subtractionSeconds(DateTime dt, int count) {
        return dt == null ? null : dt.minusSeconds(count);
    }

    // ==================== subtractionWeeks ====================

    /** 在给定日期上减少指定周数 */
    public static DateTime subtractionWeeks(LocalDateTime ldt, int count) {
        return subtractionWeeks(toJoda(ldt), count);
    }

    /** 在给定日期上减少指定周数 */
    public static DateTime subtractionWeeks(Date date, int count) {
        return subtractionWeeks(toJoda(date), count);
    }

    /** 在给定日期上减少指定周数（默认格式 yyyy-MM-dd HH:mm:ss） */
    public static DateTime subtractionWeeks(String date, int count) {
        return subtractionWeeks(toJoda(date), count);
    }

    /** 在给定日期上减少指定周数（自定义格式） */
    public static DateTime subtractionWeeks(String date, String format, int count) {
        return subtractionWeeks(toJoda(date, format), count);
    }

    /** 在给定日期上减少指定周数 */
    public static DateTime subtractionWeeks(DateTime dt, int count) {
        return dt == null ? null : dt.minusWeeks(count);
    }

    // ==================== subtractionYears ====================

    /** 在给定日期上减少指定年数 */
    public static DateTime subtractionYears(LocalDateTime ldt, int count) {
        return subtractionYears(toJoda(ldt), count);
    }

    /** 在给定日期上减少指定年数 */
    public static DateTime subtractionYears(Date date, int count) {
        return subtractionYears(toJoda(date), count);
    }

    /** 在给定日期上减少指定年数（默认格式 yyyy-MM-dd HH:mm:ss） */
    public static DateTime subtractionYears(String date, int count) {
        return subtractionYears(toJoda(date), count);
    }

    /** 在给定日期上减少指定年数（自定义格式） */
    public static DateTime subtractionYears(String date, String format, int count) {
        return subtractionYears(toJoda(date, format), count);
    }

    /** 在给定日期上减少指定年数 */
    public static DateTime subtractionYears(DateTime dt, int count) {
        return dt == null ? null : dt.minusYears(count);
    }

    // ==================== betweenYear ====================

    /** 计算两个日期相差的年数（t2 - t1，t2 在前返回负数） */
    public static int betweenYear(LocalDateTime t1, LocalDateTime t2) {
        return betweenYear(toJoda(t1), toJoda(t2));
    }

    /** 计算两个日期相差的年数（t2 - t1，t2 在前返回负数） */
    public static int betweenYear(Date t1, Date t2) {
        return betweenYear(toJoda(t1), toJoda(t2));
    }

    /** 计算两个日期相差的年数（默认格式 yyyy-MM-dd HH:mm:ss） */
    public static int betweenYear(String t1, String t2) {
        return betweenYear(toJoda(t1), toJoda(t2));
    }

    /** 计算两个日期相差的年数（自定义格式） */
    public static int betweenYear(String t1, String t2, String format) {
        return betweenYear(toJoda(t1, format), toJoda(t2, format));
    }

    /** 计算两个日期相差的年数（t2 - t1，t2 在前返回负数） */
    public static int betweenYear(DateTime t1, DateTime t2) {
        return t1 == null || t2 == null ? 0 : Years.yearsBetween(t1, t2).getYears();
    }

    // ==================== betweenMonth ====================

    /** 计算两个日期相差的月数（t2 - t1，t2 在前返回负数） */
    public static int betweenMonth(LocalDateTime t1, LocalDateTime t2) {
        return betweenMonth(toJoda(t1), toJoda(t2));
    }

    /** 计算两个日期相差的月数（t2 - t1，t2 在前返回负数） */
    public static int betweenMonth(Date t1, Date t2) {
        return betweenMonth(toJoda(t1), toJoda(t2));
    }

    /** 计算两个日期相差的月数（默认格式 yyyy-MM-dd HH:mm:ss） */
    public static int betweenMonth(String t1, String t2) {
        return betweenMonth(toJoda(t1), toJoda(t2));
    }

    /** 计算两个日期相差的月数（自定义格式） */
    public static int betweenMonth(String t1, String t2, String format) {
        return betweenMonth(toJoda(t1, format), toJoda(t2, format));
    }

    /** 计算两个日期相差的月数（t2 - t1，t2 在前返回负数） */
    public static int betweenMonth(DateTime t1, DateTime t2) {
        return t1 == null || t2 == null ? 0 : Months.monthsBetween(t1, t2).getMonths();
    }

    // ==================== betweenDays ====================

    /** 计算两个日期相差的天数（t2 - t1，t2 在前返回负数） */
    public static int betweenDays(LocalDateTime t1, LocalDateTime t2) {
        return betweenDays(toJoda(t1), toJoda(t2));
    }

    /** 计算两个日期相差的天数（t2 - t1，t2 在前返回负数） */
    public static int betweenDays(Date t1, Date t2) {
        return betweenDays(toJoda(t1), toJoda(t2));
    }

    /** 计算两个日期相差的天数（默认格式 yyyy-MM-dd HH:mm:ss） */
    public static int betweenDays(String t1, String t2) {
        return betweenDays(toJoda(t1), toJoda(t2));
    }

    /** 计算两个日期相差的天数（自定义格式） */
    public static int betweenDays(String t1, String t2, String format) {
        return betweenDays(toJoda(t1, format), toJoda(t2, format));
    }

    /** 计算两个日期相差的天数（t2 - t1，t2 在前返回负数） */
    public static int betweenDays(DateTime t1, DateTime t2) {
        return t1 == null || t2 == null ? 0 : Days.daysBetween(t1, t2).getDays();
    }

    // ==================== betweenHour ====================

    /** 计算两个日期相差的小时数（t2 - t1，t2 在前返回负数） */
    public static int betweenHour(LocalDateTime t1, LocalDateTime t2) {
        return betweenHour(toJoda(t1), toJoda(t2));
    }

    /** 计算两个日期相差的小时数（t2 - t1，t2 在前返回负数） */
    public static int betweenHour(Date t1, Date t2) {
        return betweenHour(toJoda(t1), toJoda(t2));
    }

    /** 计算两个日期相差的小时数（默认格式 yyyy-MM-dd HH:mm:ss） */
    public static int betweenHour(String t1, String t2) {
        return betweenHour(toJoda(t1), toJoda(t2));
    }

    /** 计算两个日期相差的小时数（自定义格式） */
    public static int betweenHour(String t1, String t2, String format) {
        return betweenHour(toJoda(t1, format), toJoda(t2, format));
    }

    /** 计算两个日期相差的小时数（t2 - t1，t2 在前返回负数） */
    public static int betweenHour(DateTime t1, DateTime t2) {
        return t1 == null || t2 == null ? 0 : Hours.hoursBetween(t1, t2).getHours();
    }

    // ==================== betweenMinute ====================

    /** 计算两个日期相差的分钟数（t2 - t1，t2 在前返回负数） */
    public static int betweenMinute(LocalDateTime t1, LocalDateTime t2) {
        return betweenMinute(toJoda(t1), toJoda(t2));
    }

    /** 计算两个日期相差的分钟数（t2 - t1，t2 在前返回负数） */
    public static int betweenMinute(Date t1, Date t2) {
        return betweenMinute(toJoda(t1), toJoda(t2));
    }

    /** 计算两个日期相差的分钟数（默认格式 yyyy-MM-dd HH:mm:ss） */
    public static int betweenMinute(String t1, String t2) {
        return betweenMinute(toJoda(t1), toJoda(t2));
    }

    /** 计算两个日期相差的分钟数（自定义格式） */
    public static int betweenMinute(String t1, String t2, String format) {
        return betweenMinute(toJoda(t1, format), toJoda(t2, format));
    }

    /** 计算两个日期相差的分钟数（t2 - t1，t2 在前返回负数） */
    public static int betweenMinute(DateTime t1, DateTime t2) {
        return t1 == null || t2 == null ? 0 : Minutes.minutesBetween(t1, t2).getMinutes();
    }

    // ==================== betweenSecond ====================

    /** 计算两个日期相差的秒数（t2 - t1，t2 在前返回负数） */
    public static int betweenSecond(LocalDateTime t1, LocalDateTime t2) {
        return betweenSecond(toJoda(t1), toJoda(t2));
    }

    /** 计算两个日期相差的秒数（t2 - t1，t2 在前返回负数） */
    public static int betweenSecond(Date t1, Date t2) {
        return betweenSecond(toJoda(t1), toJoda(t2));
    }

    /** 计算两个日期相差的秒数（默认格式 yyyy-MM-dd HH:mm:ss） */
    public static int betweenSecond(String t1, String t2) {
        return betweenSecond(toJoda(t1), toJoda(t2));
    }

    /** 计算两个日期相差的秒数（自定义格式） */
    public static int betweenSecond(String t1, String t2, String format) {
        return betweenSecond(toJoda(t1, format), toJoda(t2, format));
    }

    /** 计算两个日期相差的秒数（t2 - t1，t2 在前返回负数） */
    public static int betweenSecond(DateTime t1, DateTime t2) {
        return t1 == null || t2 == null ? 0 : Seconds.secondsBetween(t1, t2).getSeconds();
    }

    // ==================== compareTo ====================

    /** 比较两个日期，返回 -1 / 0 / 1 */
    public static int compareTo(LocalDateTime t1, LocalDateTime t2) {
        return compareTo(toJoda(t1), toJoda(t2));
    }

    /** 比较两个日期，返回 -1 / 0 / 1 */
    public static int compareTo(Date t1, Date t2) {
        return compareTo(toJoda(t1), toJoda(t2));
    }

    /** 比较两个日期，返回 -1 / 0 / 1（默认格式 yyyy-MM-dd HH:mm:ss） */
    public static int compareTo(String t1, String t2) {
        return compareTo(toJoda(t1), toJoda(t2));
    }

    /** 比较两个日期，返回 -1 / 0 / 1（自定义格式） */
    public static int compareTo(String t1, String t2, String format) {
        return compareTo(toJoda(t1, format), toJoda(t2, format));
    }

    /** 比较两个日期，返回 -1 / 0 / 1（null 视为最小） */
    public static int compareTo(DateTime t1, DateTime t2) {
        if (t1 == null && t2 == null) {
            return 0;
        }
        if (t1 == null) {
            return -1;
        }
        if (t2 == null) {
            return 1;
        }
        return t1.compareTo(t2);
    }

    // ==================== contains ====================

    /** 判断目标时间是否在 [start, end] 闭区间内 */
    public static boolean contains(LocalDateTime start, LocalDateTime end, LocalDateTime target) {
        return contains(toJoda(start), toJoda(end), toJoda(target));
    }

    /** 判断目标时间是否在 [start, end] 闭区间内 */
    public static boolean contains(Date start, Date end, Date target) {
        return contains(toJoda(start), toJoda(end), toJoda(target));
    }

    /** 判断目标时间是否在 [start, end] 闭区间内（默认格式 yyyy-MM-dd HH:mm:ss） */
    public static boolean contains(String start, String end, String target) {
        return contains(toJoda(start), toJoda(end), toJoda(target));
    }

    /** 判断目标时间是否在 [start, end] 闭区间内（自定义格式） */
    public static boolean contains(String start, String end, String target, String format) {
        return contains(toJoda(start, format), toJoda(end, format), toJoda(target, format));
    }

    /** 判断目标时间是否在 [start, end] 闭区间内 */
    public static boolean contains(DateTime start, DateTime end, DateTime target) {
        if (start == null || end == null || target == null) {
            return false;
        }
        return !target.isBefore(start) && !target.isAfter(end);
    }

    // ==================== isWorkDay ====================

    /** 判断给定日期是否为工作日（周一至周五） */
    public static boolean isWorkDay(LocalDateTime ldt) {
        return isWorkDay(toJoda(ldt));
    }

    /** 判断给定日期是否为工作日（周一至周五） */
    public static boolean isWorkDay(Date date) {
        return isWorkDay(toJoda(date));
    }

    /** 判断给定日期是否为工作日（周一至周五，默认格式 yyyy-MM-dd HH:mm:ss） */
    public static boolean isWorkDay(String date) {
        return isWorkDay(toJoda(date));
    }

    /** 判断给定日期是否为工作日（周一至周五，自定义格式） */
    public static boolean isWorkDay(String date, String format) {
        return isWorkDay(toJoda(date, format));
    }

    /** 判断给定日期是否为工作日（周一至周五） */
    public static boolean isWorkDay(DateTime dt) {
        if (dt == null) {
            return false;
        }
        int week = dt.getDayOfWeek();
        return week != DateTimeConstants.SATURDAY && week != DateTimeConstants.SUNDAY;
    }
}