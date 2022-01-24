package com.liuchink.chinkutils.wechat.statistics.bean.getinterfacesummary;

import java.util.List;

import com.alibaba.fastjson.annotation.JSONField;
import com.google.common.collect.Lists;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResult;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 获取接口分析数据
 *
 * @author liugang
 * @since 2018/5/3 10:01
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class GetInterfaceSummaryResult extends WeChatCommonResult {
	private static final long serialVersionUID = 4762669723003176444L;

	public GetInterfaceSummaryResult() {
		this.listGetInterfaceSummaryResultList = Lists.newArrayList();
	}

	@JSONField(name = "list")
	private List<GetInterfaceSummaryResultList> listGetInterfaceSummaryResultList;

}
