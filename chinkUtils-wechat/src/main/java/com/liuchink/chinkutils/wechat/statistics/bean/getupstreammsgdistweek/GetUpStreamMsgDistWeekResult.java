package com.liuchink.chinkutils.wechat.statistics.bean.getupstreammsgdistweek;

import java.util.List;

import com.alibaba.fastjson.annotation.JSONField;
import com.google.common.collect.Lists;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResult;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 获取消息发送分布周数据
 *
 * @author liugang
 * @since 2018/5/3 10:29
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class GetUpStreamMsgDistWeekResult extends WeChatCommonResult {
	private static final long serialVersionUID = -369749441818621835L;

	public GetUpStreamMsgDistWeekResult() {
		this.listGetUpStreamMsgDistWeekResultList = Lists.newArrayList();
	}

	@JSONField(name = "list")
	private List<GetUpStreamMsgDistWeekResultList> listGetUpStreamMsgDistWeekResultList;

}
