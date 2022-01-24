package com.liuchink.chinkutils.baidu.bean;

import java.util.List;

import com.google.common.collect.Lists;

import lombok.Data;

/**
 * @author liugang
 * @since 2020/9/21 16:34
 */
@Data
public class BaiDuMapResponse<T> {
	public BaiDuMapResponse() {
		this.status = 0;
		this.message = "请求成功";
		this.result = Lists.newArrayList();
		this.results = Lists.newArrayList();
	}

	private Integer status;
	private String message;
	private List<T> results;
	private List<T> result;
}
