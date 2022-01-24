package com.liuchink.chinkutils.net.bean;

import java.io.Serializable;

import lombok.Data;

/**
 * @author liugang
 * @since 2020/10/27 16:08
 */
@Data
public class HttpResponse implements Serializable {
	private static final long serialVersionUID = 1271945648806748570L;
	private HttpResponseStatus status;
	private HttpResponseResult result;

	public HttpResponse() {
		this.status = new HttpResponseStatus();
		this.result = new HttpResponseResult();
	}
}
