package com.liuchink.chinkutils.wechat.material.result;

import java.util.List;

import com.alibaba.fastjson.annotation.JSONField;
import com.google.common.collect.Lists;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResult;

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
public class WeChatMaterialListResult extends WeChatCommonResult {
	private static final long serialVersionUID = -1894642398174974983L;

	public WeChatMaterialListResult() {
		this.listWeChatMaterialListResultItem = Lists.newArrayList();
	}

	@JSONField(name = "total_count")
	private String totalCount;
	@JSONField(name = "item_count")
	private String itemCount;
	@JSONField(name = "item")
	private List<WeChatMaterialListResultItem> listWeChatMaterialListResultItem;
}
