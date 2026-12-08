package com.liuchink.chinkutils.wechatpay.v2.callback;

import java.util.List;

import org.dom4j.*;

import com.google.common.collect.Lists;
import com.liuchink.chinkutils.wechat.common.bean.WeChatConstant;
import com.liuchink.chinkutils.wechatpay.v2.callback.bean.WeChatPayCallBackResp;
import com.liuchink.chinkutils.xml.ChinkXmlUtils;

import cn.hutool.core.convert.Convert;
import lombok.extern.slf4j.Slf4j;

/**
 * 微信支付-支付结果通知解析工具类
 *
 * @author liuchink
 * @since 2020/12/28 9:43 2019/4/17 15:23
 */
@Slf4j
public final class ChinkWeChatJsApiPayCallBackUtils {

    private ChinkWeChatJsApiPayCallBackUtils() {

    }

    /**
     * 支付结果解析
     *
     * @param xml xml
     * @throws DocumentException DocumentException
     * @return com.liuchink.hcutils.pay.bean.WxPayCallBackResult
     * @author liuchink
     * @since 2020/12/28 9:43
     */
    public static WeChatPayCallBackResp resultParse(String xml) throws DocumentException {
        log.debug("chinkUtils-wechatPay-resultParse-resp：{}", xml);
        WeChatPayCallBackResp weChatJsApiCallBackResult = ChinkXmlUtils.xmlToBean(xml, WeChatPayCallBackResp.class);
        if (WeChatConstant.SUCCESS_STRING.equals(weChatJsApiCallBackResult.getReturnCode())) {
            List<String> listCouponType = Lists.newArrayList();
            List<String> listCouponId = Lists.newArrayList();
            List<Integer> listCouponFee = Lists.newArrayList();
            Document document = DocumentHelper.parseText(xml);
            Element root = document.getRootElement();
            if (weChatJsApiCallBackResult.getCouponCount() != null) {
                for (int i = 0; i < weChatJsApiCallBackResult.getCouponCount(); i++) {
                    Element couponType = root.element("coupon_type_" + i);
                    Element couponId = root.element("coupon_id_" + i);
                    Element couponFee = root.element("coupon_fee_" + i);
                    listCouponType.add(couponType.getStringValue());
                    listCouponId.add(couponId.getStringValue());
                    listCouponFee.add(Convert.toInt(couponFee.getStringValue()));
                }
            }
            weChatJsApiCallBackResult.setListCouponFee(listCouponFee);
            weChatJsApiCallBackResult.setListCouponType(listCouponType);
            weChatJsApiCallBackResult.setListCouponId(listCouponId);
        }
        return weChatJsApiCallBackResult;
    }

    public static String resultSuccess() {
        final Document document = DocumentHelper.createDocument();
        Element root = document.addElement("xml");
        final CDATA returnCodeData = DocumentHelper.createCDATA("SUCCESS");
        final CDATA returnMsgData = DocumentHelper.createCDATA("OK");
        root.addElement("return_code").add(returnCodeData);
        root.addElement("return_msg").add(returnMsgData);
        return document.asXML();
    }

    public static String resultFail() {
        return resultFail("![CDATA[FAIL]]");
    }

    public static String resultFail(String returnMsg) {
        final Document document = DocumentHelper.createDocument();
        Element root = document.addElement("xml");
        final CDATA returnCodeData = DocumentHelper.createCDATA("FAIL");
        final CDATA returnMsgData = DocumentHelper.createCDATA(returnMsg);
        root.addElement("return_code").add(returnCodeData);
        root.addElement("return_msg").add(returnMsgData);
        return document.asXML();
    }
}
