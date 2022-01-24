package com.liuchink.chinkutils.wechat.mini.qrcode.bean;

import java.io.Serializable;
import java.util.Map;

import com.alibaba.fastjson.annotation.JSONField;
import com.google.common.collect.Maps;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 小程序带参码
 *
 * @author liugang
 * @since 2018/11/28 10:33
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatMiniParamCode extends WeChatMiniBaseCode
		implements Serializable {
	private static final long serialVersionUID = 7127786502959074388L;

	public WeChatMiniParamCode() {
		this.lineColor = Maps.newHashMap();
	}

	@JSONField(name = "scene")
	private String scene;
	@JSONField(name = "page")
	private String page;
	@JSONField(name = "width")
	private Integer width;
	@JSONField(name = "auto_color")
	private Boolean autoColor;
	@JSONField(name = "line_color")
	private Map<String, Integer> lineColor;
	@JSONField(name = "is_hyaline")
	private Boolean isHyaline;
}
