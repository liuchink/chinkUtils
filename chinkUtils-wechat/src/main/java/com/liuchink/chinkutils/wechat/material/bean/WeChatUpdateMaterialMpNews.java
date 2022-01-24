package com.liuchink.chinkutils.wechat.material.bean;

import java.io.Serializable;
import java.util.List;

import com.alibaba.fastjson.annotation.JSONField;
import com.google.common.collect.Lists;

import lombok.Data;

/**
 * @author liugang
 * @since 2019/4/26 13:02
 */
@Data
public class WeChatUpdateMaterialMpNews implements Serializable {
	private static final long serialVersionUID = 6692187474583619094L;
	@JSONField(name = "media_id")
	private String mediaId;
	@JSONField(name = "index")
	private String index;
	@JSONField(name = "articles")
	List<WeChatUpdateMaterialMpNewsArticle> listWeChatUpdateMaterialMpNewsArticle;

	public WeChatUpdateMaterialMpNews() {
		this.listWeChatUpdateMaterialMpNewsArticle = Lists.newArrayList();
	}
}
