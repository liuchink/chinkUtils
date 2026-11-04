package com.liuchink.chinkutils.date;

import org.junit.Test;

/**
 * @author liugang
 * @since 2023/2/20 16:41
 */
public class ChinkSolarTermUtilsTest {

    @Test
    public void test1() {
        final String soralTerm = ChinkSolarTermUtils.getSolarTerm(2023, 3, 7);
        System.out.println(soralTerm);
    }

    @Test
    public void test2() {
        final String soralTerm = ChinkSolarTermUtils.getSolarTerm("2024-02-20");
        System.out.println(soralTerm);
    }

    @Test
    public void testGetSoralTerm1() {}
}