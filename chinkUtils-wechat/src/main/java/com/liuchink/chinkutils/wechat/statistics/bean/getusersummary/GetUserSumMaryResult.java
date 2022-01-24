package com.liuchink.chinkutils.wechat.statistics.bean.getusersummary;

import java.util.List;

import com.alibaba.fastjson.annotation.JSONField;
import com.google.common.collect.Lists;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResult;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 获取用户增减数据
 *
 * @author liugang
 * @since 2018/5/2 16:11
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class GetUserSumMaryResult extends WeChatCommonResult {
	private static final long serialVersionUID = -6866952022613723808L;

	public GetUserSumMaryResult() {
		this.listGetUserSumMaryResultList = Lists.newArrayList();
	}

	@JSONField(name = "list")
	private List<GetUserSumMaryResultList> listGetUserSumMaryResultList;

}
