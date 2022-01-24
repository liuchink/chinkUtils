package com.liuchink.chinkutils.wechat.even.bean.menu;

import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 扫码推事件的事件推送
 *
 * @author liugang
 * @since 2017/5/28 22:51
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatMenuScanCodePushEvent extends WeChatMenuBaseEvent {
	private static final long serialVersionUID = -6656506469453239691L;

	public WeChatMenuScanCodePushEvent() {
		this.weChatMenusEventScanCodeInfo = new WeChatMenusEventScanCodeInfo();
	}

	@XStreamAlias("ScanCodeInfo")
	private WeChatMenusEventScanCodeInfo weChatMenusEventScanCodeInfo;
}
