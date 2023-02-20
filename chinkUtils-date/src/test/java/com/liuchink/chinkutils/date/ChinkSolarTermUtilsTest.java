package com.liuchink.chinkutils.date;

import org.junit.Test;

import static org.junit.Assert.*;

/**
 * @author liugang
 * @since 2023/2/20 16:41
 */
public class ChinkSolarTermUtilsTest {

    @Test
    public void getSoralTerm() {
        final String soralTerm = ChinkSolarTermUtils.getSoralTerm(2023, 3, 6);
        System.out.println(soralTerm);
    }

    @Test
    public void testGetSoralTerm() {
    }
}