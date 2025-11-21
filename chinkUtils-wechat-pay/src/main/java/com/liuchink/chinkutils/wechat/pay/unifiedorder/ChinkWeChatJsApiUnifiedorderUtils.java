package com.liuchink.chinkutils.wechat.pay.unifiedorder;

import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.RandomUtil;
import com.liuchink.chinkutils.date.ChinkDateValueUtils;
import com.liuchink.chinkutils.net.ChinkOkHttpV2Utils;
import com.liuchink.chinkutils.net.bean.HttpResponse;
import com.liuchink.chinkutils.wechat.common.bean.WeChatConstant;
import com.liuchink.chinkutils.wechat.pay.unifiedorder.bean.WeChatUnifiedorderPrepayId;
import com.liuchink.chinkutils.wechat.pay.unifiedorder.bean.WeChatUnifiedorderReq;
import com.liuchink.chinkutils.wechat.pay.unifiedorder.bean.WeChatUnifiedorderResp;
import com.liuchink.chinkutils.wechat.security.ChinkWeChatSingnatureUtils;
import com.liuchink.chinkutils.xml.ChinkXmlUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.xml.sax.SAXException;

import javax.xml.parsers.ParserConfigurationException;
import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

/**
 * 微信-jsapi-统一下单
 *
 * @author liugang
 * @since 2019/4/16 20:51
 */
@Slf4j
public final class ChinkWeChatJsApiUnifiedorderUtils {
    private static final ChinkOkHttpV2Utils CHINK_OKHTTP_V2_UTILS = new ChinkOkHttpV2Utils();

    private ChinkWeChatJsApiUnifiedorderUtils() {

    }

    /**
     * 统一下单
     *
     * @param weChatUnifiedorderReq weChatUnifiedorderReq
     * @param key key
     * @throws IOException IOException
     * @throws ParserConfigurationException ParserConfigurationException
     * @throws SAXException SAXException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.hcutils.wechat.pay.jsapi.unifiedorder.bean.WeChatUnifiedorderResp
     * @author liugang
     * @since 2020/12/28 9:38
     */
    public static WeChatUnifiedorderResp unifiedorder(WeChatUnifiedorderReq weChatUnifiedorderReq, String key)
        throws ParserConfigurationException, SAXException, IOException, NoSuchAlgorithmException,
        KeyManagementException {

        // 如果客户端程序没有传入 随机字符串，由系统自动添加
        if (StringUtils.isBlank(weChatUnifiedorderReq.getNonceStr())) {
            weChatUnifiedorderReq.setNonceStr(
                Convert.toStr(ChinkDateValueUtils.getTimeStampByMilliSecond()) + RandomUtil.randomString(10));
        }
        // 如果客户端程序没有进行签名，由系统自动进行签名
        if (StringUtils.isBlank(weChatUnifiedorderReq.getSign())) {
            weChatUnifiedorderReq.setSign(ChinkWeChatSingnatureUtils.paySign(weChatUnifiedorderReq, key));
        }
        String unifiedorderXml = ChinkXmlUtils.beanToXml(weChatUnifiedorderReq);
        log.debug("chinkUtils-wechatPay-unifiedorder-req：{}", unifiedorderXml);
        HttpResponse httpResponse =
            CHINK_OKHTTP_V2_UTILS.doHttpPost("https://api.mch.weixin.qq.com/pay/unifiedorder", unifiedorderXml, false);
        log.debug("chinkUtils-wechatPay-unifiedorder-resp：{}", httpResponse.getResult().getBody());
        WeChatUnifiedorderResp weChatUnifiedorderResp =
            ChinkXmlUtils.xmlToBean(httpResponse.getResult().getBody(), WeChatUnifiedorderResp.class);
        if (WeChatConstant.SUCCESS_STRING.equals(weChatUnifiedorderResp.getReturnCode())
            && WeChatConstant.SUCCESS_STRING.equals(weChatUnifiedorderResp.getResultCode())) {
            // JSSKD支付需要的参数
            WeChatUnifiedorderPrepayId weChatUnifiedorderPrepayId = new WeChatUnifiedorderPrepayId();
            weChatUnifiedorderPrepayId.setTimeStamp(String.valueOf(ChinkDateValueUtils.getTimeStampByMilliSecond()));
            weChatUnifiedorderPrepayId.setNonceStr(weChatUnifiedorderResp.getNonceStr());
            weChatUnifiedorderPrepayId.setPackagePrepayId("prepay_id=" + weChatUnifiedorderResp.getPrepayId());
            weChatUnifiedorderPrepayId.setSignType("MD5");
            String paySign = ChinkWeChatSingnatureUtils.jsApiPayJsSdkSign(weChatUnifiedorderReq.getAppId(),
                weChatUnifiedorderPrepayId.getTimeStamp(), weChatUnifiedorderPrepayId.getNonceStr(),
                weChatUnifiedorderResp.getPrepayId(), key);
            weChatUnifiedorderPrepayId.setPaySign(paySign);
            weChatUnifiedorderResp.setWeChatUnifiedorderPrepayId(weChatUnifiedorderPrepayId);
        }
        return weChatUnifiedorderResp;
    }
}
