package com.liuchink.chinkutils.wechat.qrcode.bean;


import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;

/**
 * @author liuchink
 * @since 2018/1/7 21:45
 */
@Data
public class WeChatQrActionInfoScene {
	@JSONField(name = "scene_id")
	private String sceneId;
	@JSONField(name = "scene_str")
	private String sceneStr;
}
