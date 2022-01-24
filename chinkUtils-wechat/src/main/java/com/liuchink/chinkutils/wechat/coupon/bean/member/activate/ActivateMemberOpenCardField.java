package com.liuchink.chinkutils.wechat.coupon.bean.member.activate;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since 2018/7/18 16:49
 */
@Data
public class ActivateMemberOpenCardField implements Serializable {
	private static final long serialVersionUID = 4606230585566014120L;

	public ActivateMemberOpenCardField() {
		this.activateMemberServiceStatement = new ActivateMemberServiceStatement();
		this.activateMemberBindOldCard = new ActivateMemberBindOldCard();
		this.activateMemberRequiredForm = new ActivateMemberRequiredForm();
	}

	@JSONField(name = "card_id")
	private String cardId;
	@JSONField(name = "service_statement")
	private ActivateMemberServiceStatement activateMemberServiceStatement;
	@JSONField(name = "bind_old_card")
	private ActivateMemberBindOldCard activateMemberBindOldCard;
	@JSONField(name = "required_form")
	private ActivateMemberRequiredForm activateMemberRequiredForm;
}
