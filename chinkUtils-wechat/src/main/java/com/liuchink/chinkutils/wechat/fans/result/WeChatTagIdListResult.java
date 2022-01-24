package com.liuchink.chinkutils.wechat.fans.result;

import java.util.List;

import com.alibaba.fastjson.annotation.JSONField;
import com.google.common.collect.Lists;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResult;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author liugang
 * @since 2018/1/7 21:45
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatTagIdListResult extends WeChatCommonResult {
	private static final long serialVersionUID = -4097096343683241891L;

	public WeChatTagIdListResult() {
		this.listTagId = Lists.newArrayList();
	}

	@JSONField(name = "tagid_list")
	private List<Integer> listTagId;

}
