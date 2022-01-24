package com.liuchink.chinkutils.wechat.customerservice.bean;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * 客服聊天记录
 *
 * @author liugang
 * @since 2018/6/2713:27
 */
@Data
public class WeChatMessageList implements Serializable {
	private static final long serialVersionUID = 2149101335556953552L;
	@JSONField(name = "starttime")
	private Long startTime;
	@JSONField(name = "endtime")
	private Long endTime;
	@JSONField(name = "msgid")
	private Integer msgId;
	@JSONField(name = "number")
	private Integer number;

}
