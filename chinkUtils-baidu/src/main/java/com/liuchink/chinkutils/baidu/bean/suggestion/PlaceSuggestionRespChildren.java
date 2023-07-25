package com.liuchink.chinkutils.baidu.bean.suggestion;


import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since 2020/9/21 16:13
 */
@Data
public class PlaceSuggestionRespChildren  {
	private String uid;
	private String name;
	@JSONField(name = "show_name")
	private String showName;
}
