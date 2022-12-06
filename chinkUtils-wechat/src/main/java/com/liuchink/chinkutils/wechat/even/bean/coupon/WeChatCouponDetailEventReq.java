package com.liuchink.chinkutils.wechat.even.bean.coupon;

import com.liuchink.chinkutils.wechat.even.bean.base.WeChatBaseEventReq;
import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 券点流水详情事件
 *
 * @author liugang
 * @since 2019/4/24 22:33
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatCouponDetailEventReq extends WeChatBaseEventReq {
	private static final long serialVersionUID = 8553515947888153784L;
	@XStreamAlias("OrderId")
	private String orderId;
	@XStreamAlias("Status")
	private String status;
	@XStreamAlias("CreateOrderTime")
	private Integer createOrderTime;
	@XStreamAlias("PayFinishTime")
	private Integer payFinishTime;
	@XStreamAlias("Desc")
	private String desc;
	@XStreamAlias("FreeCoinCount")
	private String freeCoinCount;
	@XStreamAlias("PayCoinCount")
	private String payCoinCount;
	@XStreamAlias("RefundFreeCoinCount")
	private String refundFreeCoinCount;
	@XStreamAlias("RefundPayCoinCount")
	private String refundPayCoinCount;
	@XStreamAlias("OrderType")
	private String orderType;
	@XStreamAlias("Memo")
	private String memo;
	@XStreamAlias("ReceiptInfo")
	private String receiptInfo;
}
