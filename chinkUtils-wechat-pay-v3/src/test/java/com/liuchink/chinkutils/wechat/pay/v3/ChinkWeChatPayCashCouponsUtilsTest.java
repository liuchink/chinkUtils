package com.liuchink.chinkutils.wechat.pay.v3;

import com.liuchink.chinkutils.wechat.pay.v3.bean.WechatPayV3Resp;
import com.wechat.pay.java.core.Config;
import com.wechat.pay.java.core.RSAPublicKeyConfig;
import com.wechat.pay.java.service.cashcoupons.model.QueryStockRequest;
import com.wechat.pay.java.service.cashcoupons.model.Stock;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;

/**
 * @author liugang
 * @since 2026/7/6 15:48
 */
@Slf4j
public class ChinkWeChatPayCashCouponsUtilsTest {
    String merchantId = "1114786443";
    String privateKeyPath = "c://1114786443_20260706_cert//apiclient_key.pem";
    String publicKeyPath = "c://1114786443_20260706_cert//pub_key.pem";
    String publicKeyId = "PUB_KEY_ID_0111147864432026070600381789000612";
    String merchantSerialNumber = "1FCAC65E8A054482CFE2B4B9AA0C41087024FF42";
    String apiV3Key = "ffYm16gHXFT89YV1ly34w8lQzL9jtRYU";
    Config config = new RSAPublicKeyConfig.Builder().merchantId(merchantId).privateKeyFromPath(privateKeyPath)
        .merchantSerialNumber(merchantSerialNumber).apiV3Key(apiV3Key).publicKeyId(publicKeyId)
        .publicKeyFromPath(publicKeyPath).build();

    @Test
    public void queryStock() {
        QueryStockRequest queryStockRequest = new QueryStockRequest();
        queryStockRequest.setStockId("22947752");
        queryStockRequest.setStockCreatorMchid("1114786443");
        final WechatPayV3Resp<Stock> stockWechatPayV3Resp =
            ChinkWeChatPayCashCouponsUtils.queryStock(config, queryStockRequest);
        log.debug("{}", stockWechatPayV3Resp);
    }
}