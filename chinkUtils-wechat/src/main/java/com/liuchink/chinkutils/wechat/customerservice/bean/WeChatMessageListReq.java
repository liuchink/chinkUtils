package com.liuchink.chinkutils.wechat.customerservice.bean;


import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;

/**
 * 客服聊天记录
 *
 * @author liugang
 * @since 2018/6/2713:27
 */
@Data
public class WeChatMessageListReq {
	@JSONField(name = "starttime")
	private Long startTime;
	@JSONField(name = "endtime")
	private Long endTime;
	@JSONField(name = "msgid")
	private Integer msgId;
	@JSONField(name = "number")
	private Integer number;

}
