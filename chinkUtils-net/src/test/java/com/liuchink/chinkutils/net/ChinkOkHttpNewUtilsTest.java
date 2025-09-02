package com.liuchink.chinkutils.net;

import com.alibaba.fastjson.JSON;
import com.liuchink.chinkutils.net.bean.HttpResponse;
import lombok.extern.slf4j.Slf4j;
import okhttp3.OkHttpClient;
import org.apache.http.HttpHeaders;
import org.junit.Test;

import java.io.IOException;
import java.net.UnknownHostException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Map;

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
            log.error("chinkOkHttpV2Utils->{}", okHttpClient);
            log.error("okHttpClient.connectTimeoutMillis();->{}", okHttpClient.connectTimeoutMillis());
        }
        ChinkOkHttpV2Utils chinkOkHttpV2Utils1 = new ChinkOkHttpV2Utils(50000, 50000, null);
        for (int i = 0; i < 5; i++) {
            final OkHttpClient okHttpClient = chinkOkHttpV2Utils1.getOkHttpClient();
            log.error("chinkOkHttpV2Utils1->{}", okHttpClient);
            log.error("okHttpClient.connectTimeoutMillis();->{}", okHttpClient.connectTimeoutMillis());
        }
    }

    @Test
    public void test3() throws IOException, NoSuchAlgorithmException, KeyManagementException {
        ChinkOkHttpV2Utils chinkOkHttpV2Utils = new ChinkOkHttpV2Utils();
        Map<String, Object> map = new HashMap<>();
        map.put("user", "abc-123");
        Map<String, String> head = new HashMap<>();
        head.put(HttpHeaders.AUTHORIZATION, "Bearer app-gPmfjtEDn861hAopm1jdR1jg");
        final HttpResponse httpResponse = chinkOkHttpV2Utils.doHttpDelete(
            "http://10.64.1.45:7101/v1/conversations/0db9932c-cf11-409e-a77a-0c23ed972b66", JSON.toJSONString(map),
            head, false);
        log.info("{}", httpResponse.getResult().getBody());
    }

}