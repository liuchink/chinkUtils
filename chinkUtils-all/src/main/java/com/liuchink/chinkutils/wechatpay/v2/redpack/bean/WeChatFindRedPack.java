package com.liuchink.chinkutils.wechatpay.v2.redpack.bean;

import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;

/**
 * @author liuchink
 * @since 2017-10-13
 */
@Data
public class WeChatFindRedPack  {
	@XStreamAlias("nonce_str")
	private String nonceStr;
	@XStreamAlias("sign")
	private String sign;
	@XStreamAlias("mch_billno")
	private String mchBillNo;
	@XStreamAlias("mch_id")
	private String mchId;
	@XStreamAlias("appid")
	private String appId;
	@XStreamAlias("bill_type")
	private String billType;

}
