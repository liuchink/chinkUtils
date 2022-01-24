package com.liuchink.chinkutils.wechat.customerservice.bean;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * 客服账号
 *
 * @author liugang
 * @since  2018/6/2711:47
 */
@Data
public class WeChatKfAccount implements Serializable {
	private static final long serialVersionUID = -5234205740583440523L;
	@JSONField(name = "kf_account")
	private String kfAccount;
	@JSONField(name = "nickname")
	private String nickName;
	@JSONField(name = "invite_wx")
	private String inviteWx;
	@JSONField(name = "media")
	private String media;
	@JSONField(name = "openid")
	private String openId;

}
