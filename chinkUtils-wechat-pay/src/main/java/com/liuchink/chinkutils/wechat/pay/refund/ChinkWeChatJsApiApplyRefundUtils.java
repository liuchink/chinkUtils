package com.liuchink.chinkutils.wechat.pay.refund;

import cn.hutool.core.convert.Convert;
import com.google.common.collect.Lists;
import com.liuchink.chinkutils.date.ChinkDateValueUtils;
import com.liuchink.chinkutils.net.ChinkOkHttpV2Utils;
import com.liuchink.chinkutils.net.bean.HttpResponse;
import com.liuchink.chinkutils.wechat.common.bean.WeChatConstant;
import com.liuchink.chinkutils.wechat.pay.refund.bean.WeChatApplyRefund;
import com.liuchink.chinkutils.wechat.pay.refund.bean.WeChatApplyRefundResp;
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
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.util.List;

/**
 * 微信支付-申请退款工具类
 *
 * @author liugang
 * @since 2020/12/28 9:43 2019/4/17 9:06
 */
@Slf4j
public final class ChinkWeChatJsApiApplyRefundUtils {
    private static final ChinkOkHttpV2Utils CHINK_OKHTTP_V2_UTILS = new ChinkOkHttpV2Utils();

    private ChinkWeChatJsApiApplyRefundUtils() {}

    /**
     * 申请退款
     *
     * @param weChatApplyRefund 申请退款数据
     * @param credentialPath 退款证书地址
     * @param key 商户KEY
     * @param mchId 商户ID
     * @throws IOException IOException
     * @throws ParserConfigurationException ParserConfigurationException
     * @throws SAXException SAXException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws KeyManagementException KeyManagementException
     * @return WxApplyRefundResult
     * @author liugang
     * @since 2020/12/28 9:43
     */
    public static WeChatApplyRefundResp applyRefund(WeChatApplyRefund weChatApplyRefund, String credentialPath,
        String key, String mchId)
        throws ParserConfigurationException, SAXException, IOException, UnrecoverableKeyException, CertificateException,
        NoSuchAlgorithmException, KeyStoreException, KeyManagementException, DocumentException {
        // 如果客户端程序没有传入 随机字符串，由系统自动添加
        if (StringUtils.isBlank(weChatApplyRefund.getNonceStr())) {
            weChatApplyRefund.setNonceStr(String.valueOf(ChinkDateValueUtils.getTimeStampByMilliSecond()));
        }
        // 如果客户端程序没有进行签名，由系统自动进行签名
        if (StringUtils.isBlank(weChatApplyRefund.getSign())) {
            weChatApplyRefund.setSign(ChinkWeChatSingnatureUtils.paySign(weChatApplyRefund, key));
        }
        String applyRefundXml = ChinkXmlUtils.beanToXml(weChatApplyRefund);
        log.debug("chinkUtils-wechatPay-applyRefund-req：{}", applyRefundXml);
        HttpResponse httpResponse = CHINK_OKHTTP_V2_UTILS.doHttpPostWithSsl(
            "https://api.mch.weixin.qq.com/secapi/pay/refund", applyRefundXml, credentialPath, mchId, false);
        log.debug("chinkUtils-wechatPay-applyRefund-resp：{}", httpResponse.getResult().getBody());
        WeChatApplyRefundResp weChatApplyRefundResp =
            ChinkXmlUtils.xmlToBean(httpResponse.getResult().getBody(), WeChatApplyRefundResp.class);
        if (WeChatConstant.SUCCESS_STRING.equals(weChatApplyRefundResp.getReturnCode())
            && WeChatConstant.SUCCESS_STRING.equals(weChatApplyRefundResp.getResultCode())
            && weChatApplyRefundResp.getCouponRefundCount() != null
            && weChatApplyRefundResp.getCouponRefundCount() > 0) {
            List<String> listCouponType = Lists.newArrayList();
            List<String> listCouponId = Lists.newArrayList();
            List<Integer> listCouponFee = Lists.newArrayList();
            Document document = DocumentHelper.parseText(httpResponse.getResult().getBody());
            Element root = document.getRootElement();
            for (int i = 0; i < weChatApplyRefundResp.getCouponRefundCount(); i++) {
                Element couponType = root.element("coupon_refund_type_" + i);
                Element couponId = root.element("coupon_refund_id_" + i);
                Element couponFee = root.element("coupon_refund_fee_" + i);
                listCouponType.add(couponType.getStringValue());
                listCouponId.add(couponId.getStringValue());
                listCouponFee.add(Convert.toInt(couponFee.getStringValue()));
            }
            weChatApplyRefundResp.setListCouponType(listCouponType);
            weChatApplyRefundResp.setListCouponRefundFee(listCouponFee);
            weChatApplyRefundResp.setListCouponRefundId(listCouponId);
        }

        return weChatApplyRefundResp;
    }
}
