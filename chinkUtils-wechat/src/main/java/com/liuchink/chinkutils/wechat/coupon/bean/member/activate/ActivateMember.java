package com.liuchink.chinkutils.wechat.coupon.bean.member.activate;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since 2019/7/1 21:44
 */
@Data
public class ActivateMember implements Serializable {
	private static final long serialVersionUID = -3444940893576908913L;
	@JSONField(name = "membership_number")
	private String membershipNumber;
	@JSONField(name = "code")
	private String code;
	@JSONField(name = "card_id")
	private String cardId;
	@JSONField(name = "background_pic_url")
	private String backgroundPicUrl;
	@JSONField(name = "activate_begin_time")
	private Integer activateBeginTime;
	@JSONField(name = "activate_end_time")
	private Integer activateEndTime;
	@JSONField(name = "init_bonus")
	private int initBonus;
	@JSONField(name = "init_bonus_record")
	private String initBonusRecord;
	@JSONField(name = "init_balance")
	private Integer initBalance;
	@JSONField(name = "init_custom_field_value1")
	private String initCustomFieldValue1;
	@JSONField(name = "init_custom_field_value2")
	private String initCustomFieldValue2;
	@JSONField(name = "init_custom_field_value3")
	private String initCustomFieldValue3;
}
