package com.liuchink.chinkutils.json;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.junit.Test;

import com.alibaba.fastjson2.filter.SimplePropertyPreFilter;

import lombok.Data;
import lombok.extern.slf4j.Slf4j;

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
        log.info("{}", ChinkFastJson2Utils.toJsonStringByNoNull(my));
    }

    @Test
    public void test3() {
        My my = new My();
        SimplePropertyPreFilter filter = new SimplePropertyPreFilter();
        filter.getExcludes().add("a");
        log.info("{}", ChinkFastJson2Utils.toJsonStringByFilter(my, filter));
    }

    @Test
    public void test4() {
        My my = new My();
        my.setC(new Date());
        SimplePropertyPreFilter filter = new SimplePropertyPreFilter();
        filter.getExcludes().add("a");
        log.info("{}", ChinkFastJson2Utils.toJsonStringByFilterByNoNull(my, filter));
    }

    @Data
    class My {
        private String a;
        private Integer b;
        private Date c;
        private Boolean d;
        private Map<String, String> e;
        private List<String> f;
    }
}