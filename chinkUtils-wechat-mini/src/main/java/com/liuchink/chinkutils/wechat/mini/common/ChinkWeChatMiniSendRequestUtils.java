package com.liuchink.chinkutils.wechat.mini.common;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

import com.alibaba.fastjson2.JSON;
import com.liuchink.chinkutils.net.ChinkHttpMediaType;
import com.liuchink.chinkutils.net.ChinkOkHttpUtils;
import com.liuchink.chinkutils.net.bean.HttpResponse;
import com.liuchink.chinkutils.wechat.common.ChinkWeChatErrorCodeUtils;
import com.liuchink.chinkutils.wechat.common.bean.ErrorInfo;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResult;
import com.liuchink.chinkutils.wechat.common.bean.WeChatConstant;

import cn.hutool.core.text.CharSequenceUtil;
import lombok.extern.slf4j.Slf4j;

/**
 * 微信发送请求
 *
 * @author liugang
 * @since 2020/10/27 16:08 2019/6/29 23:22
 */
@Slf4j
public class ChinkWeChatMiniSendRequestUtils {
	private ChinkWeChatMiniSendRequestUtils() {

	}

	/**
	 * 发送请求
	 *
	 * @param url
	 *            url
	 * @param postValue
	 *            postValue
	 * @param <T>
	 *            resultClass
	 * @param methodName
	 *            methodName
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @throws IllegalAccessException
	 *             IllegalAccessException
	 * @throws InstantiationException
	 *             InstantiationException
	 * @return T
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static <T extends WeChatCommonResult> T sendPostRequest(
			Class<T> resultClass, String url, String postValue,
			String methodName) throws NoSuchAlgorithmException, IOException,
			KeyManagementException, IllegalAccessException,
			InstantiationException {
		log.debug("{}->请求内容：{}", methodName, postValue);
		HttpResponse httpResponse = ChinkOkHttpUtils.doHttpPost(url, postValue,
				ChinkHttpMediaType.APPLICATION_JSON);
		log.debug("{}->应答结果：{}，应答状态码：{}", methodName,
				httpResponse.getResult().getBody(),
				httpResponse.getStatus().getCode());
		return parseResult(resultClass, httpResponse.getResult().getBody());
	}

	/**
	 * 发送请求
	 *
	 * @param url
	 *            url
	 * @param <T>
	 *            resultClass
	 * @param methodName
	 *            methodName
	 * @throws NoSuchAlgorithmException
	 *             NoSuchAlgorithmException
	 * @throws IOException
	 *             IOException
	 * @throws KeyManagementException
	 *             KeyManagementException
	 * @throws IllegalAccessException
	 *             IllegalAccessException
	 * @throws InstantiationException
	 *             InstantiationException
	 * @return T
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static <T extends WeChatCommonResult> T sendGetRequest(
			Class<T> resultClass, String url, String methodName)
			throws NoSuchAlgorithmException, IOException,
			KeyManagementException, IllegalAccessException,
			InstantiationException {
		log.debug("{}->请求内容：{}", methodName, url);
		HttpResponse httpResponse = ChinkOkHttpUtils.doHttpGet(url);
		log.debug("{}->应答结果：{},应答状态码：{}", methodName,
				httpResponse.getResult().getBody(),
				httpResponse.getStatus().getCode());
		return parseResult(resultClass, httpResponse.getResult().getBody());
	}

	/**
	 * 结果解析
	 *
	 * @param <T>
	 *            resultClass
	 * @param resultStr
	 *            resultStr
	 * @throws IllegalAccessException
	 *             IllegalAccessException
	 * @throws InstantiationException
	 *             InstantiationException
	 * @return T
	 * @author liugang
	 * @since 2020/10/27 16:08
	 */
	public static <T extends WeChatCommonResult> T parseResult(
			Class<T> resultClass, String resultStr)
			throws IllegalAccessException, InstantiationException {
		T result = resultClass.newInstance();
		ErrorInfo errorInfo = JSON.parseObject(resultStr, ErrorInfo.class);
		if (WeChatConstant.SUCCESS_STRING_0
				.equals(errorInfo.getErrCode())) {
			result = JSON.parseObject(resultStr, resultClass);
		} else {
			errorInfo
					.setErrMsg(CharSequenceUtil.blankToDefault(
							ChinkWeChatErrorCodeUtils.ERROR_MAP
									.get(errorInfo.getErrCode()),
							errorInfo.getErrMsg()));
		}
		result.setErrorInfo(errorInfo);
		return result;
	}
}
