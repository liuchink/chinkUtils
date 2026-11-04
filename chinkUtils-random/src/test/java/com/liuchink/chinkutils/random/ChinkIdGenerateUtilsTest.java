package com.liuchink.chinkutils.random;

import cn.hutool.core.convert.Convert;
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
        final String serialCodeByBase62 = ChinkIdGenerateUtils.toSerialCodeByBase62(368987666989686785L, true);
        System.out.println(serialCodeByBase62);
    }

    @Test
    public void test2() {
        final String generateFfCode = ChinkIdGenerateUtils.generateFfCode(368987666989686785L);
        System.out.println(generateFfCode);
    }

    @Test
    public void test3() {
        final String genVerifySaleCode = ChinkIdGenerateUtils.genVerifySaleCode();
        System.out.println(genVerifySaleCode);
    }

    @Test
    public void test4() {
        // phbplfkzfybv
        // phbplfkzfyby
        final String toSerialCodeByConverPosition = Convert.toStr(ChinkIdGenerateUtils
            .toSerialCodeByBase10(ChinkIdGenerateUtils.toSerialCodeByConverPosition(368987666989686785L, 10)));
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