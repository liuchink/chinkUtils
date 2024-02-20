package com.liuchink.chinkutils.wechat.fans.bean.user;

import java.util.List;

import com.alibaba.fastjson2.annotation.JSONField;
import com.google.common.collect.Lists;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResponse;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author 刘钢
 * @since 2022/12/6 13:20
 */
@Data
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public class WeChatFansBatchGet extends WeChatCommonResponse {
	public WeChatFansBatchGet() {
		this.userList = Lists.newArrayList();
	}

	@JSONField(name = "user_list")
	private List<WeChatFansBatchGetUserList> userList;
}
