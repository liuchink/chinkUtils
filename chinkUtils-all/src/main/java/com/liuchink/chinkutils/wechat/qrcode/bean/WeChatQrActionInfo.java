package com.liuchink.chinkutils.wechat.qrcode.bean;


import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;

/**
 * @author liuchink
 * @since 2018/1/7 21:45
 */
@Data
public class WeChatQrActionInfo {
	public WeChatQrActionInfo() {
		this.scene = new WeChatQrActionInfoScene();
	}

	@JSONField(name = "scene")
	private WeChatQrActionInfoScene scene;
}
