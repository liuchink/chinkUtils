package com.liuchink.chinkutils.baidu.bean;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since 2020/9/21 16:12
 */
@Data
public class BaiDuMapLocation implements Serializable {
	private static final long serialVersionUID = 5787729219868356852L;
	@JSONField(name = "lng")
	private String lng;
	@JSONField(name = "lat")
	private String lat;
}
