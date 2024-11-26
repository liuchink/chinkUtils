package com.liuchink.chinkutils.wechat.pay.callback;

import com.liuchink.chinkutils.wechat.pay.callback.bean.WeChatPayCallBackResp;
import lombok.extern.slf4j.Slf4j;
import org.dom4j.DocumentException;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * @author liugang
 * @since 2024/11/20 15:38
 */
@Slf4j
public class ChinkWeChatJsApiPayCallBackUtilsTest {

    @Test
    public void resultParse() {
        String xml =
            "<xml>\n" + "  <appid><![CDATA[wx2421b1c4370ec43b]]></appid>\n" + "  <attach><![CDATA[支付测试]]></attach>\n"
                + "  <bank_type><![CDATA[CFT]]></bank_type>\n" + "  <fee_type><![CDATA[CNY]]></fee_type>\n"
                + "  <is_subscribe><![CDATA[N]]></is_subscribe>\n" + "  <mch_id><![CDATA[10000100]]></mch_id>\n"
                + "  <nonce_str><![CDATA[5d2b6c2a8db53831f7eda20af46e531c]]></nonce_str>\n"
                + "  <openid><![CDATA[oUpF8uMEb4qRXf22hE3X68TekukE]]></openid>\n"
                + "  <out_trade_no><![CDATA[1409811653]]></out_trade_no>\n"
                + "  <result_code><![CDATA[SUCCESS]]></result_code>\n"
                + "  <return_code><![CDATA[SUCCESS]]></return_code>\n"
                + "  <sign><![CDATA[B552ED6B279343CB493C5DD0D78AB241]]></sign>\n"
                + "  <time_end><![CDATA[20140903131540]]></time_end>\n" + "  <total_fee>1</total_fee>\n"
                + "  <coupon_fee_0><![CDATA[10]]></coupon_fee_0>\n" + "  <coupon_count><![CDATA[1]]></coupon_count>\n"
                + "  <coupon_type_0><![CDATA[CASH]]></coupon_type_0>\n"
                + "  <coupon_id_0><![CDATA[10000]]></coupon_id_0>\n" + "  <trade_type><![CDATA[JSAPI]]></trade_type>\n"
                + "  <transaction_id><![CDATA[1004400740201409030005092168]]></transaction_id>\n" + "</xml>";
        try {
            final WeChatPayCallBackResp weChatPayCallBackResp = ChinkWeChatJsApiPayCallBackUtils.resultParse(xml);
            log.info("weChatPayCallBackResp->{}", weChatPayCallBackResp);
        } catch (DocumentException e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    public void resultSuccess() {
        final String ok = ChinkWeChatJsApiPayCallBackUtils.resultSuccess();
        log.info("ok->{}", ok);
    }
}