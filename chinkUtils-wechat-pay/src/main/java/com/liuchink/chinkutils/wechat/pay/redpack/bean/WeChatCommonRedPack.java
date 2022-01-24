package com.liuchink.chinkutils.wechat.pay.redpack.bean;

import java.io.Serializable;

import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;

/**
 * 普通红包实体
 *
 * @author liugang
 * @since 2017-10-12
 */
@Data
public class WeChatCommonRedPack implements Serializable {
	private static final long serialVersionUID = 6355297544410936863L;
	@XStreamAlias("nonce_str")
	private String nonceStr;
	@XStreamAlias("sign")
	private String sign;
	@XStreamAlias("mch_billno")
	private String mchBillNo;
	@XStreamAlias("mch_id")
	private String mchId;
	@XStreamAlias("wxappid")
	private String wxAppId;
	@XStreamAlias("send_name")
	private String sendName;
	@XStreamAlias("re_openid")
	private String reOpenid;
	@XStreamAlias("total_amount")
	private String totalAmount;
	@XStreamAlias("total_num")
	private String totalNum;
	@XStreamAlias("wishing")
	private String wishing;
	@XStreamAlias("client_ip")
	private String clientIp;
	@XStreamAlias("act_name")
	private String actName;
	@XStreamAlias("remark")
	private String remark;
	@XStreamAlias("scene_id")
	private String sceneId;
	@XStreamAlias("risk_info")
	private String riskInfo;

}
