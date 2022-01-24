package com.liuchink.chinkutils.wechat.mini.qrcode.bean;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 小程序二维码
 *
 * @author liugang
 * @since 2018/11/28 10:33
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatMiniQrCode extends WeChatMiniBaseCode
		implements Serializable {
	private static final long serialVersionUID = 1519373271825823748L;
	@JSONField(name = "path")
	private String path;
	@JSONField(name = "width")
	private Integer width;
}
