package com.liuchink.chinkutils.wechat.statistics.bean.getusercumulate;

import java.util.List;

import com.alibaba.fastjson.annotation.JSONField;
import com.google.common.collect.Lists;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResult;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 获取累计用户数据
 *
 * @author liugang
 * @since 2018/5/2 16:11
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class GetUserCumulateResult extends WeChatCommonResult {
	private static final long serialVersionUID = 4196886672871336187L;

	public GetUserCumulateResult() {
		this.listGetUserCumulateResultList = Lists.newArrayList();
	}

	@JSONField(name = "list")
	private List<GetUserCumulateResultList> listGetUserCumulateResultList;

}
