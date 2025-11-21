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
    private static final String URL = "http://10.64.1.45:7101/v1";
    private static final String API_KEY = "app-gPmfjtEDn861hAopm1jdR1jg";

    @Test
    public void uploadFile() throws IOException, NoSuchAlgorithmException, KeyManagementException {
        FileUploadReq fileUploadReq = new FileUploadReq();
        File file = new File("E:\\迅雷下载\\log.mp3");
        fileUploadReq.setFile(file);
        fileUploadReq.setUser("12345");
        final FileUploadResp fileUploadResp = ChinkDifyUtils.uploadFile(URL + "/files/upload", API_KEY, fileUploadReq);
        log.info("fileUploadResp: {}", fileUploadResp);
    }

    @Test
    public void filePreview() throws IOException, NoSuchAlgorithmException, KeyManagementException {
        ChinkDifyUtils.filePreview(URL + "/files/4a658638-f0f2-483e-a90a-c3706530ffa9/preview", API_KEY);
    }

    @Test
    public void stopMessage() throws IOException, NoSuchAlgorithmException, KeyManagementException {
        StopMessageReq stopMessageReq = new StopMessageReq();
        stopMessageReq.setUser("12345");
        final StopMessageResp stopMessageResp = ChinkDifyUtils
            .stopMessage(URL + "/chat-messages/4a658638-f0f2-483e-a90a-c3706530ffa9/stop", API_KEY, stopMessageReq);
        log.info("stopMessageResp: {}", stopMessageResp);
        StopMessageReq stopMessageReq1 = new StopMessageReq();
        stopMessageReq1.setUser("12345");
        final StopMessageResp stopMessageResp1 = ChinkDifyUtils
                .stopMessage(URL + "/chat-messages/4a658638-f0f2-483e-a90a-c3706530ffa9/stop", API_KEY, stopMessageReq1);
        log.info("stopMessageResp: {}", stopMessageResp1);
    }

}