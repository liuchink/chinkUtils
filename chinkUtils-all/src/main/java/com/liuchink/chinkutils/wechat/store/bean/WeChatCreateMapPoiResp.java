package com.liuchink.chinkutils.wechat.store.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class WeChatCreateMapPoiResp extends WeChatCommonResp {

    @JSONField(name = "data")
    private WeChatCreateMapPoiData data; // 数据
}