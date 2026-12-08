package com.liuchink.chinkutils.wechat.coupon.bean.coupon.base;

import java.util.List;

import com.alibaba.fastjson2.annotation.JSONField;
import com.google.common.collect.Lists;
import com.liuchink.chinkutils.wechat.coupon.bean.coupon.base.advanced.AdvancedInfoAbstracts;
import com.liuchink.chinkutils.wechat.coupon.bean.coupon.base.advanced.AdvancedInfoTextImageList;
import com.liuchink.chinkutils.wechat.coupon.bean.coupon.base.advanced.AdvancedInfoTimeLimit;
import com.liuchink.chinkutils.wechat.coupon.bean.coupon.base.advanced.AdvancedInfoUseCondition;

import lombok.Data;

/**
 * 卡券高级信息
 *
 * @author liuchink
 * @since 2018/7/17 9:17
 */
@Data
public class WeChatCouponAdvancedInfo  {

	public WeChatCouponAdvancedInfo() {
		this.advancedInfoUseCondition = new AdvancedInfoUseCondition();
		this.advancedInfoAbstracts = new AdvancedInfoAbstracts();
		this.listAdvancedInfoTextImageList = Lists.newArrayList();
		this.listAdvancedInfoTimeLimit = Lists.newArrayList();
		this.listBusinessService = Lists.newArrayList();
	}

	@JSONField(name = "advanced_info")
	private String advancedInfo;
	@JSONField(name = "use_condition")
	private AdvancedInfoUseCondition advancedInfoUseCondition;
	@JSONField(name = "abstract")
	private AdvancedInfoAbstracts advancedInfoAbstracts;
	@JSONField(name = "text_image_list")
	private List<AdvancedInfoTextImageList> listAdvancedInfoTextImageList;
	@JSONField(name = "time_limit")
	private List<AdvancedInfoTimeLimit> listAdvancedInfoTimeLimit;
	@JSONField(name = "business_service")
	private List<String> listBusinessService;
}
