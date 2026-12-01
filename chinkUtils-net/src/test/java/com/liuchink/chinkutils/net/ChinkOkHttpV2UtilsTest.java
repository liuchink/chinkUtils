package com.liuchink.chinkutils.net;

import com.google.common.collect.Maps;
import com.liuchink.chinkutils.net.bean.HttpResponse;
import com.liuchink.chinkutils.net.bean.Timeout;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;

import java.io.File;
import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;

/**
 * @author liugang
 * @since 2025/11/11 8:58
 */
@Slf4j
public class ChinkOkHttpV2UtilsTest {
    @Test
    public void test1() throws Exception {
        ChinkOkHttpV2Utils chinkOkHttpV2Utils = new ChinkOkHttpV2Utils();
        String url = "http://10.64.1.45:7101/v1/files/upload";
        File file = new File("E:\\迅雷下载\\log.mp3");
        Map<String, String> headMap = Maps.newHashMap();
        headMap.put("Authorization", "Bearer app-gPmfjtEDn861hAopm1jdR1jg");
        final HttpResponse httpResponse = chinkOkHttpV2Utils.uploadFile(url, file, "file", null, headMap, false);
        Timeout.Scene scene = Timeout.Scene.valueOf("API");
        chinkOkHttpV2Utils.doHttpPost("ur", false, Timeout.of(scene));
        chinkOkHttpV2Utils.doHttpPost("ur", false, Timeout.API);
        log.info("httpResponse: {}", httpResponse.getResult().getBody());
    }

    @Test
    public void test2() throws IOException, NoSuchAlgorithmException, KeyManagementException {
        ChinkOkHttpV2Utils chinkOkHttpV2Utils1 = new ChinkOkHttpV2Utils();
        log.info("chinkOkHttpV2Utils1:{}", chinkOkHttpV2Utils1.getOkHttpClient());
        log.info("chinkOkHttpV2Utils1:{}", chinkOkHttpV2Utils1.getOkHttpClient().callTimeoutMillis());
        ChinkOkHttpV2Utils chinkOkHttpV2Utils2 = new ChinkOkHttpV2Utils(60000, 10000, 10000, null);
        log.info("chinkOkHttpV2Utils2:{}", chinkOkHttpV2Utils2.getOkHttpClient());
        log.info("chinkOkHttpV2Utils2:{}", chinkOkHttpV2Utils2.getOkHttpClient().callTimeoutMillis());
    }

    @Test
    public void test3() throws IOException, NoSuchAlgorithmException, KeyManagementException {
        ChinkOkHttpV2Utils chinkOkHttpV2Utils1 = new ChinkOkHttpV2Utils();
        for (int i = 0; i < 10; i++) {
            log.info("chinkOkHttpV2Utils1:{}", chinkOkHttpV2Utils1.getOkHttpClient());
        }
    }

    @Test
    public void test4() throws Exception {
        ChinkOkHttpV2Utils chinkOkHttpV2Utils = new ChinkOkHttpV2Utils();
        String url = "http://www.baidu.com";
        final HttpResponse httpResponse = chinkOkHttpV2Utils.doHttpGet(url, false);
        log.info("httpResponse: {}", httpResponse.getResult().getBody());
    }
}
