package com.liuchink.chinkutils.wechat.pay.orderquery;

import cn.hutool.core.convert.Convert;
import com.google.common.collect.Lists;
import com.liuchink.chinkutils.date.ChinkDateValueUtils;
import com.liuchink.chinkutils.net.ChinkOkHttpV2Utils;
import com.liuchink.chinkutils.net.bean.HttpResponse;
import com.liuchink.chinkutils.wechat.common.bean.WeChatConstant;
import com.liuchink.chinkutils.wechat.pay.orderquery.bean.WeChatOrderQuery;
import com.liuchink.chinkutils.wechat.pay.orderquery.bean.WeChatOrderQueryResp;
import com.liuchink.chinkutils.wechat.security.ChinkWeChatSingnatureUtils;
import com.liuchink.chinkutils.xml.ChinkXmlUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.dom4j.Document;
import org.dom4j.DocumentException;
import org.dom4j.DocumentHelper;
import org.dom4j.Element;
import org.xml.sax.SAXException;

import javax.xml.parsers.ParserConfigurationException;
import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.List;

/**
 * 微信支付JSAPI-订单查询工具类
 *
 * @author liugang
 * @since 2020/12/28 9:43 2019-04-17 9:06:25
 */
@Slf4j
public final class ChinkWeChatJsApiOrderQueryUtils {
    private static final ChinkOkHttpV2Utils CHINK_OKHTTP_V2_UTILS = new ChinkOkHttpV2Utils();

    private ChinkWeChatJsApiOrderQueryUtils() {}

    /**
     * 查询订单
     *
     * @param weChatOrderQuery 查询订单数据
     * @param key 商户KEY
     * @throws IOException IOException
     * @throws ParserConfigurationException ParserConfigurationException
     * @throws SAXException SAXException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws KeyManagementException KeyManagementException
     * @return WxOrderQueryResult
     * @author liugang
     * @since 2020/12/28 9:43
     */
    public static WeChatOrderQueryResp query(WeChatOrderQuery weChatOrderQuery, String key)
        throws IOException, ParserConfigurationException, SAXException, NoSuchAlgorithmException,
        KeyManagementException, DocumentException {
        // 如果客户端程序没有传入 随机字符串，由系统自动添加
        if (StringUtils.isBlank(weChatOrderQuery.getNonceStr())) {
            weChatOrderQuery.setNonceStr(String.valueOf(ChinkDateValueUtils.getTimeStampByMilliSecond()));
        }
        // 如果客户端程序没有进行签名，由系统自动进行签名
        if (StringUtils.isBlank(weChatOrderQuery.getSign())) {
            weChatOrderQuery.setSign(ChinkWeChatSingnatureUtils.paySign(weChatOrderQuery, key));
        }
        String orderQueryXml = ChinkXmlUtils.beanToXml(weChatOrderQuery);
        log.debug("chinkUtils-wechatPay-query-resp：{}", orderQueryXml);
        HttpResponse httpResponse =
            CHINK_OKHTTP_V2_UTILS.doHttpPost("https://api.mch.weixin.qq.com/pay/orderquery", orderQueryXml, false);
        log.debug("chinkUtils-wechatPay-query-resp：{}", httpResponse.getResult().getBody());
        // 解析返回结果
        WeChatOrderQueryResp weChatOrderQueryResp =
            ChinkXmlUtils.xmlToBean(httpResponse.getResult().getBody(), WeChatOrderQueryResp.class);
        if (WeChatConstant.SUCCESS_STRING.equals(weChatOrderQueryResp.getReturnCode())
            && WeChatConstant.SUCCESS_STRING.equals(weChatOrderQueryResp.getResultCode())) {
            // 判断是否有代金券
            if (weChatOrderQueryResp.getCouponCount() != null && weChatOrderQueryResp.getCouponCount() > 0) {
                List<String> listCouponType = Lists.newArrayList();
                List<String> listCouponId = Lists.newArrayList();
                List<Integer> listCouponFee = Lists.newArrayList();
                Document document = DocumentHelper.parseText(httpResponse.getResult().getBody());
                Element root = document.getRootElement();
                for (int i = 0; i < weChatOrderQueryResp.getCouponCount(); i++) {
                    Element couponType = root.element("coupon_type_" + i);
                    Element couponId = root.element("coupon_id_" + i);
                    Element couponFee = root.element("coupon_fee_" + i);
                    listCouponType.add(couponType.getStringValue());
                    listCouponId.add(couponId.getStringValue());
                    listCouponFee.add(Convert.toInt(couponFee.getStringValue()));
                }
                weChatOrderQueryResp.setListCouponType(listCouponType);
                weChatOrderQueryResp.setListCouponId(listCouponId);
                weChatOrderQueryResp.setListCouponFee(listCouponFee);
            }
        }
        return weChatOrderQueryResp;
    }

}
