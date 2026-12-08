package com.liuchink.chinkutils.wechat.menu.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import com.google.common.collect.Lists;
import lombok.Data;

import java.util.List;

/**
 * @author liuchink
 * @since 2021/11/29 14:04
 */
@Data
public class WeChatCurrentSelfMenuSubButtonResp {

    public WeChatCurrentSelfMenuSubButtonResp() {
        this.listWeChatCurrentSelfMenuSubButtonListResp = Lists.newArrayList();
    }

    @JSONField(name = "list")
    private List<WeChatCurrentSelfMenuSubButtonListResp> listWeChatCurrentSelfMenuSubButtonListResp;
}
