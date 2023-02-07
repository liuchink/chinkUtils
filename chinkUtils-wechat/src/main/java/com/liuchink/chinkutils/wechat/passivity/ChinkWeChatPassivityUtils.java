package com.liuchink.chinkutils.wechat.passivity;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

import com.liuchink.chinkutils.xml.ChinkXmlUtils;

import lombok.extern.slf4j.Slf4j;

/**
 * 微信被动消息回复
 *
 * @author liugang
 * @since 2020/12/28 9:43 2019/4/25 8:47
 */
@Slf4j
public final class ChinkWeChatPassivityUtils {

	private ChinkWeChatPassivityUtils() {

	}

	/**
	 * 被动消息回复
	 *
	 * @param bean
	 *            bean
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
	 * @return com.liuchink.chinkutils.wechat.error.bean.ErrorInfo
	 * @author liugang
	 * @since 2020/12/28 9:43
	 */
	public static String writerEvent(Object bean) {
		return ChinkXmlUtils.beanToXml(bean);
	}
}
