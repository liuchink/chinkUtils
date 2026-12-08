package com.liuchink.chinkutils.wechat.coupon.bean.coupon.base.advanced;


import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;

/**
 * 卡券高级信息-图文列表，显示在详情内页
 *
 * @author liuchink
 * @since 2018/7/17 9:28
 */
@Data
public class AdvancedInfoTextImageList  {
	@JSONField(name = "image_url")
	private String imageUrl;
	@JSONField(name = "text")
	private String text;
}
