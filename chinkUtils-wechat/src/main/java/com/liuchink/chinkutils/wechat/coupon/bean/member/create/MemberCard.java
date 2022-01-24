package com.liuchink.chinkutils.wechat.coupon.bean.member.create;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * 会员卡信息
 *
 * @author liugang
 * @since 2018/7/17 19:51
 */
@Data
public class MemberCard implements Serializable {
	private static final long serialVersionUID = -4270243288272004863L;

	public MemberCard() {
		this.memberCardBaseInfo = new MemberCardBaseInfo();
		this.memberCardCustomField1 = new MemberCardCustomField();
		this.memberCardCustomField2 = new MemberCardCustomField();
		this.memberCardCustomField3 = new MemberCardCustomField();
		this.memberCardCustomCell1 = new MemberCardCustomCell();
		this.memberCardCustomCell2 = new MemberCardCustomCell();
		this.memberCardBonusRule = new MemberCardBonusRule();
	}

	@JSONField(name = "background_pic_url")
	private String backgroundPicUrl;
	@JSONField(name = "base_info")
	private MemberCardBaseInfo memberCardBaseInfo;
	@JSONField(name = "advanced_info")
	private MemberCardAdvancedInfo memberCardAdvancedInfo;
	@JSONField(name = "supply_bonus")
	private Boolean supplyBonus;
	@JSONField(name = "supply_balance")
	private Boolean supplyBalance;
	@JSONField(name = "prerogative")
	private String prerogative;
	@JSONField(name = "auto_activate")
	private Boolean autoActivate;
	@JSONField(name = "wx_activate")
	private Boolean wxActivate;
	@JSONField(name = "custom_field1")
	private MemberCardCustomField memberCardCustomField1;
	@JSONField(name = "custom_field2")
	private MemberCardCustomField memberCardCustomField2;
	@JSONField(name = "custom_field3")
	private MemberCardCustomField memberCardCustomField3;
	@JSONField(name = "bonus_cleared")
	private String bonusCleared;
	@JSONField(name = "bonus_rules")
	private String bonusRules;
	@JSONField(name = "balance_rules")
	private String balanceRules;
	@JSONField(name = "activate_url")
	private String activateUrl;
	@JSONField(name = "custom_cell1")
	private MemberCardCustomCell memberCardCustomCell1;
	@JSONField(name = "custom_cell2")
	private MemberCardCustomCell memberCardCustomCell2;
	@JSONField(name = "bonus_rule")
	private MemberCardBonusRule memberCardBonusRule;
	@JSONField(name = "discount")
	private Integer discount;
	@JSONField(name = "bonus_app_brand_user_name")
	private String bonusAppBrandUserName;
	@JSONField(name = "bonus_app_brand_pass")
	private String bonusAppBrandPass;
	@JSONField(name = "balance_app_brand_user_name")
	private String balanceAppBrandUserName;
	@JSONField(name = "balance_app_brand_pass")
	private String balanceAppBrandPass;
}
