package com.liuchink.chinkutils.baidu.bean.suggestion;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since 2020/9/21 16:13
 */
@Data
public class PlaceSuggestionResponseChildren implements Serializable {
	private static final long serialVersionUID = -4840961979809008128L;
	private String uid;
	private String name;
	@JSONField(name = "show_name")
	private String showName;
}
