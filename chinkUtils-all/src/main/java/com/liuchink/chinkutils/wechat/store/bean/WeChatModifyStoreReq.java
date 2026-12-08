package com.liuchink.chinkutils.wechat.store.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatModifyStoreReq {
    @JSONField(name = "headimg_mediaid")
    private String headImgMediaId; // 门店头像的临时素材mediaid，不改可传空值

    @JSONField(name = "intro")
    private String intro; // 门店小程序的介绍，不改可传空值
}