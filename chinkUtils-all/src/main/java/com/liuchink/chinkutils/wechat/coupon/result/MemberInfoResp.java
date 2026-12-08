package com.liuchink.chinkutils.wechat.coupon.result;


import com.alibaba.fastjson2.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 *
 *
 * @author liuchink
 * @since 2018/1/4 13:09
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class MemberInfoResp extends WeChatCommonResp {

	public MemberInfoResp() {
		this.userInfo = new MemberInfoRespUserInfo();
	}

	@JSONField(name = "openid")
	private String openId;
	@JSONField(name = "nickname")
	private String nickname;
	@JSONField(name = "membership_number")
	private String memberShipNumber;
	@JSONField(name = "bonus")
	private String bonus;
	@JSONField(name = "sex")
	private String sex;
	@JSONField(name = "user_info")
	private MemberInfoRespUserInfo userInfo;
}
