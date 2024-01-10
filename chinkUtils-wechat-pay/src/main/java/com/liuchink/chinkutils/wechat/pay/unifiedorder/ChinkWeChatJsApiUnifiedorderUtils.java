package com.liuchink.chinkutils.wechat.pay.unifiedorder;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

import javax.xml.parsers.ParserConfigurationException;

import org.apache.commons.lang3.StringUtils;
import org.xml.sax.SAXException;

import com.liuchink.chinkutils.date.ChinkDateValueUtils;
import com.liuchink.chinkutils.net.ChinkOkHttpV2Utils;
import com.liuchink.chinkutils.net.bean.HttpResponse;
import com.liuchink.chinkutils.wechat.common.bean.WeChatConstant;
import com.liuchink.chinkutils.wechat.pay.unifiedorder.bean.WeChatUnifiedorder;
import com.liuchink.chinkutils.wechat.pay.unifiedorder.bean.WeChatUnifiedorderPrepayId;
import com.liuchink.chinkutils.wechat.pay.unifiedorder.bean.WeChatUnifiedorderResult;
import com.liuchink.chinkutils.wechat.security.ChinkWeChatSingnatureUtils;
import com.liuchink.chinkutils.xml.ChinkXmlUtils;

import lombok.extern.slf4j.Slf4j;

/**
 * 微信-jsapi-统一下单
 *
 * @author liugang
 * @since 2019/4/16 20:51
 */
@Slf4j
public final class ChinkWeChatJsApiUnifiedorderUtils {

    private ChinkWeChatJsApiUnifiedorderUtils() {

    }

    /**
     * 统一下单
     *
     * @param weChatUnifiedorder weChatUnifiedorder
     * @param key key
     * @throws IOException IOException
     * @throws ParserConfigurationException ParserConfigurationException
     * @throws SAXException SAXException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.hcutils.wechat.pay.jsapi.unifiedorder.bean.WeChatUnifiedorderResult
     * @author liugang
     * @since 2020/12/28 9:38
     */
    public static WeChatUnifiedorderResult unifiedorder(WeChatUnifiedorder weChatUnifiedorder, String key)
        throws ParserConfigurationException, SAXException, IOException, NoSuchAlgorithmException,
        KeyManagementException {

        // 如果客户端程序没有传入 随机字符串，由系统自动添加
        if (StringUtils.isBlank(weChatUnifiedorder.getNonceStr())) {
            weChatUnifiedorder.setNonceStr(String.valueOf(ChinkDateValueUtils.getTimeStampByMilliSecond()));
        }
        // 如果客户端程序没有进行签名，由系统自动进行签名
        if (StringUtils.isBlank(weChatUnifiedorder.getSign())) {
            weChatUnifiedorder.setSign(ChinkWeChatSingnatureUtils.paySign(weChatUnifiedorder, key));
        }
        String unifiedorderXml = ChinkXmlUtils.beanToXml(weChatUnifiedorder);
        log.debug("<chink工具包-微信支付模块-统一下单>：请求内容：" + unifiedorderXml);
        ChinkOkHttpV2Utils chinkOkHttpV2Utils = new ChinkOkHttpV2Utils();
        HttpResponse httpResponse =
            chinkOkHttpV2Utils.doHttpPost("https://api.mch.weixin.qq.com/pay/unifiedorder", unifiedorderXml);
        log.debug("<chink工具包-微信支付模块-统一下单>：应答内容：：" + httpResponse.getResult().getBody());
        WeChatUnifiedorderResult weChatUnifiedorderResult =
            ChinkXmlUtils.xmlToBean(httpResponse.getResult().getBody(), WeChatUnifiedorderResult.class);
        if (WeChatConstant.SUCCESS_STRING.equals(weChatUnifiedorderResult.getReturnCode())
            && WeChatConstant.SUCCESS_STRING.equals(weChatUnifiedorderResult.getResultCode())) {
            // JSSKD支付需要的参数
            WeChatUnifiedorderPrepayId weChatUnifiedorderPrepayId = new WeChatUnifiedorderPrepayId();
            weChatUnifiedorderPrepayId.setTimeStamp(String.valueOf(ChinkDateValueUtils.getTimeStampByMilliSecond()));
            weChatUnifiedorderPrepayId.setNonceStr(weChatUnifiedorderResult.getNonceStr());
            weChatUnifiedorderPrepayId.setPackagePrepayId("prepay_id=" + weChatUnifiedorderResult.getPrepayId());
            weChatUnifiedorderPrepayId.setSignType("MD5");
            String paySign = ChinkWeChatSingnatureUtils.jsApiPayJsSdkSign(weChatUnifiedorder.getAppId(),
                weChatUnifiedorderPrepayId.getTimeStamp(), weChatUnifiedorderPrepayId.getNonceStr(),
                weChatUnifiedorderResult.getPrepayId(), key);
            weChatUnifiedorderPrepayId.setPaySign(paySign);
            weChatUnifiedorderResult.setWeChatUnifiedorderPrepayId(weChatUnifiedorderPrepayId);
        }
        return weChatUnifiedorderResult;
    }
}
