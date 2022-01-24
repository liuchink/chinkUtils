package com.liuchink.chinkutils.wechat.even.bean.mass;

import java.io.Serializable;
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
public class WeChatMassEventResultList implements Serializable {
	private static final long serialVersionUID = -4821163739407264671L;

	public WeChatMassEventResultList() {
		this.listWeChatMassEventItem = Lists.newArrayList();
	}

	@XStreamImplicit(itemFieldName = "item")
	private List<WeChatMassEventItem> listWeChatMassEventItem;
}
