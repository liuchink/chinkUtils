package com.liuchink.chinkutils.wechat.pay.unifiedorder.bean;

import java.io.Serializable;

import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;

/**
 * 统一订单请求结果
 *
 * @author liugang
 * @since 2019/4/16 21:00
 */
@Data
public class WeChatUnifiedorderResult implements Serializable {

	private static final long serialVersionUID = 7713209076543086227L;
	@XStreamAlias("return_code")
	private String returnCode;
	@XStreamAlias("return_msg")
	private String returnMsg;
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
	@XStreamAlias("result_code")
	private String resultCode;
	@XStreamAlias("err_code")
	private String errCode;
	@XStreamAlias("err_code_des")
	private String errCodeDes;
	@XStreamAlias("trade_type")
	private String tradeType;
	@XStreamAlias("prepay_id")
	private String prepayId;
	private WeChatUnifiedorderPrepayId weChatUnifiedorderPrepayId;

	public WeChatUnifiedorderResult() {
		this.weChatUnifiedorderPrepayId = new WeChatUnifiedorderPrepayId();
	}
}
