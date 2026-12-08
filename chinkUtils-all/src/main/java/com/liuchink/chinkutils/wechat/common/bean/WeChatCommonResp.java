package com.liuchink.chinkutils.wechat.common.bean;

import lombok.Data;

/**
 * 微信通用返回
 *
 * @author liuchink
 * @since 2019/6/29 23:23
 */
@Data
public class WeChatCommonResp  {
	private ErrorInfo errorInfo;

	public WeChatCommonResp() {
		this.errorInfo = new ErrorInfo();
	}
}
