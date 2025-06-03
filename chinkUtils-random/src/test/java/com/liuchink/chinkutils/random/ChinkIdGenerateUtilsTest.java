package com.liuchink.chinkutils.random;

import org.junit.Test;

import lombok.extern.slf4j.Slf4j;

/**
 * @author liugang
 * @since 2023/2/7 13:13
 */
@Slf4j
public class ChinkIdGenerateUtilsTest {

    @Test
    public void test1() {
        final String serialCodeByBase62 = ChinkIdGenerateUtils.toSerialCodeByBase62(51501485457670144L, true);
        System.out.println(serialCodeByBase62);
    }

    @Test
    public void test2() {
        final String generateFfCode = ChinkIdGenerateUtils.generateFfCode(51501485457670144L);
        System.out.println(generateFfCode);
    }

    @Test
    public void test3() {
        final String genVerifySaleCode = ChinkIdGenerateUtils.genVerifySaleCode();
        System.out.println(genVerifySaleCode);
    }

    @Test
    public void test4() {
        //phbplfkzfybv
        //phbplfkzfyby
        final String toSerialCodeByConverPosition = ChinkIdGenerateUtils.toSerialCodeByConverPosition(707469675887788035L, 8);
        System.out.println(toSerialCodeByConverPosition);
    }
    @Test
    public void test5() throws InterruptedException {
        System.out.println(ChinkIdGenerateUtils.mixtureOrderId());
    }
    @Test
    public void test6() throws InterruptedException {
        System.out.println(ChinkIdGenerateUtils.mixtureOrderId());
    }
}