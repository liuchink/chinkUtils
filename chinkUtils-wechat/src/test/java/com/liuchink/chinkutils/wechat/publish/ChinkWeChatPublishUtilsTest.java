package com.liuchink.chinkutils.wechat.publish;

import com.liuchink.chinkutils.wechat.publish.bean.WeChatPublishBatchGeReq;
import com.liuchink.chinkutils.wechat.publish.bean.WeChatPublishBatchGeResp;
import com.liuchink.chinkutils.wechat.security.ChinkWeChatAccessTokenUtilsTest;
import junit.framework.TestCase;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

/**
 * @author liugang
 * @since 2024/12/27 20:14
 */
@Slf4j
public class ChinkWeChatPublishUtilsTest extends TestCase {

    @Test
    public void test1() throws NoSuchAlgorithmException, IOException, KeyManagementException, IllegalAccessException,
        InstantiationException {
        WeChatPublishBatchGeReq weChatPublishBatchGeReq = new WeChatPublishBatchGeReq();
        weChatPublishBatchGeReq.setOffset(0);
        weChatPublishBatchGeReq.setCount(20);
        final WeChatPublishBatchGeResp weChatPublishBatchGeResp =
            ChinkWeChatPublishUtils.batchget(ChinkWeChatAccessTokenUtilsTest.accessToken, weChatPublishBatchGeReq);
        log.info("weChatPublishBatchGeResp: {}", weChatPublishBatchGeResp);
    }
}