package com.liuchink.chinkutils.wechat.common.bean;

import lombok.Data;

/**
 * 微信通用返回
 *
 * @author liugang
 * @since 2019/6/29 23:23
 */
@Data
public class WeChatCommonResponse  {
	private ErrorInfo errorInfo;

	public WeChatCommonResponse() {
		this.errorInfo = new ErrorInfo();
	}
}
