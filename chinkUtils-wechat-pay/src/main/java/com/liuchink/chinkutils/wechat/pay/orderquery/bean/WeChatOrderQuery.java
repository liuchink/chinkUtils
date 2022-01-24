package com.liuchink.chinkutils.wechat.pay.orderquery.bean;

import java.io.Serializable;

import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;

/**
 * 微信支付-订单查询
 *
 * @author liugang 2017-09-01
 */
@Data
public class WeChatOrderQuery implements Serializable {
	private static final long serialVersionUID = 1524922708564920546L;
	@XStreamAlias("appid")
	private String appId;
	@XStreamAlias("mch_id")
	private String mchId;
	@XStreamAlias("transaction_id")
	private String transactionId;
	@XStreamAlias("out_trade_no")
	private String outTradeNo;
	@XStreamAlias("nonce_str")
	private String nonceStr;
	@XStreamAlias("sign")
	private String sign;
	@XStreamAlias("sign_type")
	private String signType;

}
