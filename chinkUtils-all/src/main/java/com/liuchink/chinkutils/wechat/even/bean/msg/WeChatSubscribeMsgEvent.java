package com.liuchink.chinkutils.wechat.even.bean.msg;

import com.liuchink.chinkutils.wechat.even.bean.base.WeChatBaseEvent;
import com.thoughtworks.xstream.annotations.XStreamAlias;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 关注/取消关注事件
 *
 * @author liuchink
 * @since 2017/5/28 22:51
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatSubscribeMsgEvent extends WeChatBaseEvent {
	@XStreamAlias("Event")
	private String event;
}
