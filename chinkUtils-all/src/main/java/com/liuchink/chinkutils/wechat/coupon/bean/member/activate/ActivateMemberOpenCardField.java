package com.liuchink.chinkutils.wechat.coupon.bean.member.activate;


import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;

/**
 * @author liuchink
 * @since 2018/7/18 16:49
 */
@Data
public class ActivateMemberOpenCardField {

	public ActivateMemberOpenCardField() {
		this.serviceStatement = new ActivateMemberServiceStatement();
		this.bindOldCard = new ActivateMemberBindOldCard();
		this.requiredForm = new ActivateMemberRequiredForm();
	}

	@JSONField(name = "card_id")
	private String cardId;
	@JSONField(name = "service_statement")
	private ActivateMemberServiceStatement serviceStatement;
	@JSONField(name = "bind_old_card")
	private ActivateMemberBindOldCard bindOldCard;
	@JSONField(name = "required_form")
	private ActivateMemberRequiredForm requiredForm;
}
