package com.liuchink.chinkutils.json;

import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;

import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * @author liugang
 * @since 2023/7/24 14:40
 */
@Slf4j
public class ChinkFastJson2UtilsTest {

    @Test
    public void test1() {
        My my = new My();
        log.info("{}", ChinkFastJson2Utils.toJsonString(my));
    }
    @Test
    public void test2() {
        My my = new My();
        my.setA("12");
        log.info("{}", ChinkFastJson2Utils.toJsonStringByNoNull(my));
    }
    @Data
    class My {
        private String a;
        private Integer b;
        private Date c = new Date();
        private Boolean d;
        private Map<String, String> e;
        private List<String> f;
        private My1 my1;
    }

    @Data
    class My1 {
        private String a1;
    }
}