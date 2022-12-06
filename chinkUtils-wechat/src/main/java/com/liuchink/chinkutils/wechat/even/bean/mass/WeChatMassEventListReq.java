package com.liuchink.chinkutils.wechat.even.bean.mass;

import java.util.List;

import com.google.common.collect.Lists;
import com.thoughtworks.xstream.annotations.XStreamImplicit;

import lombok.Data;

/**
 *
 *
 * @author liugang
 * @since 2017/5/28 22:51
 */
@Data
public class WeChatMassEventListReq  {
	private static final long serialVersionUID = -4821163739407264671L;

	public WeChatMassEventListReq() {
		this.listWeChatMassEventItemReq = Lists.newArrayList();
	}

	@XStreamImplicit(itemFieldName = "item")
	private List<WeChatMassEventItemReq> listWeChatMassEventItemReq;
}
