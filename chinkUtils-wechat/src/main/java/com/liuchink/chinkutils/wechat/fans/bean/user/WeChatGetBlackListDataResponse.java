package com.liuchink.chinkutils.wechat.fans.bean.user;

import java.util.List;

import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;

/**
 * @author 刘钢
 * @since 2022/12/6 13:20
 */
@Data
public class WeChatGetBlackListDataResponse {
	@JSONField(name = "openid")
	private List<String> listOpenId;
}
