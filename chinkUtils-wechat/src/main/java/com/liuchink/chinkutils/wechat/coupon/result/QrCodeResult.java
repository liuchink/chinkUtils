package com.liuchink.chinkutils.wechat.coupon.result;

import com.alibaba.fastjson.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResult;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 惠券二维码返回
 *
 * @author liugang
 * @since 2018/6/29 10:45
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class QrCodeResult extends WeChatCommonResult {
	private static final long serialVersionUID = 8554394541680159960L;
	@JSONField(name = "ticket")
	private String ticket;
	@JSONField(name = "expire_seconds")
	private String expireSeconds;
	@JSONField(name = "url")
	private String url;
	@JSONField(name = "show_qrcode_url")
	private String showQrcodeUrl;

}
