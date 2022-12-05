package com.liuchink.chinkutils.wechat.fans.bean.tag;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;
import lombok.ToString;

/**
 * @author 刘钢
 * @since 2022/12/5 15:30
 */
@Data
@ToString(callSuper = true)
public class WeChatUpdateTagReq {
	@JSONField(name = "tag")
	private WeChatUpdateTagIdReq weChatUpdateTagIdReq;
}
