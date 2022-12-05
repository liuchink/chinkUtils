package com.liuchink.chinkutils.wechat.mini.qrcode.bean;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;
import lombok.ToString;

/**
 * 小程序码
 *
 * @author liugang
 * @since 2018/11/28 10:33
 */
@Data
@ToString(callSuper = true)
public class WeChatMiniCreateQrCodeReq {
	private static final long serialVersionUID = -561593195002800560L;

	@JSONField(name = "path")
	private String path;
	@JSONField(name = "width")
	private Integer width;
}
