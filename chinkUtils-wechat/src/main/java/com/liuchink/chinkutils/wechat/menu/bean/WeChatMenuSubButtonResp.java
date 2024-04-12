package com.liuchink.chinkutils.wechat.menu.bean;

import java.util.List;

import com.alibaba.fastjson2.annotation.JSONField;
import com.google.common.collect.Lists;

import lombok.Data;

/**
 * @author liugang
 * @since 2021/11/29 14:04
 */
@Data
public class WeChatMenuSubButtonResp {

    public WeChatMenuSubButtonResp() {
        this.listWeChatMenuSubButtonListResp = Lists.newArrayList();
    }

    @JSONField(name = "list")
    private List<WeChatMenuSubButtonListResp> listWeChatMenuSubButtonListResp;
}
