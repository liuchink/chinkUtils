package com.liuchink.chinkutils.wechat.statistics.bean.getusersharehour;

import java.util.List;

import com.alibaba.fastjson.annotation.JSONField;
import com.google.common.collect.Lists;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResult;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 获取图文分享转发每日数据
 *
 * @author liugang
 * @since 2018/5/3 14:16
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class GetUserShareHourResult extends WeChatCommonResult {
	private static final long serialVersionUID = 5722112386186294025L;

	public GetUserShareHourResult() {
		this.listGetUserShareHourResultList = Lists.newArrayList();
	}

	@JSONField(name = "list")
	private List<GetUserShareHourResultList> listGetUserShareHourResultList;

}
