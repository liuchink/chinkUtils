package com.liuchink.chinkutils.wechat.statistics.bean.getupstreammsgdist;

import java.util.List;

import com.alibaba.fastjson.annotation.JSONField;
import com.google.common.collect.Lists;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResult;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 获取消息发送分布数据
 *
 * @author liugang
 * @since 2018/5/3 10:31
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class GetUpStreamMsgDistResult extends WeChatCommonResult {
	private static final long serialVersionUID = -8134670837085528708L;

	public GetUpStreamMsgDistResult() {
		this.listGetUpStreamMsgDistResultList = Lists.newArrayList();
	}

	@JSONField(name = "list")
	private List<GetUpStreamMsgDistResultList> listGetUpStreamMsgDistResultList;

}
