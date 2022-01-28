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

import com.liuchink.chinkutils.net.ChinkOkHttpUtils;
import com.liuchink.chinkutils.net.bean.HttpResponse;
import com.liuchink.chinkutils.wechat.pay.redpack.bean.WeChatFindRedPack;
import com.liuchink.chinkutils.wechat.pay.redpack.bean.WeChatFindRedPackResult;
import com.liuchink.chinkutils.wechat.security.ChinkWeChatSingnatureUtils;
import com.liuchink.chinkutils.xml.ChinkXmlUtils;

import lombok.extern.slf4j.Slf4j;

/**
 * 普通红包发送查询
 *
 * @author liugang
 * @since 2020/12/28 9:43 2017-10-13
 */
@Slf4j
public final class ChinkWeChatFindRedPackUtils {

	/**
	 * 红包查询
	 *
	 * @param weChatFindRedPack
	 *            weChatFindRedPack
	 * @param mchId
	 *            mchId
	 * @param key
	 *            key
	 * @param credentialPath
	 *            credentialPath
	 * @throws ParserConfigurationException
	 *             ParserConfigurationException
	 * @throws SAXException
	 *             SAXException
	 * @throws IOException
	 *             IOException
	 * @throws UnrecoverableKeyException
	 *             UnrecoverableKeyException
	 * @throws CertificateException
	 *             CertificateException
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws KeyStoreException
	 *             KeyStoreException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.iceutils.weixin.redpack.bean.FindRedPackResult
	 * @author liugang
	 * @since 2020/12/28 9:43
	 */

	public static WeChatFindRedPackResult findRedPack(
			WeChatFindRedPack weChatFindRedPack, String credentialPath,
			String key, String mchId)
			throws KeyStoreException, IOException, CertificateException,
			NoSuchAlgorithmException, UnrecoverableKeyException,
			KeyManagementException, ParserConfigurationException, SAXException {
		// 如果客户端程序没有进行签名，由系统自动进行签名
		if (StringUtils.isBlank(weChatFindRedPack.getSign())) {
			weChatFindRedPack.setSign(
					ChinkWeChatSingnatureUtils.paySign(weChatFindRedPack, key));
		}
		String commonRedPackXml = ChinkXmlUtils.beanToXml(weChatFindRedPack);
		log.debug("<chink工具包-红包模块-普通红包查询>：请求内容：【{}】->请求内容：" + commonRedPackXml);
		HttpResponse httpResponse = ChinkOkHttpUtils.doHttpPostWithSsl(
				"https://api.mch.weixin.qq.com/mmpaymkttransfers/gethbinfo",
				commonRedPackXml, credentialPath, mchId);
		log.debug("<chink工具包-红包模块-普通红包查询>：请求内容：【{}】"
				+ httpResponse.getResult().getBody());
		return ChinkXmlUtils.xmlToBean(httpResponse.getResult().getBody(),
				WeChatFindRedPackResult.class);
	}
}
