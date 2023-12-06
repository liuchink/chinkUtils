package com.liuchink.chinkutils.net;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

import org.junit.Test;

/**
 * @author liugang
 * @since 2023/12/5 10:44
 */
public class ChinkOkHttpUtilsTest {

    @Test
    public void test1() throws NoSuchAlgorithmException, IOException, KeyManagementException {
        System.out.println(ChinkOkHttpUtils.doHttpGet("http://www.baidu.com").getResult().getBody());
        System.out.println("---------------------");
        System.out.println(ChinkOkHttpUtils.doHttpGet("http://www.hao123.com").getResult().getBody());
        System.out.println("---------------------");
        System.out.println(ChinkOkHttpUtils.doHttpGet("http://www.csdn.com").getResult().getBody());
    }
}