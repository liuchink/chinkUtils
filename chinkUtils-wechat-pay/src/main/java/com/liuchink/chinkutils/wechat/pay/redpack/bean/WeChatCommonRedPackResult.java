package com.liuchink.chinkutils.wechat.pay.redpack.bean;

import java.io.Serializable;

import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;

/**
 *
 * @author liugang
 * @since 2018/1/4 14:55
 */
@Data
public class WeChatCommonRedPackResult implements Serializable {
	private static final long serialVersionUID = 7221109071922467217L;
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
	@XStreamAlias("wxappid")
	private String wxAppId;
	@XStreamAlias("re_openid")
	private String reOpenId;
	@XStreamAlias("total_amount")
	private String totalAmount;
	@XStreamAlias("send_listid")
	private String sendListid;
}
