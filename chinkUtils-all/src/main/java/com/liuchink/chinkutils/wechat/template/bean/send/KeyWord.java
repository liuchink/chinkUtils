package com.liuchink.chinkutils.wechat.template.bean.send;


import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;

/**
 * @author liuchink
 * @since 2018/1/4 14:59
 */
@Data
public class KeyWord  {
	@JSONField(serialize = false)
	private String name;
	private String value;
	private String color;

}
