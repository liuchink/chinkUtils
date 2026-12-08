package com.liuchink.chinkutils.wechat.menu.bean;

import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;

import java.util.List;

/**
 * @author liuchink
 * @since 2021/11/29 14:04
 */
@Data
public class WeChatCurrentSelfMenuSubButtonListNewsInfoResp {
    @JSONField(name = "list")
    private List<WeChatCurrentSelfMenuSubButtonListNewsInfoListResp> listWeChatCurrentSelfMenuSubButtonListNewsInfoListResp;
}
