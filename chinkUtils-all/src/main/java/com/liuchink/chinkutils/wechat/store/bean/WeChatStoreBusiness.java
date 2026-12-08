package com.liuchink.chinkutils.wechat.store.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatStoreBusiness {
    @JSONField(name = "base_info")
    private WeChatStoreBaseInfo baseInfo; // 门店基础信息
}