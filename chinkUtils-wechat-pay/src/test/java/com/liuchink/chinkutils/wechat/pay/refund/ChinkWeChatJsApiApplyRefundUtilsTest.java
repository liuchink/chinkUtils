package com.liuchink.chinkutils.wechat.pay.refund;

import com.liuchink.chinkutils.wechat.pay.refund.bean.WeChatApplyRefund;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;

/**
 * @author liugang
 * @since 2024/11/22 11:09
 */
@Slf4j
public class ChinkWeChatJsApiApplyRefundUtilsTest {

    @Test
    public void applyRefund() throws Exception {
        WeChatApplyRefund weChatApplyRefund = new WeChatApplyRefund();
        String credentialPath = "E:\\我的文件夹\\工作资料\\卓创科技\\西克\\041 商户\\apiclient_cert.p12";
        String key = "a851e2fbb301d779e2f3422b6fef82b2";
        String mchId = "1566128041";
        ChinkWeChatJsApiApplyRefundUtils.applyRefund(weChatApplyRefund, credentialPath, key, mchId);
    }
}