package com.liuchink.chinkutils.wechat.material.result;


import com.alibaba.fastjson2.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResponse;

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
public class WeChatMaterialUrlResult extends WeChatCommonResponse {
	@JSONField(name = "url")
	private String url;
}
