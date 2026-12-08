package com.liuchink.chinkutils.wechat.coupon.bean.member.create;


import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;

/**
 * 会员卡信息
 *
 * @author liuchink
 * @since 2018/7/17 19:51
 */
@Data
public class MemberCard {

	public MemberCard() {
		this.baseInfo = new MemberCardBaseInfo();
		this.customField1 = new MemberCardCustomField();
		this.customField2 = new MemberCardCustomField();
		this.customField3 = new MemberCardCustomField();
		this.customCell1 = new MemberCardCustomCell();
		this.customCell2 = new MemberCardCustomCell();
		this.bonusRule = new MemberCardBonusRule();
	}

	@JSONField(name = "background_pic_url")
	private String backgroundPicUrl;
	@JSONField(name = "base_info")
	private MemberCardBaseInfo baseInfo;
	@JSONField(name = "advanced_info")
	private MemberCardAdvancedInfo advancedInfo;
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
	private MemberCardCustomField customField1;
	@JSONField(name = "custom_field2")
	private MemberCardCustomField customField2;
	@JSONField(name = "custom_field3")
	private MemberCardCustomField customField3;
	@JSONField(name = "bonus_cleared")
	private String bonusCleared;
	@JSONField(name = "bonus_rules")
	private String bonusRules;
	@JSONField(name = "balance_rules")
	private String balanceRules;
	@JSONField(name = "activate_url")
	private String activateUrl;
	@JSONField(name = "custom_cell1")
	private MemberCardCustomCell customCell1;
	@JSONField(name = "custom_cell2")
	private MemberCardCustomCell customCell2;
	@JSONField(name = "bonus_rule")
	private MemberCardBonusRule bonusRule;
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
