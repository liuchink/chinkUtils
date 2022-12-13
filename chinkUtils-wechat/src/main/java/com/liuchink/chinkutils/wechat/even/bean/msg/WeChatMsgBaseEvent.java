package com.liuchink.chinkutils.wechat.even.bean.msg;

import com.liuchink.chinkutils.wechat.even.bean.base.WeChatBaseEventResult;
import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 消息事件基础类
 *
 * @author liugang
 * @since 2017/5/28 22:51
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatMsgBaseEvent extends WeChatBaseEventResult {
	@XStreamAlias("Event")
	private String event;
	@XStreamAlias("MsgId")
	private String msgId;
}
