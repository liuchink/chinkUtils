package com.liuchink.chinkutils.wechat.pay.refund.bean;

import java.io.Serializable;

import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;

/**
 * @author liugang
 * @since 2018/1/7 21:45
 */
@Data
public class WeChatApplyRefund implements Serializable {
	private static final long serialVersionUID = 4966084693677129271L;
	@XStreamAlias("appid")
	private String appId;
	@XStreamAlias("mch_id")
	private String mchId;
	@XStreamAlias("nonce_str")
	private String nonceStr;
	@XStreamAlias("sign")
	private String sign;
	@XStreamAlias("sign_type")
	private String signType;
	@XStreamAlias("transaction_id")
	private String transactionId;
	@XStreamAlias("out_trade_no")
	private String outTradeNo;
	@XStreamAlias("out_refund_no")
	private String outRefundNo;
	@XStreamAlias("total_fee")
	private Integer totalFee;
	@XStreamAlias("refund_fee")
	private Integer refundFee;
	@XStreamAlias("refund_fee_type")
	private String refundFeeType;
	@XStreamAlias("refund_desc")
	private String refundDesc;
	@XStreamAlias("refund_account")
	private String refundAccount;
	@XStreamAlias("notify_url")
	private String notifyUrl;

}
