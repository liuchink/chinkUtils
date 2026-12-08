package com.liuchink.chinkutils.wechat.material.bean;


import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;

/**
 * @author liuchink
 * @since 2019/4/26 9:13
 */
@Data
public class WeChatMaterialList  {
	@JSONField(name = "type")
	private String type;
	@JSONField(name = "offset")
	private Integer offset;
	@JSONField(name = "count")
	private Integer count;
}
