package com.liuchink.chinkutils.json;

import junit.framework.TestCase;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

/**
 * @author liugang
 * @since 2022/1/29 13:11
 */
@Slf4j
public class ChinkFastJsonUtilsTest extends TestCase {

    public void test1() {
        log.info("abc,{}", ChinkFastJson2Utils.toJsonString(new My()));
    }

    @Data
    class My {
        private String a;
        private Integer b;
    }

}