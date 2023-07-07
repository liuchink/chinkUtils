package com.liuchink.chinkutils.dingtalk.certificate;

import org.junit.Test;

import com.liuchink.chinkutils.dingtalk.identity.ChinkDingTalkIdentityUtils;
import com.liuchink.chinkutils.dingtalk.identity.bean.DingTalkGetUserInfoV2Req;
import com.taobao.api.ApiException;

import lombok.extern.slf4j.Slf4j;

/**
 * @author 刘钢
 * @since 2022/5/6 19:55
 */
@Slf4j
public class ChinkDingTalkIdentityUtilsTest {

    @Test
    public void getUserInfo() throws ApiException {
        DingTalkGetUserInfoV2Req dingTalkGetUserInfoV2Req = new DingTalkGetUserInfoV2Req();
        dingTalkGetUserInfoV2Req.setAccessToken(ChinkDingTalkCertificateUtilsTest.token);
        dingTalkGetUserInfoV2Req.setCode("92fe45d8fa593c3e8d9afe361ae1ddc3");
        ChinkDingTalkIdentityUtils.getUserInfo(dingTalkGetUserInfoV2Req);
    }
}