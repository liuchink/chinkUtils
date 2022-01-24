package com.liuchink.chinkutils.wechat.common.bean;

import java.io.Serializable;

import lombok.Data;

/**
 * 微信通用返回
 *
 * @author liugang
 * @since 2019/6/29 23:23
 */
@Data
public class WeChatCommonResult implements Serializable {
	private static final long serialVersionUID = -5992268214930657130L;
	private ErrorInfo errorInfo;

	public WeChatCommonResult() {
		this.errorInfo = new ErrorInfo();
	}
}
