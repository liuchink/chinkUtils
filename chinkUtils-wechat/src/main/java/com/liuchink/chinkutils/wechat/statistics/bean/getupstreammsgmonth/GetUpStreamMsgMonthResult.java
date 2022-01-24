package com.liuchink.chinkutils.wechat.statistics.bean.getupstreammsgmonth;

import java.util.List;

import com.alibaba.fastjson.annotation.JSONField;
import com.google.common.collect.Lists;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResult;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 获取消息发送月数据
 *
 * @author liugang
 * @since 2018/5/3 10:44
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class GetUpStreamMsgMonthResult extends WeChatCommonResult {
	private static final long serialVersionUID = -4588165242120757221L;

	public GetUpStreamMsgMonthResult() {
		this.listGetUpStreamMsgMonthResultList = Lists.newArrayList();
	}

	@JSONField(name = "list")
	private List<GetUpStreamMsgMonthResultList> listGetUpStreamMsgMonthResultList;

}
