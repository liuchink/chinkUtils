package com.liuchink.chinkutils.wechat.pay.unifiedorder.bean;

import java.io.Serializable;

import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;

/**
 * 微信统一订单
 *
 * @author liugang 2017-08-31
 */
@Data
public class WeChatUnifiedorder implements Serializable {
	private static final long serialVersionUID = 4564803690323004323L;
	@XStreamAlias("appid")
	private String appId;
	@XStreamAlias("mch_id")
	private String mchId;
	@XStreamAlias("device_info")
	private String deviceInfo;
	@XStreamAlias("nonce_str")
	private String nonceStr;
	@XStreamAlias("sign")
	private String sign;
	@XStreamAlias("sign_type")
	private String signType;
	@XStreamAlias("body")
	private String body;
	@XStreamAlias("detail")
	private String detail;
	@XStreamAlias("attach")
	private String attach;
	@XStreamAlias("notify_url")
	private String notifyUrl;
	@XStreamAlias("out_trade_no")
	private String outTradeNo;
	@XStreamAlias("fee_type")
	private String feeType;
	@XStreamAlias("total_fee")
	private Integer totalFee;
	@XStreamAlias("spbill_create_ip")
	private String spbillCreateIp;
	@XStreamAlias("time_start")
	private String timeStart;
	@XStreamAlias("time_expire")
	private String timeExpire;
	@XStreamAlias("goods_tag")
	private String goodsTag;
	@XStreamAlias("trade_type")
	private String tradeType;
	@XStreamAlias("product_id")
	private String productId;
	@XStreamAlias("limit_pay")
	private String limitPay;
	@XStreamAlias("openid")
	private String openId;
	@XStreamAlias("receipt")
	private String receipt;
	@XStreamAlias("scene_info")
	private String sceneInfo;

	public WeChatUnifiedorder() {
		this.tradeType = "JSAPI";
	}
}
