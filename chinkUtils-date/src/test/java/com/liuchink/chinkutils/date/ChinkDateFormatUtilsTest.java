package com.liuchink.chinkutils.date;

import org.joda.time.DateTime;
import org.joda.time.format.DateTimeFormat;
import org.joda.time.format.DateTimeFormatter;
import org.junit.Test;

import lombok.extern.slf4j.Slf4j;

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
}