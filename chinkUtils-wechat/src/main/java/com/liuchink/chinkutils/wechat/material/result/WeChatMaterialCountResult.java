package com.liuchink.chinkutils.wechat.material.result;

import com.alibaba.fastjson.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResult;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author liugang
 * @since 2019/4/26 11:52
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatMaterialCountResult extends WeChatCommonResult {
	private static final long serialVersionUID = 9178132116461999539L;
	@JSONField(name = "voice_count")
	private String voiceCount;
	@JSONField(name = "video_count")
	private String videoCount;
	@JSONField(name = "image_count")
	private String imageCount;
	@JSONField(name = "news_count")
	private String newsCount;
}
