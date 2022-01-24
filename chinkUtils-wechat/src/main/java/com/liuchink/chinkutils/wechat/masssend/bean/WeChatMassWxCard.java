package com.liuchink.chinkutils.wechat.masssend.bean;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since 2018/12/4 13:56
 */
@Data
public class WeChatMassWxCard implements Serializable {
	private static final long serialVersionUID = 769321248074233842L;
	@JSONField(name = "card_id")
	private String cardId;
}
