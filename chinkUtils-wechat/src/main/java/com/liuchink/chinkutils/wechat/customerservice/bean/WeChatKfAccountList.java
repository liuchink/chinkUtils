package com.liuchink.chinkutils.wechat.customerservice.bean;


import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;

/**
 * KfAccountList
 *
 * @author liugang
 * @since 2018/6/29 15:30
 */
@Data
public class WeChatKfAccountList  {
	@JSONField(name = "kf_account")
	private String kfAccount;
	@JSONField(name = "kf_headimgurl")
	private String kfHeadImgUrl;
	@JSONField(name = "kf_id")
	private String kfId;
	@JSONField(name = "kf_nick")
	private String kfNick;
	@JSONField(name = "kf_wx")
	private String kfWx;
	@JSONField(name = "invite_wx")
	private String inviteWx;
	@JSONField(name = "invite_expire_time")
	private String inviteExpireTime;
	@JSONField(name = "invite_status")
	private String inviteStatus;

}
