package com.liuchink.chinkutils.wechat.even.bean.mass;

import com.liuchink.chinkutils.wechat.even.bean.base.WeChatBaseEvent;
import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 群发事件解析
 *
 * @author liuchink
 * @since 2017/5/28 22:51
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatMassEvent extends WeChatBaseEvent {

	public WeChatMassEvent() {
		this.copyrightCheckResult = new WeChatMassEventCopyright();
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
	private WeChatMassEventCopyright copyrightCheckResult;

}
