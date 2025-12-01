package com.liuchink.chinkutils.string;

import net.sourceforge.pinyin4j.format.exception.BadHanyuPinyinOutputFormatCombination;
import org.junit.Test;

/**
 * @author liugang
 * @since 2025/11/27 16:47
 */
public class ChinkPinYinUtilsTest {

    @Test
    public void test1() throws BadHanyuPinyinOutputFormatCombination {
        System.out.println(ChinkPinYinUtils.toPinyin("张三"));
    }

    @Test
    public void Test2() throws BadHanyuPinyinOutputFormatCombination {
        System.out.println(ChinkPinYinUtils.toPinyin("张三", false));
    }
}