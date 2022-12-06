package com.liuchink.chinkutils.wechat.even.bean.msg;

import com.liuchink.chinkutils.wechat.even.bean.base.WeChatBaseEventReq;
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
public class WeChatMsgBaseEventReq extends WeChatBaseEventReq {
	private static final long serialVersionUID = 7700868233303636586L;
	@XStreamAlias("Event")
	private String event;
	@XStreamAlias("MsgId")
	private String msgId;
}
