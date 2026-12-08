package com.liuchink.chinkutils.wechat.masssend.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatSetSpeedReq {
    @JSONField(name = "speed")
    private Integer speed; // 0:80w/分钟, 1:60w/分钟, 2:45w/分钟, 3:30w/分钟, 4:10w/分钟
}