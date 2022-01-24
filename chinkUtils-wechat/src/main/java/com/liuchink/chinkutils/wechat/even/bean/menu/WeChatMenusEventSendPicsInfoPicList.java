package com.liuchink.chinkutils.wechat.even.bean.menu;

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
public class WeChatMenusEventSendPicsInfoPicList implements Serializable {

	private static final long serialVersionUID = -5072604307290096199L;

	public WeChatMenusEventSendPicsInfoPicList() {
		this.listWeChatMenusEventSendPicsInfoPicListItem = Lists.newArrayList();
	}

	@XStreamImplicit(itemFieldName = "item")
	private List<WeChatMenusEventSendPicsInfoPicListItem> listWeChatMenusEventSendPicsInfoPicListItem;
}
