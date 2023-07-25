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
public class WeChatMenuSubButtonResult {

    public WeChatMenuSubButtonResult() {
        this.list = Lists.newArrayList();
    }

    @JSONField(name = "list")
    private List<WeChatMenuSubButtonListResult> list;
}
