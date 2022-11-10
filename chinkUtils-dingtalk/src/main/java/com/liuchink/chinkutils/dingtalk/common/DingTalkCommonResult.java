package com.liuchink.chinkutils.dingtalk.common;

import lombok.Data;

/**
 * 钉钉通用返回
 *
 * @author liugang
 * @since 2019/6/29 23:23
 */
@Data
public class DingTalkCommonResult<T> {
	public DingTalkCommonResult() {
		this.code = "0";
		this.message = "请求成功";
	}

	private String code;
	private String message;
	private T date;
}
