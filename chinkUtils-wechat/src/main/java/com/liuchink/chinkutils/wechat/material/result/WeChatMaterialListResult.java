package com.liuchink.chinkutils.wechat.material.result;

import java.util.List;

import com.alibaba.fastjson2.annotation.JSONField;
import com.google.common.collect.Lists;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResponse;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author liugang
 * @since 2019/4/26 9:20
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatMaterialListResult extends WeChatCommonResponse {

	public WeChatMaterialListResult() {
		this.item = Lists.newArrayList();
	}

	@JSONField(name = "total_count")
	private String totalCount;
	@JSONField(name = "item_count")
	private String itemCount;
	@JSONField(name = "item")
	private List<WeChatMaterialListResultItem> item;
}
