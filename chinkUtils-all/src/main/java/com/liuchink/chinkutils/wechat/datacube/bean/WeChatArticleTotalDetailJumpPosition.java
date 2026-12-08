package com.liuchink.chinkutils.wechat.datacube.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatArticleTotalDetailJumpPosition {
    @JSONField(name = "position")
    private Integer position; // 1-[0~20%], 2-[20%~40%], 3-[40%~60%], 4-[60%~80%], 5-[80%~100%]

    @JSONField(name = "rate")
    private Double rate; // 当前跳出位置所占用户比例
}