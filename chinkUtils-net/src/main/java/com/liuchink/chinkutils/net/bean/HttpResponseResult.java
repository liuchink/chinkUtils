package com.liuchink.chinkutils.net.bean;

import java.io.Serializable;

import lombok.Data;

/**
 * @author liugang
 * @since 2020/10/27 16:08
 */
@Data
public class HttpResponseResult implements Serializable {

	/**
	 * 应答结果
	 */
	private String body;
	private byte[] bodyByte;
}
