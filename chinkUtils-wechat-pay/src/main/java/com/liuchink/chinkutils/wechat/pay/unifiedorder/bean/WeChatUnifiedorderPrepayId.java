package com.liuchink.chinkutils.wechat.pay.unifiedorder.bean;

import java.io.Serializable;

import lombok.Data;

/**
 * @author liugang
 * @since 2019/4/24 10:37
 */
@Data
public class WeChatUnifiedorderPrepayId implements Serializable {
	private String timeStamp;
	private String nonceStr;
	private String packagePrepayId;
	private String signType;
	private String paySign;
}
