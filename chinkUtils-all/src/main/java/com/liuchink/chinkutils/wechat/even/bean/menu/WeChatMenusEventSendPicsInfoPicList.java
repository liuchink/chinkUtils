package com.liuchink.chinkutils.wechat.even.bean.menu;

import java.util.List;

import com.google.common.collect.Lists;
import com.thoughtworks.xstream.annotations.XStreamImplicit;

import lombok.Data;

/**
 *
 *
 * @author liuchink
 * @since 2017/5/28 22:51
 */
@Data
public class WeChatMenusEventSendPicsInfoPicList {

    public WeChatMenusEventSendPicsInfoPicList() {
        this.item = Lists.newArrayList();
    }

    @XStreamImplicit(itemFieldName = "item")
    private List<WeChatMenusEventSendPicsInfoPicListItem> item;
}
