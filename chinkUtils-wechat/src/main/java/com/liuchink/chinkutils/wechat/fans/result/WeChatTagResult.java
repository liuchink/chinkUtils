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
public class WeChatTagResult extends WeChatCommonResult {
	private static final long serialVersionUID = 8157089107435072859L;

	public WeChatTagResult() {
		this.weChatTagResultTag = new WeChatTagResultTag();
		this.listWeChatTagResultTag = Lists.newArrayList();
	}

	@JSONField(name = "tag")
	private WeChatTagResultTag weChatTagResultTag;
	@JSONField(name = "tags")
	private List<WeChatTagResultTag> listWeChatTagResultTag;
}
