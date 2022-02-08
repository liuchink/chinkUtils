package com.liuchink.chinkutils.baidu.bean;

import java.util.List;

import lombok.Data;

/**
 * @author liugang
 * @since 2020/9/21 16:34
 */
@Data
public class BaiDuMapResp<T> {
	public BaiDuMapResp() {
		this.status = 0;
		this.message = "请求成功";
	}

	private Integer status;
	private String message;
	private List<T> results;
	private List<T> result;
	private String xmlResult;
}
