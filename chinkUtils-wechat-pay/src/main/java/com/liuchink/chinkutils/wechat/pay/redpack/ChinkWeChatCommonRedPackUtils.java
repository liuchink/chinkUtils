package com.liuchink.chinkutils.wechat.pay.redpack;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;

import javax.xml.parsers.ParserConfigurationException;

import org.apache.commons.lang3.StringUtils;
import org.xml.sax.SAXException;

import com.liuchink.chinkutils.net.ChinkOkHttpV2Utils;
import com.liuchink.chinkutils.net.bean.HttpResponse;
import com.liuchink.chinkutils.wechat.pay.redpack.bean.WeChatCommonRedPack;
import com.liuchink.chinkutils.wechat.pay.redpack.bean.WeChatCommonRedPackResp;
import com.liuchink.chinkutils.wechat.pay.redpack.bean.WeChatFindRedPack;
import com.liuchink.chinkutils.wechat.pay.redpack.bean.WeChatFindRedPackResult;
import com.liuchink.chinkutils.wechat.security.ChinkWeChatSingnatureUtils;
import com.liuchink.chinkutils.xml.ChinkXmlUtils;

import lombok.extern.slf4j.Slf4j;

/**
 * 微信红包工具类
 *
 * @author liugang
 * @since 9:43 2017-10-12
 */
@Slf4j
public final class ChinkWeChatCommonRedPackUtils {
    private ChinkWeChatCommonRedPackUtils() {

    }

    /**
     * 发送普通红包
     *
     * @param weChatCommonRedPack weChatPayCommonRedPack
     * @param mchId mchId
     * @param key key
     * @param credentialPath credentialPath
     * @throws ParserConfigurationException ParserConfigurationException
     * @throws SAXException SAXException
     * @throws IOException IOException
     * @throws UnrecoverableKeyException UnrecoverableKeyException
     * @throws CertificateException CertificateException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws KeyStoreException KeyStoreException
     * @throws KeyManagementException KeyManagementException
     * @return com.liuchink.hcutils.wechat.redpack.bean.WeChatCommonRedPackResp
     * @author liugang
     * @since 2020/12/28 9:43
     */

    public static WeChatCommonRedPackResp sendCommonRedPack(WeChatCommonRedPack weChatCommonRedPack,
        String credentialPath, String key, String mchId)
        throws ParserConfigurationException, SAXException, IOException, UnrecoverableKeyException, CertificateException,
        NoSuchAlgorithmException, KeyStoreException, KeyManagementException {
        // 如果客户端程序没有进行签名，由系统自动进行签名
        if (StringUtils.isBlank(weChatCommonRedPack.getSign())) {
            weChatCommonRedPack.setSign(ChinkWeChatSingnatureUtils.paySign(weChatCommonRedPack, key));
        }
        String commonRedPackXml = ChinkXmlUtils.beanToXml(weChatCommonRedPack);
        log.debug("chinkUtils-wechatPay-sendCommonRedPack-req：{}", commonRedPackXml);
        ChinkOkHttpV2Utils chinkOkHttpV2Utils = new ChinkOkHttpV2Utils();
        HttpResponse httpResponse =
            chinkOkHttpV2Utils.doHttpPostWithSsl("https://api.mch.weixin.qq.com/mmpaymkttransfers/sendredpack",
                commonRedPackXml, credentialPath, mchId, false);
        log.debug("chinkUtils-wechatPay-sendCommonRedPack-resp：{}", httpResponse.getResult().getBody());
        return ChinkXmlUtils.xmlToBean(httpResponse.getResult().getBody(), WeChatCommonRedPackResp.class);
    }

    /**
     * 红包查询
     *
     * @param weChatFindRedPack weChatFindRedPack
     * @param mchId mchId
     * @param key key
     * @param credentialPath credentialPath
     * @throws ParserConfigurationException ParserConfigurationException
     * @throws SAXException SAXException
     * @throws IOException IOException
     * @throws UnrecoverableKeyException UnrecoverableKeyException
     * @throws CertificateException CertificateException
     * @throws NoSuchAlgorithmException NoSuchAlgorithmException
     * @throws KeyStoreException KeyStoreException
     * @throws KeyManagementException KeyManagementException
     * @return com.iceutils.weixin.redpack.bean.FindRedPackResult
     * @author liugang
     * @since 2020/12/28 9:43
     */

    public static WeChatFindRedPackResult findRedPack(WeChatFindRedPack weChatFindRedPack, String credentialPath,
        String key, String mchId) throws KeyStoreException, IOException, CertificateException, NoSuchAlgorithmException,
        UnrecoverableKeyException, KeyManagementException, ParserConfigurationException, SAXException {
        // 如果客户端程序没有进行签名，由系统自动进行签名
        if (StringUtils.isBlank(weChatFindRedPack.getSign())) {
            weChatFindRedPack.setSign(ChinkWeChatSingnatureUtils.paySign(weChatFindRedPack, key));
        }
        String commonRedPackXml = ChinkXmlUtils.beanToXml(weChatFindRedPack);
        log.debug("chinkUtils-wechatPay-findRedPack-req：{}", commonRedPackXml);
        ChinkOkHttpV2Utils chinkOkHttpV2Utils = new ChinkOkHttpV2Utils();
        HttpResponse httpResponse =
            chinkOkHttpV2Utils.doHttpPostWithSsl("https://api.mch.weixin.qq.com/mmpaymkttransfers/gethbinfo",
                commonRedPackXml, credentialPath, mchId, false);
        log.debug("chinkUtils-wechatPay-findRedPack-resp：{}", httpResponse.getResult().getBody());
        return ChinkXmlUtils.xmlToBean(httpResponse.getResult().getBody(), WeChatFindRedPackResult.class);
    }
}
