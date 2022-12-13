package com.liuchink.chinkutils.wechat.passivity.bean;

import java.util.List;

import com.alibaba.fastjson.annotation.JSONField;
import com.google.common.collect.Lists;

import lombok.Data;

/**
 * 图文消息（点击跳转到外链）
 *
 * @author liugang
 * @since 2018/9/6 14:57
 */
@Data
public class WeChatPassivityNewsMsg  {


	@JSONField(name = "articles")
	private List<WeChatPassivityNewsMsgArticle> articles;

	public WeChatPassivityNewsMsg() {
		this.articles = Lists.newArrayList();
	}
}
