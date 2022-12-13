package com.liuchink.chinkutils.wechat.even.bean.mass;

import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;

/**
 *
 *
 * @author liugang
 * @since 2017/5/28 22:51
 */
@Data
public class WeChatMassEventCopyrightResult  {

	public WeChatMassEventCopyrightResult() {
		this.resultList = new WeChatMassEventListResult();
	}

	@XStreamAlias("Count")
	private Integer count;
	@XStreamAlias("ResultList")
	private WeChatMassEventListResult resultList;
	@XStreamAlias("CheckState")
	private Integer checkState;
}
