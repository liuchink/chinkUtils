package com.liuchink.chinkutils.wechat.passivity.bean;

import java.io.Serializable;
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
public class WeChatPassivityNewsMsg implements Serializable {

	private static final long serialVersionUID = -4795329705689401045L;

	@JSONField(name = "articles")
	private List<WeChatPassivityNewsMsgArticle> listWeChatPassivityNewsMsgArticle;

	public WeChatPassivityNewsMsg() {
		this.listWeChatPassivityNewsMsgArticle = Lists.newArrayList();
	}
}
