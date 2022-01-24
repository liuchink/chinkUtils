package com.liuchink.chinkutils.wechat.statistics.bean.getupstreammsg;

import java.util.List;

import com.alibaba.fastjson.annotation.JSONField;
import com.google.common.collect.Lists;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResult;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 获取消息发送概况数据
 *
 * @author liugang
 * @since 2018/5/3 10:47
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class GetUpStreamMsgResult extends WeChatCommonResult {
	private static final long serialVersionUID = 9191989442996290312L;

	public GetUpStreamMsgResult() {
		this.listGetUpStreamMsgResultList = Lists.newArrayList();
	}

	@JSONField(name = "list")
	private List<GetUpStreamMsgResultList> listGetUpStreamMsgResultList;
}
