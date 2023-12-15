package com.liuchink.chinkutils.net;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

import org.junit.Test;

import lombok.extern.slf4j.Slf4j;

/**
 * @author liugang
 * @since 2023/12/5 10:44
 */
@Slf4j
public class ChinkOkHttpUtilsTest {

    @Test
    public void test1() throws NoSuchAlgorithmException, IOException, KeyManagementException {
        try {
            System.out
                .println(ChinkOkHttpUtils.doHttpGet("http://192.168.1.1:8080/abc", null, 10000).getResult().getBody());
        } catch (Exception exception) {
            log.info("10000");
        }

        try {
            System.out
                .println(ChinkOkHttpUtils.doHttpGet("http://192.168.1.1:8080/abc", null, 1000).getResult().getBody());
        } catch (Exception exception) {
            log.info("1000");
        }
        try {
            System.out
                .println(ChinkOkHttpUtils.doHttpGet("http://192.168.1.1:8080/abc", null, 1000).getResult().getBody());
        } catch (Exception exception) {
            log.info("1000");
        }
        try {
            System.out
                .println(ChinkOkHttpUtils.doHttpGet("http://192.168.1.1:8080/abc", null, 5000).getResult().getBody());
        } catch (Exception exception) {
            log.info("1000");
        }
    }
}