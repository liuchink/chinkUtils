package com.liuchink.chinkutils.wechat.security;

import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import javax.xml.parsers.ParserConfigurationException;

import org.apache.commons.codec.digest.DigestUtils;
import org.apache.commons.lang3.StringUtils;
import org.xml.sax.SAXException;

import com.google.common.collect.Lists;
import com.liuchink.chinkutils.xml.ChinkXmlUtils;

import cn.hutool.crypto.digest.DigestUtil;
import lombok.extern.slf4j.Slf4j;

/**
 * 微信签名工具类
 *
 * @author liuchink
 * @since 2020/12/28 9:43 2018/1/4 11:39
 */
@Slf4j
public final class ChinkWeChatSingnatureUtils {

    private ChinkWeChatSingnatureUtils() {}

    /**
     * 微信JsApi签名生成器
     *
     * @param jsapiTicket jsapiTicket
     * @param nonceStr 随机字符串
     * @param timestamp 时间戳
     * @param url 访问地址
     * @return java.lang.String
     * @author liuchink
     * @since 2020/12/28 9:43
     */

    public static String jsSdkSign(String jsapiTicket, String url, String nonceStr, String timestamp) {
        // 注意这里参数名必须全部小写，且必须有序
        String signParams =
            "jsapi_ticket=" + jsapiTicket + "&noncestr=" + nonceStr + "&timestamp=" + timestamp + "&url=" + url;
        return DigestUtil.sha1Hex(signParams);
    }

    /**
     * 卡券签名
     *
     * @param apiTicket apiTicket
     * @param code code
     * @param nonceStr nonceStr
     * @param cardId cardId
     * @param openid openid
     * @param timeStamp timeStamp
     * @return java.lang.String
     * @author liuchink
     * @since 2020/12/28 9:43
     */
    public static String couponSign(String apiTicket, String cardId, String code, String nonceStr, String openid,
        Long timeStamp) {
        List<String> list = Lists.newArrayList();
        list.add(apiTicket.toLowerCase());
        list.add(cardId.toLowerCase());
        list.add(code.toLowerCase());
        list.add(nonceStr.toLowerCase());
        list.add(openid.toLowerCase());
        list.add(String.valueOf(timeStamp).toLowerCase());
        Collections.sort(list);
        // 注意这里参数名必须全部小写，且必须有序
        StringBuilder stringBuilder = new StringBuilder();
        for (String s : list) {
            stringBuilder.append(s);
        }
        return DigestUtil.sha1Hex(stringBuilder.toString());

    }

    /**
     * 微信支付JSSDK签名
     *
     * @param appId appId
     * @param key key
     * @param nonceStr nonceStr
     * @param prepayId prepayId
     * @param timeStamp timeStamp
     * @return java.lang.String
     * @author liuchink
     * @since 2020/12/28 9:43
     */
    public static String jsApiPayJsSdkSign(String appId, String timeStamp, String nonceStr, String prepayId,
        String key) {
        String signStr = "appId=" + appId + "&nonceStr=" + nonceStr + "&package=prepay_id=" + prepayId
            + "&signType=MD5&timeStamp=" + timeStamp + "&key=" + key;
        return DigestUtils.md5Hex(signStr).toUpperCase();
    }

    /**
     * 支付签名生成器
     *
     * @param xml 参数内容
     * @param key 商户KEY
     * @throws IOException IOException
     * @throws SAXException SAXException
     * @throws ParserConfigurationException ParserConfigurationException
     * @return java.lang.String
     * @author liuchink
     * @since 2020/12/28 9:43
     */
    public static String paySign(String xml, String key)
        throws IOException, SAXException, ParserConfigurationException {
        return paySign(ChinkXmlUtils.simpleXmlToMap(xml), key);
    }

    /**
     * 支付签名生成器
     *
     * @param object object
     * @param key 商户KEY
     * @throws IOException IOException
     * @throws SAXException SAXException
     * @throws ParserConfigurationException ParserConfigurationException
     * @return java.lang.String
     * @author liuchink
     * @since 2020/12/28 9:43
     */
    public static String paySign(Object object, String key)
        throws IOException, SAXException, ParserConfigurationException {
        String xml = ChinkXmlUtils.beanToXml(object);
        return paySign(ChinkXmlUtils.simpleXmlToMap(xml), key);
    }

    /**
     * 签名生成器
     *
     * @param map 参数内容
     * @param key 商户KEY
     * @return java.lang.String
     * @author liuchink
     * @since 2020/12/28 9:43
     */
    public static String paySign(Map<String, String> map, String key) {
        // 参数名ASCII码从小到大排序（字典序）；
        // 如果参数的值为空不参与签名；
        // 参数名区分大小写；
        // 验证调用返回或微信主动通知签名时，传送的sign参数不参与签名，将生成的签名与该sign值作校验。
        StringBuilder builder = new StringBuilder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            // 空参数不参加签名
            if (StringUtils.isNotBlank(entry.getValue()) && !"sign".equals(entry.getKey())) {
                builder.append(entry.getKey()).append("=").append(entry.getValue()).append("&");
            }
        }
        builder.append("key=").append(key);
        log.debug("chinkUtils-wechat-paySign：{}", builder);
        return DigestUtils.md5Hex(builder.toString()).toUpperCase();
    }
}
