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
public class WeChatMassEventCopyrightReq  {
	private static final long serialVersionUID = -250740151286176055L;

	public WeChatMassEventCopyrightReq() {
		this.weChatMassEventResultListReq = new WeChatMassEventListReq();
	}

	@XStreamAlias("Count")
	private Integer count;
	@XStreamAlias("ResultList")
	private WeChatMassEventListReq weChatMassEventResultListReq;
	@XStreamAlias("CheckState")
	private Integer checkState;
}
