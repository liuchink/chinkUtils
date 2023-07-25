package com.liuchink.chinkutils.wechat.customerservice.bean;


import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;

/**
 * 客服聊天记录
 *
 * @author liugang
 * @since 2018/6/2713:32
 */
@Data
public class WeChatRecord  {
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
