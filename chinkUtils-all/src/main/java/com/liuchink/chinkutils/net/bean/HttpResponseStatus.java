package com.liuchink.chinkutils.net.bean;

import lombok.Data;
import okhttp3.Headers;

/**
 * @author liuchink
 * @since 2020/10/27 16:08
 */
@Data
public class HttpResponseStatus  {
	/**
	 * 应答状态码
	 */
	private Integer code;
	private String message;
	private Headers headers;

	public HttpResponseStatus() {
		this.code = -1;
		this.message = "请求失败";
	}
}
