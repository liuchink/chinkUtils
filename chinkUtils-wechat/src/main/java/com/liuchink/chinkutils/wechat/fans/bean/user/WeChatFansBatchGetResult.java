package com.liuchink.chinkutils.wechat.fans.bean.user;

import com.alibaba.fastjson.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResult;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.List;

/**
 * @author 刘钢
 * @since 2022/12/6 13:20
 */
@Data
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public class WeChatFansBatchGetResult extends WeChatCommonResult {
	@JSONField(name = "user_info_list")
	private List<WeChatFansBatchGetUserListResult> userInfoList;
}
