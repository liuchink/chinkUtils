package com.liuchink.chinkutils.wechat.masssend.bean;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since 2018/12/4 13:56
 */
@Data
public class WeChatMassImage implements Serializable {
	private static final long serialVersionUID = 3922511735191831663L;
	@JSONField(name = "media_id")
	private String mediaId;
}
