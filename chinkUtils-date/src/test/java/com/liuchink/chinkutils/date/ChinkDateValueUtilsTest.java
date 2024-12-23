package com.liuchink.chinkutils.date;

import lombok.extern.slf4j.Slf4j;
import org.joda.time.DateTime;
import org.junit.Test;

/**
 * @author liugang
 * @since 2024/9/25 8:41
 */
@Slf4j
public class ChinkDateValueUtilsTest {

    @Test
    public void test1() {
        final DateTime startDayOfQuarter = ChinkDateValueUtils.getStartDayOfQuarter();
        log.info("startDayOfQuarter: {}", startDayOfQuarter.toString(ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD));
    }

    @Test
    public void test2() {
        final DateTime endDayOfQuarter = ChinkDateValueUtils.getEndDayOfQuarter(
            ChinkDateOperationUtils.addDays(ChinkDateValueUtils.getStartDayOfYear().toDate(), 1).toDate());
        log.info("endDayOfQuarter: {}", endDayOfQuarter.toString(ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD));
    }
}