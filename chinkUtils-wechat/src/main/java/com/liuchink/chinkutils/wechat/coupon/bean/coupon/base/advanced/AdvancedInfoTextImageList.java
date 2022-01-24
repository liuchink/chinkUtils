package com.liuchink.chinkutils.wechat.coupon.bean.coupon.base.advanced;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * 卡券高级信息-图文列表，显示在详情内页
 *
 * @author liugang
 * @since 2018/7/17 9:28
 */
@Data
public class AdvancedInfoTextImageList implements Serializable {
	private static final long serialVersionUID = -2047913812652107260L;
	@JSONField(name = "image_url")
	private String imageUrl;
	@JSONField(name = "text")
	private String text;
}
