package com.liuchink.chinkutils.wechat.passivity.bean;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since 2018/9/6 14:59
 */
@Data
public class WeChatPassivityNewsMsgArticle implements Serializable {

	private static final long serialVersionUID = -6469131031701508798L;
	@JSONField(name = "title")
	private String title;
	@JSONField(name = "description")
	private String description;
	@JSONField(name = "url")
	private String url;
	@JSONField(name = "picurl")
	private String picurl;
}
