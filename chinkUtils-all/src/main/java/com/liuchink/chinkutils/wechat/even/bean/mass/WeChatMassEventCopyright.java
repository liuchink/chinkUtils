package com.liuchink.chinkutils.wechat.even.bean.mass;

import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;

/**
 *
 *
 * @author liuchink
 * @since 2017/5/28 22:51
 */
@Data
public class WeChatMassEventCopyright  {

	public WeChatMassEventCopyright() {
		this.resultList = new WeChatMassEventList();
	}

	@XStreamAlias("Count")
	private Integer count;
	@XStreamAlias("ResultList")
	private WeChatMassEventList resultList;
	@XStreamAlias("CheckState")
	private Integer checkState;
}
