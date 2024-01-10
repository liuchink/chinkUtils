package com.liuchink.chinkutils.wechat.pay.refundquery;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.List;

import javax.xml.parsers.ParserConfigurationException;

import org.apache.commons.lang3.StringUtils;
import org.dom4j.Document;
import org.dom4j.DocumentException;
import org.dom4j.DocumentHelper;
import org.dom4j.Element;
import org.xml.sax.SAXException;

import com.google.common.collect.Lists;
import com.liuchink.chinkutils.date.ChinkDateValueUtils;
import com.liuchink.chinkutils.net.ChinkOkHttpV2Utils;
import com.liuchink.chinkutils.net.bean.HttpResponse;
import com.liuchink.chinkutils.wechat.common.bean.WeChatConstant;
import com.liuchink.chinkutils.wechat.pay.refundquery.bean.WeChatRefundQuery;
import com.liuchink.chinkutils.wechat.pay.refundquery.bean.WeChatRefundQueryResult;
import com.liuchink.chinkutils.wechat.security.ChinkWeChatSingnatureUtils;
import com.liuchink.chinkutils.xml.ChinkXmlUtils;

import cn.hutool.core.convert.Convert;
import lombok.extern.slf4j.Slf4j;

/**
 * 退单查询工具类
 *
 * @author liugang
 * @since 2020/12/28 9:43 2019-04-17 0017 9:49:36
 */
@Slf4j
public final class ChinkWeChatJsApiRefundQueryUtils {

    private ChinkWeChatJsApiRefundQueryUtils() {}

    /**
     * 退单查询
     *
     * @param weChatRefundQuery 退单查询数据
     * @param key 商户KEY
     * @throws IOException IOException
     * @throws ParserConfigurationException ParserConfigurationException
     * @throws SAXException SAXException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws KeyManagementException KeyManagementException
     * @return java.lang.String
     * @author liugang
     * @since 2020/12/28 9:43
     */
    public static WeChatRefundQueryResult refundQuery(WeChatRefundQuery weChatRefundQuery, String key)
        throws IOException, ParserConfigurationException, SAXException, NoSuchAlgorithmException,
        KeyManagementException, DocumentException {
        // 如果客户端程序没有传入 随机字符串，由系统自动添加
        if (StringUtils.isBlank(weChatRefundQuery.getNonceStr())) {
            weChatRefundQuery.setNonceStr(String.valueOf(ChinkDateValueUtils.getTimeStampByMilliSecond()));
        }
        // 如果客户端程序没有进行签名，由系统自动进行签名
        if (StringUtils.isBlank(weChatRefundQuery.getSign())) {
            weChatRefundQuery.setSign(ChinkWeChatSingnatureUtils.paySign(weChatRefundQuery, key));
        }
        String refundQueryXml = ChinkXmlUtils.beanToXml(weChatRefundQuery);
        log.debug("<chink工具包-微信支付模块-退单查询>：请求内容：【{}】", refundQueryXml);
        // 请求微退单查询地址
        ChinkOkHttpV2Utils chinkOkHttpV2Utils = new ChinkOkHttpV2Utils();
        HttpResponse httpResponse =
            chinkOkHttpV2Utils.doHttpPost("https://api.mch.weixin.qq.com/pay/refundquery", refundQueryXml);
        log.debug("<chink工具包-微信支付模块-退单查询>：请求内容：【{}】", httpResponse.getResult().getBody());
        WeChatRefundQueryResult weChatRefundQueryResult =
            ChinkXmlUtils.xmlToBean(httpResponse.getResult().getBody(), WeChatRefundQueryResult.class);
        if (WeChatConstant.SUCCESS_STRING.equals(weChatRefundQueryResult.getReturnCode())) {
            if (weChatRefundQueryResult.getRefundCount() != null && weChatRefundQueryResult.getRefundCount() > 0) {
                List<String> listOutRefundNo = Lists.newArrayList();
                List<String> listRefundId = Lists.newArrayList();
                List<String> listRefundChannel = Lists.newArrayList();
                List<Integer> listRefundFee = Lists.newArrayList();
                List<Integer> listSettlementRefundFee = Lists.newArrayList();
                List<String> listCouponType = Lists.newArrayList();
                List<Integer> listCouponRefundFee = Lists.newArrayList();
                List<Integer> listCouponRefundCount = Lists.newArrayList();
                List<String> listCouponRefundId = Lists.newArrayList();
                List<Integer> listCouponRefundFeeSingle = Lists.newArrayList();
                List<String> listRefundStatus = Lists.newArrayList();
                List<String> listRefundAccount = Lists.newArrayList();
                List<String> listRefundRecvAccout = Lists.newArrayList();
                List<String> listRefundSuccessTime = Lists.newArrayList();
                Document document = DocumentHelper.parseText(httpResponse.getResult().getBody());
                Element root = document.getRootElement();
                for (int i = 0; i < weChatRefundQueryResult.getRefundCount(); i++) {
                    Element outRefundNo = root.element("out_refund_no_" + i);
                    Element refundId = root.element("refund_id_" + i);
                    Element refundChannel = root.element("refund_channel_" + i);
                    Element refundFee = root.element("refund_fee_" + i);
                    Element settlementRefundFee = root.element("settlement_refund_fee_" + i);
                    Element couponRefundFee = root.element("coupon_refund_fee_" + i);
                    Element couponRefundCount = root.element("coupon_refund_count_" + i);
                    Element refundStatus = root.element("refund_status_" + i);
                    Element refundAccount = root.element("refund_account_" + i);
                    Element refundRecvAccout = root.element("refund_recv_accout_" + i);
                    Element refundSuccessTime = root.element("refund_success_time_" + i);
                    listOutRefundNo.add(outRefundNo.getStringValue());
                    listRefundId.add(refundId.getStringValue());
                    if (refundChannel != null) {
                        listRefundChannel.add(refundChannel.getStringValue());
                    }
                    listRefundFee.add(Convert.toInt(refundFee.getStringValue()));
                    if (settlementRefundFee != null) {
                        listSettlementRefundFee.add(Convert.toInt(settlementRefundFee.getStringValue()));
                    }
                    if (couponRefundFee != null) {
                        listCouponRefundFee.add(Convert.toInt(couponRefundFee.getStringValue()));
                    }
                    if (couponRefundCount != null) {
                        listCouponRefundCount.add(Convert.toInt(couponRefundCount.getStringValue()));
                    }
                    listRefundStatus.add(refundStatus.getStringValue());
                    if (refundAccount != null) {
                        listRefundAccount.add(refundAccount.getStringValue());
                    }
                    listRefundRecvAccout.add(refundRecvAccout.getStringValue());
                    if (refundSuccessTime != null) {
                        listRefundSuccessTime.add(refundSuccessTime.getStringValue());
                    }
                    weChatRefundQueryResult.setListOutRefundNo(listOutRefundNo);
                    weChatRefundQueryResult.setListRefundId(listRefundId);
                    weChatRefundQueryResult.setListRefundChannel(listRefundChannel);
                    weChatRefundQueryResult.setListRefundFee(listRefundFee);
                    weChatRefundQueryResult.setListSettlementRefundFee(listSettlementRefundFee);
                    weChatRefundQueryResult.setListCouponRefundFee(listCouponRefundFee);
                    weChatRefundQueryResult.setListCouponRefundCount(listCouponRefundCount);
                    weChatRefundQueryResult.setListRefundStatus(listRefundStatus);
                    weChatRefundQueryResult.setListRefundAccount(listRefundAccount);
                    weChatRefundQueryResult.setListRefundRecvAccout(listRefundRecvAccout);
                    weChatRefundQueryResult.setListRefundSuccessTime(listRefundSuccessTime);
                    if (weChatRefundQueryResult.getListCouponRefundCount().size() > i
                        && weChatRefundQueryResult.getListCouponRefundCount().get(i) != null
                        && weChatRefundQueryResult.getListCouponRefundCount().get(i) > 0) {
                        for (int j = 0; j < weChatRefundQueryResult.getListCouponRefundCount().size(); j++) {
                            Element couponType = root.element("coupon_type_" + i + "_" + j);
                            Element couponRefundId = root.element("coupon_refund_id_" + i + "_" + j);
                            Element couponRefundFeeSingle = root.element("coupon_refund_fee_" + i + "_" + j);
                            if (couponType != null) {
                                listCouponType.add(couponType.getStringValue());
                            }
                            if (couponRefundId != null) {
                                listCouponRefundId.add(couponRefundId.getStringValue());
                            }
                            if (couponRefundFeeSingle != null) {
                                listCouponRefundFeeSingle.add(Convert.toInt(couponRefundFeeSingle.getStringValue()));
                            }
                        }
                    }
                    weChatRefundQueryResult.setListCouponType(listCouponType);
                    weChatRefundQueryResult.setListCouponRefundId(listCouponRefundId);
                    weChatRefundQueryResult.setListCouponRefundFeeSingle(listCouponRefundFeeSingle);

                }
            }
        }
        return weChatRefundQueryResult;
    }
}
