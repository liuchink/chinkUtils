package com.liuchink.chinkutils.wechat.customerservice.bean;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * 客服聊天记录
 *
 * @author liugang
 * @since 2018/6/2713:32
 */
@Data
public class WeChatRecord implements Serializable {
	private static final long serialVersionUID = -3394490845810465831L;
	@JSONField(name = "worker")
	private String worker;
	@JSONField(name = "openid")
	private String openId;
	@JSONField(name = "opercode")
	private String operCode;
	@JSONField(name = "text")
	private String text;
	@JSONField(name = "time")
	private Integer time;

}
