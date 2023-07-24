package com.liuchink.chinkutils.wechat.mini.qrcode;

import java.io.File;
import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

import org.bouncycastle.util.encoders.Base64;

import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.liuchink.chinkutils.net.ChinkOkHttpUtils;
import com.liuchink.chinkutils.net.bean.HttpResponse;
import com.liuchink.chinkutils.wechat.mini.qrcode.bean.*;

import cn.hutool.core.img.ImgUtil;
import lombok.extern.slf4j.Slf4j;

/**
 * 小程序二维码
 *
 * @author liugang
 * @since 2019/7/30 11:50
 */
@Slf4j
public class ChinkWeChatMiniQrCodeUtils {

	private ChinkWeChatMiniQrCodeUtils() {

	}

	/**
	 * 小程序二维码
	 *
	 * @param accessToken
	 *            accessToken
	 * @param weChatMiniGetQrCode
	 *            getQrCodeReq
	 * @return void
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static WeChatMiniGetQrCodeResult getQrCode(String accessToken,
			WeChatMiniGetQrCode weChatMiniGetQrCode)
			throws NoSuchAlgorithmException, IOException,
			KeyManagementException {
		return getQrCode(accessToken, weChatMiniGetQrCode, null);
	}

	/**
	 * 小程序二维码
	 *
	 * @param accessToken
	 *            accessToken
	 * @param weChatMiniGetQrCode
	 *            getQrCodeReq
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return void
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static WeChatMiniGetQrCodeResult getQrCode(String accessToken,
			WeChatMiniGetQrCode weChatMiniGetQrCode, File file)
			throws NoSuchAlgorithmException, IOException,
			KeyManagementException {
		String url = "https://api.weixin.qq.com/wxa/getwxacode?access_token="
				+ accessToken;
		String postValue = ChinkFastJson2Utils
				.toJsonString(weChatMiniGetQrCode);
		log.debug("<chink工具包-微信小程序-小程序二维码>：请求内容：【{}】", postValue);
		HttpResponse httpResponse = ChinkOkHttpUtils
				.doHttpPostReturnBodyByte(url, postValue);
		log.debug("<chink工具包-微信小程序-小程序二维码>：应答结果：【{}】",
				Arrays.toString(httpResponse.getResult().getBodyByte()));
		WeChatMiniGetQrCodeResult weChatMiniGetQrCodeResult = new WeChatMiniGetQrCodeResult();
		weChatMiniGetQrCodeResult
				.setQrStr(httpResponse.getResult().getBodyByte());
		weChatMiniGetQrCodeResult.setQrStrBase64(
				new String(Base64.encode(weChatMiniGetQrCodeResult.getQrStr())));
		if (file != null) {
			ImgUtil.write(ImgUtil.toImage(weChatMiniGetQrCodeResult.getQrStr()),
					file);
			weChatMiniGetQrCodeResult.setFile(file);
		}
		return weChatMiniGetQrCodeResult;
	}

	/**
	 * 小程序二维码
	 *
	 * @param accessToken
	 *            accessToken
	 * @param weChatMiniGetUnlimitedQrCode
	 *            getUnlimitedQrCodeReq
	 * @return void
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static WeChatMiniGetUnlimitedQrCodeResult getUnlimitedQrCode(
			String accessToken,
			WeChatMiniGetUnlimitedQrCode weChatMiniGetUnlimitedQrCode)
			throws NoSuchAlgorithmException, IOException,
			KeyManagementException {
		return getUnlimitedQrCode(accessToken, weChatMiniGetUnlimitedQrCode,
				null);
	}

	/**
	 * 小程序二维码
	 *
	 * @param accessToken
	 *            accessToken
	 * @param weChatMiniGetUnlimitedQrCode
	 *            getUnlimitedQrCodeReq
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return void
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static WeChatMiniGetUnlimitedQrCodeResult getUnlimitedQrCode(
			String accessToken,
			WeChatMiniGetUnlimitedQrCode weChatMiniGetUnlimitedQrCode,
			File file) throws NoSuchAlgorithmException, IOException,
			KeyManagementException {
		String url = "https://api.weixin.qq.com/wxa/getwxacodeunlimit?access_token="
				+ accessToken;
		String postValue = ChinkFastJson2Utils
				.toJsonString(weChatMiniGetUnlimitedQrCode);
		log.debug("<chink工具包-微信小程序-小程序二维码>：请求内容：【{}】", postValue);
		HttpResponse httpResponse = ChinkOkHttpUtils
				.doHttpPostReturnBodyByte(url, postValue);
		log.debug("<chink工具包-微信小程序-小程序二维码>：应答结果：【{}】",
				Arrays.toString(httpResponse.getResult().getBodyByte()));
		WeChatMiniGetUnlimitedQrCodeResult weChatMiniGetUnlimitedQrCodeResult = new WeChatMiniGetUnlimitedQrCodeResult();
		weChatMiniGetUnlimitedQrCodeResult
				.setQrStr(httpResponse.getResult().getBodyByte());
		weChatMiniGetUnlimitedQrCodeResult.setQrStrBase64(new String(
				Base64.encode(weChatMiniGetUnlimitedQrCodeResult.getQrStr())));
		if (file != null) {
			ImgUtil.write(ImgUtil.toImage(
					weChatMiniGetUnlimitedQrCodeResult.getQrStr()), file);
			weChatMiniGetUnlimitedQrCodeResult.setFile(file);
		}
		return weChatMiniGetUnlimitedQrCodeResult;
	}

	/**
	 * 小程序二维码
	 *
	 * @param accessToken
	 *            accessToken
	 * @param weChatMiniCreateQrCode
	 *            createQrCodeReq
	 * @return void
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static WeChatMiniCreateQrCodeResult createQrCode(String accessToken,
			WeChatMiniCreateQrCode weChatMiniCreateQrCode)
			throws NoSuchAlgorithmException, IOException,
			KeyManagementException {
		return createQrCode(accessToken, weChatMiniCreateQrCode, null);
	}

	/**
	 * 小程序二维码
	 *
	 * @param accessToken
	 *            accessToken
	 * @param weChatMiniCreateQrCode
	 *            getUnlimitedQrCodeReq
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return void
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static WeChatMiniCreateQrCodeResult createQrCode(String accessToken,
			WeChatMiniCreateQrCode weChatMiniCreateQrCode, File file)
			throws NoSuchAlgorithmException, IOException,
			KeyManagementException {
		String url = "https://api.weixin.qq.com/cgi-bin/wxaapp/createwxaqrcode?access_token="
				+ accessToken;
		String postValue = ChinkFastJson2Utils
				.toJsonString(weChatMiniCreateQrCode);
		log.debug("<chink工具包-微信小程序-小程序二维码>：请求内容：【{}】", postValue);
		HttpResponse httpResponse = ChinkOkHttpUtils
				.doHttpPostReturnBodyByte(url, postValue);
		log.debug("<chink工具包-微信小程序-小程序二维码>：应答结果：【{}】",
				Arrays.toString(httpResponse.getResult().getBodyByte()));
		WeChatMiniCreateQrCodeResult WeChatMiniCreateQrCodeResult = new WeChatMiniCreateQrCodeResult();
		WeChatMiniCreateQrCodeResult
				.setQrStr(httpResponse.getResult().getBodyByte());
		WeChatMiniCreateQrCodeResult.setQrStrBase64(new String(
				Base64.encode(WeChatMiniCreateQrCodeResult.getQrStr())));
		if (file != null) {
			ImgUtil.write(
					ImgUtil.toImage(WeChatMiniCreateQrCodeResult.getQrStr()),
					file);
			WeChatMiniCreateQrCodeResult.setFile(file);
		}
		return WeChatMiniCreateQrCodeResult;
	}
}
