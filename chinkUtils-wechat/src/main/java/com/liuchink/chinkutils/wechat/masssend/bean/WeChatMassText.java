package com.liuchink.chinkutils.wechat.masssend.bean;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since 2018/1/4 13:51
 */
@Data
public class WeChatMassText implements Serializable {
	private static final long serialVersionUID = -336388454619897523L;
	@JSONField(name = "content")
	private String content;
}
