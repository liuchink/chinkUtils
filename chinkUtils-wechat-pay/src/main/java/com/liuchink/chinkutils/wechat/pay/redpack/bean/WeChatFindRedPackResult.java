package com.liuchink.chinkutils.wechat.pay.redpack.bean;

import java.io.Serializable;

import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;

/**
 * @author liugang
 * @since 2017-10-13
 */
@Data
public class WeChatFindRedPackResult implements Serializable {
	private static final long serialVersionUID = -497858926909037687L;
	@XStreamAlias("return_code")
	private String returnCode;
	@XStreamAlias("return_msg")
	private String returnMsg;
	private String sign;
	@XStreamAlias("result_code")
	private String resultCode;
	@XStreamAlias("err_code")
	private String errCode;
	@XStreamAlias("err_code_des")
	private String errCodeDes;
	@XStreamAlias("mch_billno")
	private String mchBillNo;
	@XStreamAlias("mch_id")
	private String mchId;
	@XStreamAlias("detail_id")
	private String detailId;
	@XStreamAlias("status")
	private String status;
	@XStreamAlias("send_type")
	private String sendType;
	@XStreamAlias("hb_type")
	private String hbType;
	@XStreamAlias("total_num")
	private String totalNum;
	@XStreamAlias("total_amount")
	private String totalAmount;
	@XStreamAlias("reason")
	private String reason;
	@XStreamAlias("send_time")
	private String sendTime;
	@XStreamAlias("refund_time")
	private String refundTime;
	@XStreamAlias("refund_amount")
	private String refundAmount;
	@XStreamAlias("wishing")
	private String wishing;
	@XStreamAlias("remark")
	private String remark;
	@XStreamAlias("act_name")
	private String actName;
	@XStreamAlias("hblist")
	private String hbList;
	@XStreamAlias("openid")
	private String openId;
	@XStreamAlias("amount")
	private String amount;
	@XStreamAlias("rcv_time")
	private String rcvTime;

}
