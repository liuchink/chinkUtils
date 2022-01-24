package com.liuchink.chinkutils.wechat.statistics.bean.getupstreammsgweek;

import java.util.List;

import com.alibaba.fastjson.annotation.JSONField;
import com.google.common.collect.Lists;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResult;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 获取消息发送周数据
 *
 * @author liugang
 * @since 2018/5/3 10:49
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class GetUpStreamMsgWeekResult extends WeChatCommonResult {
	private static final long serialVersionUID = 1741305353170151421L;

	public GetUpStreamMsgWeekResult() {
		this.listGetUpStreamMsgWeekResultList = Lists.newArrayList();
	}

	@JSONField(name = "list")
	private List<GetUpStreamMsgWeekResultList> listGetUpStreamMsgWeekResultList;

}
