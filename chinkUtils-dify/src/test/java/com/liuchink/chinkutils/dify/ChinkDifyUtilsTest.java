package com.liuchink.chinkutils.dify;

import com.liuchink.chinkutils.dify.bean.FileUploadReq;
import com.liuchink.chinkutils.dify.bean.FileUploadResp;
import com.liuchink.chinkutils.dify.bean.StopMessageReq;
import com.liuchink.chinkutils.dify.bean.StopMessageResp;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;

import java.io.File;
import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

/**
 * @author liugang
 * @since 2025/11/12 13:02
 */
@Slf4j
public class ChinkDifyUtilsTest {
    private final static String url = "http://10.64.1.45:7101/v1";
    private final static String apiKey = "app-gPmfjtEDn861hAopm1jdR1jg";

    @Test
    public void uploadFile() throws IOException, NoSuchAlgorithmException, KeyManagementException {
        FileUploadReq fileUploadReq = new FileUploadReq();
        File file = new File("E:\\迅雷下载\\log.mp3");
        fileUploadReq.setFile(file);
        fileUploadReq.setUser("12345");
        final FileUploadResp fileUploadResp = ChinkDifyUtils.uploadFile(url + "/files/upload", apiKey, fileUploadReq);
        log.info("fileUploadResp: {}", fileUploadResp);
    }

    @Test
    public void filePreview() throws IOException, NoSuchAlgorithmException, KeyManagementException {
        ChinkDifyUtils.filePreview(url + "/files/4a658638-f0f2-483e-a90a-c3706530ffa9/preview", apiKey);
    }

    @Test
    public void stopMessage() throws IOException, NoSuchAlgorithmException, KeyManagementException {
        StopMessageReq stopMessageReq = new StopMessageReq();
        stopMessageReq.setUser("12345");
        final StopMessageResp stopMessageResp = ChinkDifyUtils
            .stopMessage(url + "/chat-messages/4a658638-f0f2-483e-a90a-c3706530ffa9/stop", apiKey, stopMessageReq);
        log.info("stopMessageResp: {}", stopMessageResp);
    }

}