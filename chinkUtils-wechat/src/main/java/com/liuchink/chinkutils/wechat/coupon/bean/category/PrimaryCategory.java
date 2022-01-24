package com.liuchink.chinkutils.wechat.coupon.bean.category;

import java.io.Serializable;
import java.util.List;

import com.alibaba.fastjson.annotation.JSONField;
import com.google.common.collect.Lists;

import lombok.Data;

/**
 * @author liugang
 * @since 2018/7/19 17:10
 */
@Data
public class PrimaryCategory implements Serializable {
	private static final long serialVersionUID = -924092327456440049L;
	@JSONField(name = "primary_category_id")
	private String primaryCategoryId;
	@JSONField(name = "category_name")
	private String categoryName;
	@JSONField(name = "secondary_category")
	private List<SecondaryCategory> listSecondaryCategory;

	public PrimaryCategory() {
		this.listSecondaryCategory = Lists.newArrayList();
	}
}
