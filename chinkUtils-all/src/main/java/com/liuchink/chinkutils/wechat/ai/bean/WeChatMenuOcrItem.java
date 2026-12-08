package com.liuchink.chinkutils.wechat.ai.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatMenuOcrItem {
    @JSONField(name = "name")
    private String name; // 菜单名

    @JSONField(name = "price")
    private Double price; // 价格
}