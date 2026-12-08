package com.liuchink.chinkutils.wechatpay.v2.closeorder.bean;

import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;

/**
 * @author liuchink
 * @since 2018/7/26 17:21
 */
@Data
public class WeChatCloseOrder  {
	@XStreamAlias("appid")
	private String appId;
	@XStreamAlias("mch_id")
	private String mchId;
	@XStreamAlias("out_trade_no")
	private String outTradeNo;
	@XStreamAlias("nonce_str")
	private String nonceStr;
	@XStreamAlias("sign")
	private String sign;
	@XStreamAlias("sign_type")
	private String signType;
}
