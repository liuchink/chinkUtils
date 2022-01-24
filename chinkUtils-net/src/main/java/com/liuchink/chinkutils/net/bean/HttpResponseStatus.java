package com.liuchink.chinkutils.net.bean;

import java.io.Serializable;

import lombok.Data;
import okhttp3.Headers;

/**
 * @author liugang
 * @since 2020/10/27 16:08
 */
@Data
public class HttpResponseStatus implements Serializable {
	private static final long serialVersionUID = 2158817454997580618L;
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
