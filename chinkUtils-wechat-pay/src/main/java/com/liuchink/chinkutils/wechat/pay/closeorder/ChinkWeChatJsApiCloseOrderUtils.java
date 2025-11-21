package com.liuchink.chinkutils.wechat.pay.closeorder;

import com.liuchink.chinkutils.date.ChinkDateValueUtils;
import com.liuchink.chinkutils.net.ChinkOkHttpV2Utils;
import com.liuchink.chinkutils.net.bean.HttpResponse;
import com.liuchink.chinkutils.wechat.pay.closeorder.bean.WeChatCloseOrder;
import com.liuchink.chinkutils.wechat.pay.closeorder.bean.WeChatCloseOrderResp;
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
 * 微信支付-关闭订单工具类
 *
 * @author liugang
 * @since 2020/12/28 9:43 2019/4/17 9:02
 */
@Slf4j
public final class ChinkWeChatJsApiCloseOrderUtils {
    private static final ChinkOkHttpV2Utils CHINK_OKHTTP_V2_UTILS = new ChinkOkHttpV2Utils();

    private ChinkWeChatJsApiCloseOrderUtils() {}

    /**
     * 关闭订单
     *
     * @param weChatCloseOrder weChatCloseOrder
     * @param key key
     * @throws IOException IOException
     * @throws ParserConfigurationException ParserConfigurationException
     * @throws SAXException SAXException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.hcutils.wechat.pay.jsapi.closeorder.bean.WeChatCloseOrderResp
     * @author liugang
     * @since 2020/12/28 9:43
     */
    public static WeChatCloseOrderResp closeOrder(WeChatCloseOrder weChatCloseOrder, String key) throws IOException,
        ParserConfigurationException, SAXException, NoSuchAlgorithmException, KeyManagementException {
        // 如果客户端程序没有传入 随机字符串，由系统自动添加
        if (StringUtils.isBlank(weChatCloseOrder.getNonceStr())) {
            weChatCloseOrder.setNonceStr(String.valueOf(ChinkDateValueUtils.getTimeStampByMilliSecond()));
        }
        // 如果客户端程序没有进行签名，由系统自动进行签名
        if (StringUtils.isBlank(weChatCloseOrder.getSign())) {
            weChatCloseOrder.setSign(ChinkWeChatSingnatureUtils.paySign(weChatCloseOrder, key));
        }
        String closeOrderXml = ChinkXmlUtils.beanToXml(weChatCloseOrder);
        log.debug("chinkUtils-wechatPay-closeOrder-resp：{}", closeOrderXml);
        // 发起请求
        HttpResponse httpResponse =
            CHINK_OKHTTP_V2_UTILS.doHttpPost("https://api.mch.weixin.qq.com/pay/closeorder", closeOrderXml, false);
        log.debug("chinkUtils-wechatPay-closeOrder-resp：" + httpResponse.getResult().getBody());
        return ChinkXmlUtils.xmlToBean(httpResponse.getResult().getBody(), WeChatCloseOrderResp.class);
    }
}
