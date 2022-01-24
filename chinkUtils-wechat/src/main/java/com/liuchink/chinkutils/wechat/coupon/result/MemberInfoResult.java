package com.liuchink.chinkutils.wechat.coupon.result;

import com.alibaba.fastjson.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResult;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 *
 *
 * @author liugang
 * @since 2018/1/4 13:09
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class MemberInfoResult extends WeChatCommonResult {
	private static final long serialVersionUID = 7296411975858653645L;

	public MemberInfoResult() {
		this.memberInfoResultUserInfo = new MemberInfoResultUserInfo();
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
	private MemberInfoResultUserInfo memberInfoResultUserInfo;
}
