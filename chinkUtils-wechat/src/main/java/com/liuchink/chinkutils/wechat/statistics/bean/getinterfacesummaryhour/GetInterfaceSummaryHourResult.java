package com.liuchink.chinkutils.wechat.statistics.bean.getinterfacesummaryhour;

import java.util.List;

import com.alibaba.fastjson.annotation.JSONField;
import com.google.common.collect.Lists;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResult;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 获取接口分析分时数据
 *
 * @author liugang
 * @since 2018/5/3 9:59
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class GetInterfaceSummaryHourResult extends WeChatCommonResult {
	private static final long serialVersionUID = -3170265637939400491L;

	public GetInterfaceSummaryHourResult() {
		this.listGetInterfaceSummaryHourResultList = Lists.newArrayList();
	}

	@JSONField(name = "list")
	private List<GetInterfaceSummaryHourResultList> listGetInterfaceSummaryHourResultList;
}
