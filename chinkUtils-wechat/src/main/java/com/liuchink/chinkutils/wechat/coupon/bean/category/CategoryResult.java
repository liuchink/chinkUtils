package com.liuchink.chinkutils.wechat.coupon.bean.category;

import java.util.List;

import com.alibaba.fastjson.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResult;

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
public class CategoryResult extends WeChatCommonResult {
	private static final long serialVersionUID = 1764393041057723494L;
	@JSONField(name = "category")
	private List<PrimaryCategory> listPrimaryCategory;
}
