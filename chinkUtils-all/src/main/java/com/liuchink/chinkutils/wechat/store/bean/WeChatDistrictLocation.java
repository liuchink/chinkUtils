package com.liuchink.chinkutils.wechat.store.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatDistrictLocation {
    @JSONField(name = "lat")
    private String lat; // 纬度坐标

    @JSONField(name = "lng")
    private String lng; // 经度坐标
}