package com.liuchink.chinkutils.wechat.material.result;


import com.alibaba.fastjson2.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResponse;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 微信素材返回结果集-临时素材
 *
 * @author liugang
 * @since 2017/12/22 13:23
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatMaterialTempResult extends WeChatCommonResponse {
	@JSONField(name = "type")
	private String type;
	@JSONField(name = "media_id")
	private String mediaId;
	@JSONField(name = "created_at")
	private String createdAt;
}
