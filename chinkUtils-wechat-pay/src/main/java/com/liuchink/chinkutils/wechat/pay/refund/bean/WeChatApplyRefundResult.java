package com.liuchink.chinkutils.wechat.pay.refund.bean;

import java.io.Serializable;
import java.util.List;

import com.google.common.collect.Lists;
import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;

/**
 * @author liugang
 * @since 2018/1/7 21:45
 */
@Data
public class WeChatApplyRefundResult implements Serializable {
	private static final long serialVersionUID = -7556126980633813309L;
	@XStreamAlias("return_code")
	private String returnCode;
	@XStreamAlias("return_msg")
	private String returnMsg;
	@XStreamAlias("result_code")
	private String resultCode;
	@XStreamAlias("err_code")
	private String errCode;
	@XStreamAlias("err_code_des")
	private String errCodeDes;
	@XStreamAlias("appid")
	private String appId;
	@XStreamAlias("mch_id")
	private String mchId;
	@XStreamAlias("nonce_str")
	private String nonceStr;
	@XStreamAlias("sign")
	private String sign;
	@XStreamAlias("transaction_id")
	private String transactionId;
	@XStreamAlias("out_trade_no")
	private String outTradeNo;
	@XStreamAlias("out_refund_no")
	private String outRefundNo;
	@XStreamAlias("refund_id")
	private String refundId;
	@XStreamAlias("refund_fee")
	private Integer refundFee;
	@XStreamAlias("settlement_refund_fee")
	private Integer settlementRefundFee;
	@XStreamAlias("total_fee")
	private Integer totalFee;
	@XStreamAlias("settlement_total_fee")
	private Integer settlementTotalFee;
	@XStreamAlias("fee_type")
	private String feeType;
	@XStreamAlias("cash_fee")
	private Integer cashFee;
	@XStreamAlias("cash_fee_type")
	private String cashFeeType;
	@XStreamAlias("cash_refund_fee")
	private Integer cashRefundFee;
	private List<String> listCouponType;
	@XStreamAlias("coupon_refund_fee")
	private String couponRefundFee;
	private List<Integer> listCouponRefundFee;
	@XStreamAlias("coupon_refund_count")
	private Integer couponRefundCount;
	private List<String> listCouponRefundId;

	public WeChatApplyRefundResult() {
		this.listCouponRefundFee = Lists.newArrayList();
		this.listCouponRefundId = Lists.newArrayList();
		this.listCouponType = Lists.newArrayList();
	}
}
