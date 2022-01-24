package com.liuchink.chinkutils.wechat.statistics.bean.getupstreammsgdistmonth;

import java.util.List;

import com.alibaba.fastjson.annotation.JSONField;
import com.google.common.collect.Lists;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResult;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 获取消息发送分布月数据
 *
 * @author liugang
 * @since 2018/5/3 10:24
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class GetUpStreamMsgDistMonthResult extends WeChatCommonResult {
	private static final long serialVersionUID = -3702948154290474528L;

	public GetUpStreamMsgDistMonthResult() {
		this.listGetUpStreamMsgDistMonthResultList = Lists.newArrayList();
	}

	@JSONField(name = "list")
	private List<GetUpStreamMsgDistMonthResultList> listGetUpStreamMsgDistMonthResultList;

}
