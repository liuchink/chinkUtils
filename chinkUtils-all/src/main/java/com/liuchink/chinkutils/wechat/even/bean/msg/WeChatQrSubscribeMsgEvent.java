package com.liuchink.chinkutils.wechat.even.bean.msg;

import com.liuchink.chinkutils.wechat.even.bean.base.WeChatBaseEvent;
import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 扫码关注公众号消息事件解析实体
 *
 * @author liuchink
 * @since 2019/4/24 22:35
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatQrSubscribeMsgEvent extends WeChatBaseEvent {
	@XStreamAlias("Event")
	private String event;
	@XStreamAlias("EventKey")
	private String eventKey;
	@XStreamAlias("Ticket")
	private String ticket;
}
