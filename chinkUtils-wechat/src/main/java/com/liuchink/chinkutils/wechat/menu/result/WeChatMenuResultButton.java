package com.liuchink.chinkutils.wechat.menu.result;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since 2021/11/29 14:04
 */
@Data
public class WeChatMenuResultButton implements Serializable {
	private static final long serialVersionUID = 226045367123837815L;
	@JSONField(name = "type")
	private String type;
	@JSONField(name = "name")
	private String name;
	@JSONField(name = "url")
	private String url;
	@JSONField(name = "key")
	private String key;
	@JSONField(name = "value")
	private String value;
	@JSONField(name = "sub_button")
	private WeChatMenuResultSubButton weChatMenuResultSubButton;
}
