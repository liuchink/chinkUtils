package com.liuchink.chinkutils.wechat.even.bean.mass;

import java.io.Serializable;

import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;

/**
 *
 *
 * @author liugang
 * @since 2017/5/28 22:51
 */
@Data
public class WeChatMassEventCopyright implements Serializable {
	private static final long serialVersionUID = -250740151286176055L;

	public WeChatMassEventCopyright() {
		this.weChatMassEventResultList = new WeChatMassEventResultList();
	}

	@XStreamAlias("Count")
	private Integer count;
	@XStreamAlias("ResultList")
	private WeChatMassEventResultList weChatMassEventResultList;
	@XStreamAlias("CheckState")
	private Integer checkState;
}
