package com.liuchink.chinkutils.wechat.even.bean.menu;

import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;

/**
 * 扫码推事件的事件推送
 *
 * @author liuchink
 * @since 2017/5/28 22:51
 */
@Data
public class WeChatMenusEventScanCodeInfo  {
	@XStreamAlias("ScanType")
	private String scanType;
	@XStreamAlias("ScanResult")
	private String scanResult;
}
