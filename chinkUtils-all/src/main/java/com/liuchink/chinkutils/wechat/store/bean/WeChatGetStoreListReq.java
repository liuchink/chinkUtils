package com.liuchink.chinkutils.wechat.store.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatGetStoreListReq {
    @JSONField(name = "offset")
    private Integer offset; // 获取门店列表的初始偏移位置，从0开始计数

    @JSONField(name = "limit")
    private Integer limit; // 获取门店个数
}