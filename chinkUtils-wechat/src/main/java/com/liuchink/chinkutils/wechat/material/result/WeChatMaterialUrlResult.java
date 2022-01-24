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
public class WeChatMaterialUrlResult extends WeChatCommonResult {
	private static final long serialVersionUID = 2231276273171579809L;
	@JSONField(name = "url")
	private String url;
}
