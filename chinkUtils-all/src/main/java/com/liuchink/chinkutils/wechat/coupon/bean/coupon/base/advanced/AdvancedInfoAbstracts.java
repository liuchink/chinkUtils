package com.liuchink.chinkutils.wechat.coupon.bean.coupon.base.advanced;

import java.util.List;

import com.alibaba.fastjson2.annotation.JSONField;
import com.google.common.collect.Lists;

import lombok.Data;

/**
 * 卡券高级信息-封面摘要结构体名称
 *
 * @author liuchink
 * @since 2018/7/17 9:25
 */
@Data
public class AdvancedInfoAbstracts  {
	@JSONField(name = "abstract")
	private String abstracts;
	@JSONField(name = "icon_url_list")
	private List<String> iconUrlList;

	public AdvancedInfoAbstracts() {
		this.iconUrlList = Lists.newArrayList();
	}
}
