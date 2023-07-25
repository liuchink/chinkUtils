package com.liuchink.chinkutils.wechat.coupon.bean.category;

import java.util.List;

import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since 2018/7/19 17:14
 */
@Data
public class SecondaryCategoryResult  {
	@JSONField(name = "secondary_category_id")
	private String secondaryCategoryId;
	@JSONField(name = "category_name")
	private String categoryName;
	@JSONField(name = "can_choose_prepaid_card")
	private String canChoosePrepaidCard;
	@JSONField(name = "need_qualification_stuffs")
	private List<String> needQualificationStuffs;
	@JSONField(name = "can_choose_payment_card")
	private String canChoosePaymentCard;
}
