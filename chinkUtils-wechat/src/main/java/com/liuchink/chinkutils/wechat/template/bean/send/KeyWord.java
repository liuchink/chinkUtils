package com.liuchink.chinkutils.wechat.template.bean.send;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since 2018/1/4 14:59
 */
@Data
public class KeyWord implements Serializable {
	private static final long serialVersionUID = 6843290232622921745L;
	@JSONField(serialize = false)
	private String name;
	private String value;
	private String color;

}
