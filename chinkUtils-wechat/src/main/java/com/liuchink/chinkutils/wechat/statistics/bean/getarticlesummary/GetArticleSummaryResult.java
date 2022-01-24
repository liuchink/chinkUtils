package com.liuchink.chinkutils.wechat.statistics.bean.getarticlesummary;

import java.util.List;

import com.alibaba.fastjson.annotation.JSONField;
import com.google.common.collect.Lists;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResult;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author liugang
 * @since 2018/7/31 20:25
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class GetArticleSummaryResult extends WeChatCommonResult {
	private static final long serialVersionUID = -470205723644783316L;

	public GetArticleSummaryResult() {
		this.listGetArticleSummaryResultList = Lists.newArrayList();
	}

	@JSONField(name = "list")
	private List<GetArticleSummaryResultList> listGetArticleSummaryResultList;
}
