package com.liuchink.chinkutils.baidu.bean;


import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since 2020/9/21 16:12
 */
@Data
public class BaiDuMapLocation  {
	@JSONField(name = "lng")
	private String lng;
	@JSONField(name = "lat")
	private String lat;
}
