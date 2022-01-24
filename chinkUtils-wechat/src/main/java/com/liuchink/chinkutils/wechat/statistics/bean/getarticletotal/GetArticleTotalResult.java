package com.liuchink.chinkutils.wechat.statistics.bean.getarticletotal;

import java.util.List;

import com.alibaba.fastjson.annotation.JSONField;
import com.google.common.collect.Lists;
import com.liuchink.chinkutils.wechat.common.bean.ErrorInfo;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResult;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author liugang
 * @since 2018/7/31 20:26
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class GetArticleTotalResult extends WeChatCommonResult {
	private static final long serialVersionUID = 4666608659400179784L;

	public GetArticleTotalResult() {
		this.listGetArticleTotalResultList = Lists.newArrayList();
	}

	private ErrorInfo errorInfo;
	@JSONField(name = "list")
	private List<GetArticleTotalResultList> listGetArticleTotalResultList;

}
