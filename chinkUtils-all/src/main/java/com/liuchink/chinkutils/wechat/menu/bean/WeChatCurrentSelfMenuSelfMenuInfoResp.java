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
public class WeChatCurrentSelfMenuSelfMenuInfoResp {

    public WeChatCurrentSelfMenuSelfMenuInfoResp() {
        this.listWeChatCurrentSelfMenuButtonResp = Lists.newArrayList();
    }

    @JSONField(name = "button")
    private List<WeChatCurrentSelfMenuButtonResp> listWeChatCurrentSelfMenuButtonResp;
}
