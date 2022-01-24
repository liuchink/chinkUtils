package com.liuchink.chinkutils.wechat.pay.callback.bean;

import java.io.Serializable;

import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;

/**
 * @author liugang
 * @since 2018/1/7 21:45
 */
@Data
public class WeChatRefundNotificationResult implements Serializable {
	private static final long serialVersionUID = -1697463350711763913L;
	@XStreamAlias("return_code")
	private String returnCode;
	@XStreamAlias("return_msg")
	private String returnMsg;
	@XStreamAlias("appid")
	private String appId;
	@XStreamAlias("mch_id")
	private String mchId;
	@XStreamAlias("nonce_str")
	private String nonceStr;
	@XStreamAlias("req_info")
	private String reqInfo;
	@XStreamAlias("transaction_id")
	private String transactionId;
	@XStreamAlias("out_trade_no")
	private String outTradeNo;
	@XStreamAlias("refund_id")
	private String refundId;
	@XStreamAlias("out_refund_no")
	private String outRefundNo;
	@XStreamAlias("total_fee")
	private Integer totalFee;
	@XStreamAlias("settlement_total_fee")
	private Integer settlementTotalFee;
	@XStreamAlias("refund_fee")
	private Integer refundFee;
	@XStreamAlias("settlement_refund_fee")
	private Integer settlementRefundFee;
	@XStreamAlias("refund_status")
	private String refundStatus;
	@XStreamAlias("success_time")
	private String successTime;
	@XStreamAlias("refund_recv_accout")
	private String refundRecvAccout;
	@XStreamAlias("refund_account")
	private String refundAccount;
	@XStreamAlias("refund_request_source")
	private String refundRequestSource;
}
