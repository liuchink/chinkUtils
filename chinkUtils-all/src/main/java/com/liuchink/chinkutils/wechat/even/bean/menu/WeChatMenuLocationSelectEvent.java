package com.liuchink.chinkutils.wechat.even.bean.menu;

import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 弹出地理位置选择器的事件推送
 *
 * @author liuchink
 * @since 2017/5/28 22:51
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatMenuLocationSelectEvent extends WeChatMenuBaseEvent {

	public WeChatMenuLocationSelectEvent() {
		this.sendLocationInfoReq = new WeChatMenuLocationSelectEventSendLocationInfo();
	}

	@XStreamAlias("SendLocationInfo")
	private WeChatMenuLocationSelectEventSendLocationInfo sendLocationInfoReq;
}
