package com.liuchink.chinkutils.wechat.pay.refundquery.bean;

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
public class WeChatRefundQueryResult implements Serializable {
	private static final long serialVersionUID = -5706772921496105079L;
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
	@XStreamAlias("total_refund_count")
	private Integer totalRefundCount;
	@XStreamAlias("transaction_id")
	private String transactionId;
	@XStreamAlias("out_trade_no")
	private String outTradeNo;
	@XStreamAlias("total_fee")
	private String totalFee;
	@XStreamAlias("settlement_total_fee")
	private String settlementTotalFee;
	@XStreamAlias("fee_type")
	private String feeType;
	@XStreamAlias("cash_fee")
	private String cashFee;
	@XStreamAlias("refund_count")
	private Integer refundCount;
	@XStreamAlias("refund_fee")
	private Integer refundFee;
	/**
	 * 商户退款单号
	 */
	private List<String> listOutRefundNo;
	/**
	 * 微信退款单号
	 */
	private List<String> listRefundId;
	/**
	 * 退款渠道
	 */
	private List<String> listRefundChannel;
	/**
	 * 申请退款金额
	 */
	private List<Integer> listRefundFee;
	/**
	 * 退款金额
	 */
	private List<Integer> listSettlementRefundFee;
	/**
	 * 代金券类型
	 */
	private List<String> listCouponType;
	/**
	 * 总代金券退款金额
	 */
	private List<Integer> listCouponRefundFee;
	/**
	 * 退款代金券使用数量
	 */
	private List<Integer> listCouponRefundCount;
	/**
	 * 退款代金券ID
	 */
	private List<String> listCouponRefundId;
	/**
	 * 单个代金券退款金额
	 */
	private List<Integer> listCouponRefundFeeSingle;
	/**
	 * 退款状态
	 */
	private List<String> listRefundStatus;
	/**
	 * 退款资金来源
	 */
	private List<String> listRefundAccount;
	/**
	 * 退款入账账户
	 */
	private List<String> listRefundRecvAccout;
	/**
	 * 退款成功时间
	 */
	private List<String> listRefundSuccessTime;

	public WeChatRefundQueryResult() {
		this.listOutRefundNo = Lists.newArrayList();
		this.listRefundId = Lists.newArrayList();
		this.listRefundChannel = Lists.newArrayList();
		this.listRefundFee = Lists.newArrayList();
		this.listSettlementRefundFee = Lists.newArrayList();
		this.listCouponRefundFee = Lists.newArrayList();
		this.listCouponRefundCount = Lists.newArrayList();
		this.listCouponRefundId = Lists.newArrayList();
		this.listCouponRefundFeeSingle = Lists.newArrayList();
		this.listRefundStatus = Lists.newArrayList();
		this.listRefundAccount = Lists.newArrayList();
		this.listRefundRecvAccout = Lists.newArrayList();
		this.listRefundSuccessTime = Lists.newArrayList();
	}
}
