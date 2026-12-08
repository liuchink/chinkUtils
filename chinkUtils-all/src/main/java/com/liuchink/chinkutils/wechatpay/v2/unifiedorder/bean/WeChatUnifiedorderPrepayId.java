package com.liuchink.chinkutils.wechatpay.v2.unifiedorder.bean;

import java.io.Serializable;

import lombok.Data;

/**
 * @author liuchink
 * @since 2019/4/24 10:37
 */
@Data
public class WeChatUnifiedorderPrepayId  {
	private String timeStamp;
	private String nonceStr;
	private String packagePrepayId;
	private String signType;
	private String paySign;
}
