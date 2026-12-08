package com.liuchink.chinkutils.net.bean;

import lombok.Data;

/**
 * @author liuchink
 * @since 2020/10/27 16:08
 */
@Data
public class HttpResponseResult {

	/**
	 * 应答结果
	 */
	private String body;
	private byte[] bodyByte;

	public HttpResponseResult() {
		this.body = "";
	}
}
