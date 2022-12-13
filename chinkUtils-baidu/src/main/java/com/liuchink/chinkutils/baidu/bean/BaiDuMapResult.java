package com.liuchink.chinkutils.baidu.bean;

import lombok.Data;

/**
 * @author liugang
 * @since 2020/9/21 16:34
 */
@Data
public class BaiDuMapResult {
	public BaiDuMapResult() {
		this.status = 0;
		this.message = "请求成功";
	}

	private Integer status;
	private String message;

}
