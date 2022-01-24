package com.liuchink.chinkutils.wechat.material.bean;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since 2019/4/26 9:13
 */
@Data
public class WeChatMaterialList implements Serializable {
	private static final long serialVersionUID = -3114776607484458534L;
	@JSONField(name = "type")
	private String type;
	@JSONField(name = "offset")
	private Integer offset;
	@JSONField(name = "count")
	private Integer count;
}
