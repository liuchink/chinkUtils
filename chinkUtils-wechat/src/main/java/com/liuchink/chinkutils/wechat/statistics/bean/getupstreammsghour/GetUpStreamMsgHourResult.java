package com.liuchink.chinkutils.wechat.statistics.bean.getupstreammsghour;

import java.util.List;

import com.alibaba.fastjson.annotation.JSONField;
import com.google.common.collect.Lists;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResult;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 获取消息分送分时数据
 *
 * @author liugang
 * @since 2018/5/3 10:37
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class GetUpStreamMsgHourResult extends WeChatCommonResult {
	private static final long serialVersionUID = 3870568516114162283L;

	public GetUpStreamMsgHourResult() {
		this.listGetUpStreamMsgHourResultList = Lists.newArrayList();
	}

	@JSONField(name = "list")
	private List<GetUpStreamMsgHourResultList> listGetUpStreamMsgHourResultList;

}
