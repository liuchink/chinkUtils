package com.liuchink.chinkutils.wechat.mini.qrcode.bean;

import java.util.Map;

import com.alibaba.fastjson.annotation.JSONField;
import com.google.common.collect.Maps;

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
public class WeChatMiniGetUnlimitedQrCodeReq {
	private static final long serialVersionUID = -561593195002800560L;

	public WeChatMiniGetUnlimitedQrCodeReq() {
		this.lineColor = Maps.newHashMap();
	}

	@JSONField(name = "scene")
	private String scene;
	@JSONField(name = "path")
	private String path;
	@JSONField(name = "check_path")
	private Boolean checkPath;
	@JSONField(name = "env_version")
	private String envVersion;
	@JSONField(name = "width")
	private Integer width;
	@JSONField(name = "auto_color")
	private Boolean autoColor;
	@JSONField(name = "line_color")
	private Map<String, Integer> lineColor;
	@JSONField(name = "is_hyaline")
	private Boolean isHyaline;
}
