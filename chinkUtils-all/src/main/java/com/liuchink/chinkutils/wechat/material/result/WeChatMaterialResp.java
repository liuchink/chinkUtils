package com.liuchink.chinkutils.wechat.material.result;


import com.alibaba.fastjson2.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 微信素材返回结果集
 *
 * @author liuchink
 * @since 2017/12/22 13:23
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatMaterialResp extends WeChatCommonResp {
	@JSONField(name = "media_id")
	private String mediaId;
	@JSONField(name = "url")
	private String url;
}
