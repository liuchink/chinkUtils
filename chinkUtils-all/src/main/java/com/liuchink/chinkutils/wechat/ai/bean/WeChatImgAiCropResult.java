package com.liuchink.chinkutils.wechat.ai.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatImgAiCropResult {
    @JSONField(name = "crop_left")
    private Double cropLeft; // 左上角x

    @JSONField(name = "crop_top")
    private Double cropTop; // 左上角y

    @JSONField(name = "crop_right")
    private Double cropRight; // 右下角x

    @JSONField(name = "crop_bottom")
    private Double cropBottom; // 右下角y
}