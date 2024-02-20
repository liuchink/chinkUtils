package com.liuchink.chinkutils.wechat.mini.user.bean;


import com.alibaba.fastjson2.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResponse;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author liugang
 * @since 2021/12/28 10:59
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatMiniCheckEncryptedDataResult extends WeChatCommonResponse
		 {
	@JSONField(name = "vaild")
	private Boolean vaild;
	@JSONField(name = "create_time")
	private String createTime;
}
