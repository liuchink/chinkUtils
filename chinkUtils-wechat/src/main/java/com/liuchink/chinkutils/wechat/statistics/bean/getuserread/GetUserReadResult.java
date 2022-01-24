package com.liuchink.chinkutils.wechat.statistics.bean.getuserread;

import java.util.List;

import com.alibaba.fastjson.annotation.JSONField;
import com.google.common.collect.Lists;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResult;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 获取图文统计数据
 *
 * @author liugang
 * @since 2018/5/3 14:12
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class GetUserReadResult extends WeChatCommonResult {
	private static final long serialVersionUID = -3452556890449153176L;

	public GetUserReadResult() {
		this.listGetUserReadResultList = Lists.newArrayList();
	}

	@JSONField(name = "list")
	private List<GetUserReadResultList> listGetUserReadResultList;

}
