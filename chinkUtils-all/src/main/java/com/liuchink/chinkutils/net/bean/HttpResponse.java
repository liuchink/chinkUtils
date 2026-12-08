package com.liuchink.chinkutils.net.bean;

import lombok.Data;

/**
 * @author liuchink
 * @since 2020/10/27 16:08
 */
@Data
public class HttpResponse  {
	private HttpResponseStatus status;
	private HttpResponseResult result;

	public HttpResponse() {
		this.status = new HttpResponseStatus();
		this.result = new HttpResponseResult();
	}
}
