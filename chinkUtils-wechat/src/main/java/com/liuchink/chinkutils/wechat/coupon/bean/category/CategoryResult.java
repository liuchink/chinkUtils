package com.liuchink.chinkutils.wechat.coupon.bean.category;

import java.util.List;

import com.alibaba.fastjson2.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResponse;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 卡券类目
 *
 * @author liugang
 * @since 2018/7/19 17:08
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class CategoryResult extends WeChatCommonResponse {
	@JSONField(name = "category")
	private List<PrimaryCategoryResult> listPrimaryCategory;
}