package com.liuchink.chinkutils.wechat.pay.closeorder.bean;

import java.io.Serializable;

import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;

/**
 * @author liugang
 * @since 2018/7/26 17:21
 */
@Data
public class WeChatCloseOrder implements Serializable {
	private static final long serialVersionUID = -5408400176012794353L;
	@XStreamAlias("appid")
	private String appId;
	@XStreamAlias("mch_id")
	private String mchId;
	@XStreamAlias("out_trade_no")
	private String outTradeNo;
	@XStreamAlias("nonce_str")
	private String nonceStr;
	@XStreamAlias("sign")
	private String sign;
	@XStreamAlias("sign_type")
	private String signType;
}
