package com.liuchink.chinkutils.wechat.even.bean.menu;

import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 弹出地理位置选择器的事件推送
 *
 * @author liugang
 * @since 2017/5/28 22:51
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatMenuLocationSelectEvent extends WeChatMenuBaseEvent {
	private static final long serialVersionUID = 5955027971843649345L;

	public WeChatMenuLocationSelectEvent() {
		this.weChatMenuLocationSelectEventSendLocationInfo = new WeChatMenuLocationSelectEventSendLocationInfo();
	}

	@XStreamAlias("SendLocationInfo")
	private WeChatMenuLocationSelectEventSendLocationInfo weChatMenuLocationSelectEventSendLocationInfo;
}
