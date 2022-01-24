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
public class WeChatTagListResult extends WeChatCommonResult {
	private static final long serialVersionUID = -6418223833004140539L;

	public WeChatTagListResult() {
		this.listWeChatTagResult = Lists.newArrayList();

	}

	@JSONField(name = "tag")
	private List<WeChatTagResult> listWeChatTagResult;
}
