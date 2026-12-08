package com.liuchink.chinkutils.wechat.ai.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.List;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class WeChatCommOcrResp extends WeChatCommonResp {

    @JSONField(name = "items")
    private List<WeChatOcrItem> items; // 识别结果

    @JSONField(name = "img_size")
    private WeChatOcrImgSize imgSize; // 图片大小
}