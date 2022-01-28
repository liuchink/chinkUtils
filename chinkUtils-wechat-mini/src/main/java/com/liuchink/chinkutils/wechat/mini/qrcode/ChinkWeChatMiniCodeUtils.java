package com.liuchink.chinkutils.wechat.mini.qrcode;


import java.io.File;
import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

import org.bouncycastle.util.encoders.Base64;

import com.alibaba.fastjson.JSON;
import com.liuchink.chinkutils.json.ChinkFastJsonUtils;
import com.liuchink.chinkutils.net.ChinkOkHttpUtils;
import com.liuchink.chinkutils.net.bean.HttpResponse;
import com.liuchink.chinkutils.wechat.common.ChinkWeChatErrorCodeUtils;
import com.liuchink.chinkutils.wechat.common.bean.ErrorInfo;
import com.liuchink.chinkutils.wechat.mini.qrcode.bean.*;

import cn.hutool.core.img.ImgUtil;
import cn.hutool.core.text.CharSequenceUtil;
import lombok.extern.slf4j.Slf4j;

/**
 * 小程序二维码
 *
 * @author liugang
 * @since 2019/7/30 11:50
 */
@Slf4j
public class ChinkWeChatMiniCodeUtils {

	private ChinkWeChatMiniCodeUtils() {

	}

	/**
	 * 小程序带参码
	 *
	 * @param accessToken
	 *            accessToken
	 * @param weChatMiniParamCode
	 *            weChatMiniParamCode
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
	public static WeChatMiniCodeResult getParamCode(String accessToken,
													WeChatMiniParamCode weChatMiniParamCode)
			throws NoSuchAlgorithmException, IOException,
			KeyManagementException {
		String url = "https://api.weixin.qq.com/wxa/getwxacodeunlimit?access_token="
				+ accessToken;
		return sendRequest(url, weChatMiniParamCode, null, "<chink工具包-微信小程序-带参码>");
	}

	/**
	 * 小程序带参码
	 *
	 * @param accessToken
	 *            accessToken
	 * @param weChatMiniParamCode
	 *            weChatMiniParamCode
	 * @param file
	 *            file
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.hcutils.wechat.mini.qrcode.bean.WeChatMiniCodeResult
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static WeChatMiniCodeResult getParamCode(String accessToken,
			WeChatMiniParamCode weChatMiniParamCode, File file)
			throws NoSuchAlgorithmException, IOException,
			KeyManagementException {
		String url = "https://api.weixin.qq.com/wxa/getwxacodeunlimit?access_token="
				+ accessToken;
		return sendRequest(url, weChatMiniParamCode, file, "<chink工具包-微信小程序-带参码>");
	}

	/**
	 * 小程序二维码（永久有效，有数量限制，总上限100,000）
	 *
	 * @param accessToken
	 *            accessToken
	 * @param weChatMiniQrCode
	 *            weChatMiniQrCode
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.hcutils.wechat.mini.qrcode.bean.WeChatMiniCodeResult
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static WeChatMiniCodeResult getQrCode(String accessToken,
			WeChatMiniQrCode weChatMiniQrCode) throws NoSuchAlgorithmException,
			IOException, KeyManagementException {
		String url = "https//api.weixin.qq.com/cgi-bin/wxaapp/createwxaqrcode?access_token="
				+ accessToken;
		return sendRequest(url, weChatMiniQrCode, null, "<chink工具包-微信小程序-二维码>");
	}

	/**
	 * 小程序二维码（永久有效，有数量限制，总上限100,000）
	 *
	 * @param accessToken
	 *            accessToken
	 * @param weChatMiniQrCode
	 *            weChatMiniQrCode
	 * @param file
	 *            file
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.hcutils.wechat.mini.qrcode.bean.WeChatMiniCodeResult
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static WeChatMiniCodeResult getQrCode(String accessToken,
			WeChatMiniQrCode weChatMiniQrCode, File file)
			throws NoSuchAlgorithmException, IOException,
			KeyManagementException {
		String url = "https//api.weixin.qq.com/cgi-bin/wxaapp/createwxaqrcode?access_token="
				+ accessToken;
		return sendRequest(url, weChatMiniQrCode, file, "<chink工具包-微信小程序-二维码>");
	}

	/**
	 * 小程序码（永久有效，有数量限制，总上限100,000）
	 *
	 * @param accessToken
	 *            accessToken
	 * @param weChatMiniCode
	 *            weChatMiniCode
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.hcutils.wechat.mini.qrcode.bean.WeChatMiniCodeResult
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static WeChatMiniCodeResult getCode(String accessToken,
			WeChatMiniCode weChatMiniCode) throws NoSuchAlgorithmException,
			IOException, KeyManagementException {
		String url = "https://api.weixin.qq.com/wxa/getwxacode?access_token="
				+ accessToken;
		return sendRequest(url, weChatMiniCode, null, "<chink工具包-微信小程序-二维码>");
	}

	/**
	 * 小程序码（永久有效，有数量限制，总上限100,000）
	 *
	 * @param accessToken
	 *            accessToken
	 * @param weChatMiniCode
	 *            weChatMiniCode
	 * @param file
	 *            file
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.hcutils.wechat.mini.qrcode.bean.WeChatMiniCodeResult
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static WeChatMiniCodeResult getCode(String accessToken,
			WeChatMiniCode weChatMiniCode, File file)
			throws NoSuchAlgorithmException, IOException,
			KeyManagementException {
		String url = "https://api.weixin.qq.com/wxa/getwxacode?access_token="
				+ accessToken;
		return sendRequest(url, weChatMiniCode, file, "<chink工具包-微信小程序-二维码>");
	}

	/**
	 * 发送请求
	 *
	 * @param url
	 *            url
	 * @param weChatMiniBaseCode
	 *            weChatMiniBaseCode
	 * @param file
	 *            file
	 * @param methodName
	 *            methodName
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @return com.liuchink.hcutils.wechat.mini.qrcode.bean.WeChatMiniCodeResult
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	private static WeChatMiniCodeResult sendRequest(String url,
													WeChatMiniBaseCode weChatMiniBaseCode, File file, String methodName)
			throws NoSuchAlgorithmException, IOException,
			KeyManagementException {
		String postValue = ChinkFastJsonUtils
				.toJsonStringByNoNull(weChatMiniBaseCode);
		log.debug(methodName + "：请求内容：【{}】", postValue);
		HttpResponse httpResponse = ChinkOkHttpUtils.doHttpPostByte(url,
				postValue);
		log.debug(methodName + "：应答结果：【{}】",
				Arrays.toString(httpResponse.getResult().getBodyByte()));
		WeChatMiniCodeResult miniCodeResult = new WeChatMiniCodeResult();
		ErrorInfo errorInfo = JSON.parseObject(
				httpResponse.getResult().getBodyByte(), ErrorInfo.class);
		if (errorInfo != null) {
			errorInfo
					.setErrMsg(CharSequenceUtil.blankToDefault(
							ChinkWeChatErrorCodeUtils.ERROR_MAP
									.get(errorInfo.getErrCode()),
							errorInfo.getErrMsg()));
		} else {
			miniCodeResult
					.setQrStr(httpResponse.getResult().getBody().getBytes());
			miniCodeResult.setQrStrBase64(
					Arrays.toString(Base64.encode(miniCodeResult.getQrStr())));
			if (file != null) {
				ImgUtil.write(ImgUtil.toImage(miniCodeResult.getQrStr()), file);
				miniCodeResult.setFile(file);
			}
		}
		miniCodeResult.setErrorInfo(errorInfo);
		return miniCodeResult;
	}
}
