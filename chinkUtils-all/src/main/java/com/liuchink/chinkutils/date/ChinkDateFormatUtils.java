package com.liuchink.chinkutils.date;

import org.joda.time.DateTime;
import org.joda.time.format.DateTimeFormat;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Calendar;
import java.util.Date;

/**
 * 日期工具类
 *
 * @author liuchink
 * @since 2020/12/11 9:56
 */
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

    private static final DateTimeFormatter FMT_DATETIME = DateTimeFormatter.ofPattern(DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
    private static final DateTimeFormatter FMT_DATETIME_MS =
        DateTimeFormatter.ofPattern(DATEFORMAT_YYYY_MM_DD_HH_MM_SS_SSS);
    private static final DateTimeFormatter FMT_DATE = DateTimeFormatter.ofPattern(DATEFORMAT_YYYY_MM_DD);
    private static final DateTimeFormatter FMT_ISO_DATETIME = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
    private static final DateTimeFormatter FMT_ISO_DATE = DateTimeFormatter.ISO_LOCAL_DATE;

    private static final DateTimeFormatter[] DATETIME_PARSERS = {FMT_DATETIME, FMT_DATETIME_MS, FMT_ISO_DATETIME};
    private static final DateTimeFormatter[] DATE_PARSERS = {FMT_DATE, FMT_ISO_DATE};

    private ChinkDateFormatUtils() {}

    public static DateTime toDateTime() {
        return DateTime.now();
    }

    public static DateTime toDateTime(Date date) {
        if (date == null) {
            return null;
        }
        return new DateTime(date);
    }

    public static DateTime toDateTime(Calendar calendar) {
        if (calendar == null) {
            return null;
        }
        return new DateTime(calendar.getTimeInMillis());
    }

    public static DateTime toDateTime(Long epochMilli) {
        if (epochMilli == null) {
            return null;
        }
        return new DateTime(epochMilli);
    }

    public static DateTime toDateTime(Instant instant) {
        if (instant == null) {
            return null;
        }
        return new DateTime(instant.toEpochMilli());
    }

    public static DateTime toDateTime(LocalDateTime localDateTime) {
        if (localDateTime == null) {
            return null;
        }
        return new DateTime(localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
    }

    public static DateTime toDateTime(LocalDate localDate) {
        if (localDate == null) {
            return null;
        }
        return new DateTime(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli());
    }

    public static DateTime toDateTime(ZonedDateTime zonedDateTime) {
        if (zonedDateTime == null) {
            return null;
        }
        return new DateTime(zonedDateTime.toInstant().toEpochMilli());
    }

    public static DateTime toDateTime(OffsetDateTime offsetDateTime) {
        if (offsetDateTime == null) {
            return null;
        }
        return new DateTime(offsetDateTime.toInstant().toEpochMilli());
    }

    public static DateTime toDateTime(String date) {
        if (date == null) {
            return null;
        }
        return toDateTime(parseLocalDateTime(date));
    }

    public static DateTime toDateTime(String date, String dateFormat) {
        if (date == null) {
            return null;
        }
        return DateTime.parse(date, DateTimeFormat.forPattern(dateFormat));
    }

    public static DateTime toDateTime(String date, DateTimeFormatter formatter) {
        if (date == null) {
            return null;
        }
        return toDateTime(LocalDateTime.parse(date, formatter));
    }
    // ==================== toLocalDateTime ====================

    public static LocalDateTime toLocalDateTime() {
        return LocalDateTime.now();
    }

    public static LocalDateTime toLocalDateTime(Date date) {
        if (date == null) {
            return null;
        }
        return LocalDateTime.ofInstant(date.toInstant(), ZoneId.systemDefault());
    }

    public static LocalDateTime toLocalDateTime(Calendar calendar) {
        if (calendar == null) {
            return null;
        }
        return LocalDateTime.ofInstant(calendar.toInstant(), ZoneId.systemDefault());
    }

    public static LocalDateTime toLocalDateTime(Long epochMilli) {
        if (epochMilli == null) {
            return null;
        }
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(epochMilli), ZoneId.systemDefault());
    }

    public static LocalDateTime toLocalDateTime(Instant instant) {
        if (instant == null) {
            return null;
        }
        return LocalDateTime.ofInstant(instant, ZoneId.systemDefault());
    }

    public static LocalDateTime toLocalDateTime(LocalDateTime localDateTime) {
        return localDateTime;
    }

    public static LocalDateTime toLocalDateTime(LocalDate localDate) {
        if (localDate == null) {
            return null;
        }
        return localDate.atStartOfDay();
    }

    public static LocalDateTime toLocalDateTime(ZonedDateTime zonedDateTime) {
        if (zonedDateTime == null) {
            return null;
        }
        return LocalDateTime.ofInstant(zonedDateTime.toInstant(), ZoneId.systemDefault());
    }

    public static LocalDateTime toLocalDateTime(OffsetDateTime offsetDateTime) {
        if (offsetDateTime == null) {
            return null;
        }
        return LocalDateTime.ofInstant(offsetDateTime.toInstant(), ZoneId.systemDefault());
    }

    public static LocalDateTime toLocalDateTime(DateTime dateTime) {
        if (dateTime == null) {
            return null;
        }
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(dateTime.getMillis()), ZoneId.systemDefault());
    }

    public static LocalDateTime toLocalDateTime(String date) {
        if (date == null) {
            return null;
        }
        return parseLocalDateTime(date);
    }

    public static LocalDateTime toLocalDateTime(String date, String dateFormat) {
        if (date == null) {
            return null;
        }
        return toLocalDateTime(toDateTime(date, dateFormat));
    }

    public static LocalDateTime toLocalDateTime(String date, DateTimeFormatter formatter) {
        if (date == null) {
            return null;
        }
        return LocalDateTime.parse(date, formatter);
    }

    private static LocalDateTime parseLocalDateTime(String date) {
        for (DateTimeFormatter fmt : DATETIME_PARSERS) {
            try {
                return LocalDateTime.parse(date, fmt);
            } catch (DateTimeParseException ignored) {
            }
        }
        for (DateTimeFormatter fmt : DATE_PARSERS) {
            try {
                return LocalDate.parse(date, fmt).atStartOfDay();
            } catch (DateTimeParseException ignored) {
            }
        }
        long millis = new DateTime(date).getMillis();
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(millis), ZoneId.systemDefault());
    }
}