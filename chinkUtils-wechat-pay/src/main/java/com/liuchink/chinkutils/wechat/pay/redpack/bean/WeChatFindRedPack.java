package com.liuchink.chinkutils.wechat.pay.redpack.bean;

import java.io.Serializable;

import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;

/**
 * @author liugang
 * @since 2017-10-13
 */
@Data
public class WeChatFindRedPack implements Serializable {
	private static final long serialVersionUID = -8267103147474179013L;
	@XStreamAlias("nonce_str")
	private String nonceStr;
	@XStreamAlias("sign")
	private String sign;
	@XStreamAlias("mch_billno")
	private String mchBillNo;
	@XStreamAlias("mch_id")
	private String mchId;
	@XStreamAlias("appid")
	private String appId;
	@XStreamAlias("bill_type")
	private String billType;

}
