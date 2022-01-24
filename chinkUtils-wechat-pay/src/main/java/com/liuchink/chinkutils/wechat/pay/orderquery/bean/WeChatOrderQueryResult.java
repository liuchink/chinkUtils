package com.liuchink.chinkutils.wechat.pay.orderquery.bean;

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
public class WeChatOrderQueryResult implements Serializable {
	private static final long serialVersionUID = 4150358934787913685L;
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
	@XStreamAlias("sign")
	private String sign;
	@XStreamAlias("result_code")
	private String resultCode;
	@XStreamAlias("err_code")
	private String errCode;
	@XStreamAlias("err_code_des")
	private String errCodeDes;
	@XStreamAlias("device_info")
	private String deviceInfo;
	@XStreamAlias("openid")
	private String openId;
	@XStreamAlias("is_subscribe")
	private String isSubscribe;
	@XStreamAlias("trade_type")
	private String tradeType;
	@XStreamAlias("trade_state")
	private String tradeState;
	@XStreamAlias("bank_type")
	private String bankType;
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
	@XStreamAlias("coupon_fee")
	private Integer couponFee;
	@XStreamAlias("coupon_count")
	private Integer couponCount;
	private List<String> listCouponType;
	private List<String> listCouponId;
	private List<Integer> listCouponFee;
	@XStreamAlias("transaction_id")
	private String transactionId;
	@XStreamAlias("out_trade_no")
	private String outTradeNo;
	@XStreamAlias("attach")
	private String attach;
	@XStreamAlias("time_end")
	private String timeEnd;
	@XStreamAlias("trade_state_desc")
	private String tradeStateDesc;

	public WeChatOrderQueryResult() {
		this.listCouponType = Lists.newArrayList();
		this.listCouponId = Lists.newArrayList();
		this.listCouponFee = Lists.newArrayList();
	}
}
