package com.liuchink.chinkutils.wechat.pay.v3;

import com.liuchink.chinkutils.wechat.pay.v3.bean.WechatPayV3Resp;
import com.wechat.pay.java.core.Config;
import com.wechat.pay.java.core.RSAAutoCertificateConfig;
import com.wechat.pay.java.service.refund.model.QueryByOutRefundNoRequest;
import com.wechat.pay.java.service.refund.model.Refund;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * @author liugang
 * @since 2025/5/28 14:32
 */
@Slf4j
public class ChinkWechatPayRefundV3UtilsTest {
    String appId = "wxee63086ac09175f2";
    String merchantId = "1409779902";
    String keyPath = "c://apiclient_key.pem";
    String merchantSerialNumber = "2FAD41A0A5EA472F6E9A2DF510DA7F4BAA23DD53";
    String apiV3Key = "my888888888888888888888888888888";
    Config config = new RSAAutoCertificateConfig.Builder().merchantId(merchantId).privateKeyFromPath(keyPath)
            .merchantSerialNumber(merchantSerialNumber).apiV3Key(apiV3Key).build();
    @Test
    public void queryByOutRefundNo() {
        ChinkWechatPayRefundV3Utils chinkWechatPayRefundV3Utils = new ChinkWechatPayRefundV3Utils();
        QueryByOutRefundNoRequest queryByOutRefundNoRequest = new QueryByOutRefundNoRequest();
        queryByOutRefundNoRequest.setOutRefundNo("33688314735386629");
        final WechatPayV3Resp<Refund> refundWechatPayV3Resp = chinkWechatPayRefundV3Utils.queryByOutRefundNo(config, queryByOutRefundNoRequest);
        log.info("refundWechatPayV3Resp:{}", refundWechatPayV3Resp);
    }
}