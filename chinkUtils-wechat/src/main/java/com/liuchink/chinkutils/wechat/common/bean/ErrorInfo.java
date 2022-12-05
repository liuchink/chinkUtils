package com.liuchink.chinkutils.wechat.common.bean;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * 微信返回的错误信息对象
 *
 * @author liugang
 * @since 2018/1/4 13:09
 */
@Data
public class ErrorInfo {
	private static final long serialVersionUID = -7113071171044140196L;
	@JSONField(name = "errcode")
	private String errCode;
	@JSONField(name = "errmsg")
	private String errMsg;

	public ErrorInfo() {
		this.errCode = "0";
		this.errMsg = "请求成功";
	}
}
