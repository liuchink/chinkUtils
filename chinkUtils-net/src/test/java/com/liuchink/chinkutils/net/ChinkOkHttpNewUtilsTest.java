package com.liuchink.chinkutils.net;

import java.io.IOException;
import java.net.UnknownHostException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

import org.junit.Test;

import com.liuchink.chinkutils.net.bean.HttpResponse;

import lombok.extern.slf4j.Slf4j;
import okhttp3.OkHttpClient;

/**
 * @author liugang
 * @since 2023/12/13 9:19
 */
@Slf4j
public class ChinkOkHttpNewUtilsTest {

    @Test
    public void test1() throws NoSuchAlgorithmException, KeyManagementException, IOException {
        ChinkOkHttpV2Utils chinkOkHttpV2Utils = new ChinkOkHttpV2Utils();
        try {
            final HttpResponse httpResponse1 = chinkOkHttpV2Utils.doHttpGet("http://www.baidu.com", false);
            log.info("{}", httpResponse1.getResult().getBodyByte().length);
            log.info("{}", httpResponse1.getResult().getBody());

        } catch (Exception exception) {
            log.error("{}", exception.getMessage(), exception);
        }
    }

    @Test
    public void test2() throws UnknownHostException, NoSuchAlgorithmException, KeyManagementException {
        ChinkOkHttpV2Utils chinkOkHttpV2Utils = new ChinkOkHttpV2Utils();
        for (int i = 0; i < 5; i++) {
            final OkHttpClient okHttpClient = chinkOkHttpV2Utils.getOkHttpClient();
            log.error("okHttpClient->{}", okHttpClient);
        }
    }

}