package com.liuchink.chinkutils.wechat.coupon.bean.member.create;

import com.alibaba.fastjson.annotation.JSONField;
import com.liuchink.chinkutils.wechat.coupon.bean.coupon.base.WeChatCouponBaseInfo;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 会员卡基础信息
 *
 * @author liugang
 * @since 2018/7/17 20:09
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class MemberCardBaseInfo extends WeChatCouponBaseInfo {
	private static final long serialVersionUID = 3408731307892211588L;

	public MemberCardBaseInfo() {
		this.memberCardBaseInfoPayInfo = new MemberCardBaseInfoPayInfo();
	}

	@JSONField(name = "need_push_on_view")
	private Boolean needPushOnView;
	@JSONField(name = "is_pay_and_qrcode")
	private Boolean isPayAndQrcode;
	@JSONField(name = "pay_info")
	private MemberCardBaseInfoPayInfo memberCardBaseInfoPayInfo;
	@JSONField(name = "activate_app_brand_user_name")
	private String activateAppBrandUserName;
	@JSONField(name = "activate_app_brand_pass")
	private String activateAppBrandPass;
}
