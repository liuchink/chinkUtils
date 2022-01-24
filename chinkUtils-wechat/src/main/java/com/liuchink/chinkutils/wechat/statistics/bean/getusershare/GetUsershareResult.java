package com.liuchink.chinkutils.wechat.statistics.bean.getusershare;

import java.util.List;

import com.alibaba.fastjson.annotation.JSONField;
import com.google.common.collect.Lists;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResult;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 获取图文分享转发数据
 *
 * @author liugang
 * @since 2018/5/3 14:14
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class GetUsershareResult extends WeChatCommonResult {
	private static final long serialVersionUID = -6825717909336969858L;

	public GetUsershareResult() {
		this.listGetUsershareResultList = Lists.newArrayList();
	}

	@JSONField(name = "list")
	private List<GetUsershareResultList> listGetUsershareResultList;

}
