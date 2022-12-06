package com.liuchink.chinkutils.wechat.even.bean.mass;

import com.liuchink.chinkutils.wechat.even.bean.base.WeChatBaseEventReq;
import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 群发事件解析
 *
 * @author liugang
 * @since 2017/5/28 22:51
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatMassEventReq extends WeChatBaseEventReq {
	private static final long serialVersionUID = 7884334797573725743L;

	public WeChatMassEventReq() {
		this.weChatMassEventCopyrightReq = new WeChatMassEventCopyrightReq();
	}

	@XStreamAlias("Status")
	private String status;
	@XStreamAlias("TotalCount")
	private Integer totalCount;
	@XStreamAlias("FilterCount")
	private Integer filterCount;
	@XStreamAlias("SentCount")
	private Integer sentCount;
	@XStreamAlias("ErrorCount")
	private Integer errorCount;
	@XStreamAlias("CopyrightCheckResult")
	private WeChatMassEventCopyrightReq weChatMassEventCopyrightReq;

}
