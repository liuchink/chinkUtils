package com.liuchink.chinkutils.wechat.even.bean.menu;

import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 扫码推事件的事件推送
 *
 * @author liuchink
 * @since 2017/5/28 22:51
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatMenuScanCodePushEvent extends WeChatMenuBaseEvent {

	public WeChatMenuScanCodePushEvent() {
		this.scanCodeInfoReq = new WeChatMenusEventScanCodeInfo();
	}

	@XStreamAlias("ScanCodeInfo")
	private WeChatMenusEventScanCodeInfo scanCodeInfoReq;
}
