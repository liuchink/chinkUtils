package com.liuchink.chinkutils.date;

import org.joda.time.DateTime;
import org.joda.time.format.DateTimeFormat;
import org.joda.time.format.DateTimeFormatter;
import org.junit.Test;

import lombok.extern.slf4j.Slf4j;

import java.time.LocalDateTime;

/**
 * @author liugang
 * @since 2024/11/22 14:22
 */
@Slf4j
public class ChinkDateFormatUtilsTest {
    @Test
    public void test1() {
        DateTimeFormatter formatter = DateTimeFormat.forPattern(ChinkDateFormatUtils.DATEFORMAT_YYYYMMDDHHMMSS);
        final DateTime dateTime = DateTime.parse("20141030133525", formatter);
        log.info("{}", dateTime.toDate());
    }

    @Test
    public void test2() {
        String str = "2025-06-04 12:00:00";
        System.out.println(ChinkDateFormatUtils.toDateTime(str).toDate());
    }

    @Test
    public void test3() {
        System.out.println(ChinkDateFormatUtils.toLocalDateTime(new DateTime()));
    }

    @Test
    public void test4() {
        System.out.println(ChinkDateFormatUtils.toDateTime(LocalDateTime.now()).plusDays(1)
            .toString(ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS));
    }

    @Test
    public void test5() {
        System.out.println(ChinkDateOperationUtils.addDays(ChinkDateFormatUtils.toDate(LocalDateTime.now()), 1)
            .toString(ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS));
    }

    @Test
    public void test6() {
        String str = "2025-06-04 12:00:00";
        // String str = "2026-01-15T13:45:30";
        System.out.println(
            ChinkDateFormatUtils.toLocalDateTime(str, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS).format(
                java.time.format.DateTimeFormatter.ofPattern(ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS)));
    }

    @Test
    public void test7() {
        long str = System.currentTimeMillis();
        // String str = "2026-01-15T13:45:30";
        System.out.println(ChinkDateFormatUtils.toDateTime(str).toString(ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS));
    }
}