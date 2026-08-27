package com.liuchink.chinkutils.wechat.ai.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author liugang
 * @since 2026/8/27 8:33
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class WeChatMenuOcrResp extends WeChatCommonResp {

    @JSONField(name = "content")
    private String content; // JSON字符串，需要二次解析

    /**
     * 获取解析后的 content 对象
     *
     * @return 解析后的菜单内容
     */
    public WeChatMenuOcrContent parseContent() {
        if (content == null || content.isEmpty()) {
            return null;
        }
        return ChinkFastJson2Utils.parseObject(content, WeChatMenuOcrContent.class);
    }
}