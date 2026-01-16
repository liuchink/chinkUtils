package com.liuchink.chinkutils.date;

import lombok.extern.slf4j.Slf4j;
import org.junit.Test;

import java.time.LocalDateTime;
import java.util.Date;

/**
 * @author liugang
 * @since 2025/1/13 13:18
 */
@Slf4j
public class ChinkDateOperationUtilsTest {

    @Test
    public void test1() {
        final int i = ChinkDateOperationUtils
            .betweenMinute(ChinkDateOperationUtils.subtractionMinutes(new Date(), 30).toDate(), new Date());
        log.info("i = {}", i);
    }
    @Test
    public void test2() {
        System.out.println(ChinkDateOperationUtils.isAfter(LocalDateTime.now().plusDays(1), LocalDateTime.now()));;
    }
}