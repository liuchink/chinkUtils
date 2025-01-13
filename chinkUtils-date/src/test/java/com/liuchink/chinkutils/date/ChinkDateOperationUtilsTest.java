package com.liuchink.chinkutils.date;

import lombok.extern.slf4j.Slf4j;
import org.junit.Test;

import java.util.Date;

import static org.junit.Assert.*;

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
}