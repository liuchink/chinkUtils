package com.liuchink.chinkutils.wechat.fans.bean;

import java.util.List;

import com.alibaba.fastjson.annotation.JSONField;
import com.google.common.collect.Lists;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResult;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 微信粉丝信息结果集
 *
 * @author liugang
 * @since 2017-06-03 10:16
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatFansInfoList extends WeChatCommonResult {
	private static final long serialVersionUID = -830001545802010686L;

	public WeChatFansInfoList() {
		this.listWeChatFansInfo = Lists.newArrayList();
	}

	@JSONField(name = "user_info_list")
	private List<WeChatFansInfo> listWeChatFansInfo;
}
