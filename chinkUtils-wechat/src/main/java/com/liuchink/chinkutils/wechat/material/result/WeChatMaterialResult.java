package com.liuchink.chinkutils.wechat.material.result;

import com.alibaba.fastjson.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResult;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 微信素材返回结果集
 *
 * @author liugang
 * @since 2017/12/22 13:23
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatMaterialResult extends WeChatCommonResult {
	private static final long serialVersionUID = 4864027411817178260L;
	@JSONField(name = "media_id")
	private String mediaId;
	@JSONField(name = "url")
	private String url;
}
