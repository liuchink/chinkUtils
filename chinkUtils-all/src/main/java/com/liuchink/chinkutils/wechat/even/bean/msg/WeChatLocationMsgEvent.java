package com.liuchink.chinkutils.wechat.even.bean.msg;

import com.liuchink.chinkutils.wechat.even.bean.base.WeChatBaseEvent;
import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 地理位置消息事件解析实体
 *
 * @author liuchink
 * @since 2019/4/24 22:33
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatLocationMsgEvent extends WeChatBaseEvent {
	@XStreamAlias("Location_X")
	private String locationx;
	@XStreamAlias("Location_Y")
	private String locationy;
	@XStreamAlias("Scale")
	private String scale;
	@XStreamAlias("Label")
	private String label;

}
