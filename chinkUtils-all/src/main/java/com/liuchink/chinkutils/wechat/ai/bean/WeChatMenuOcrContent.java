package com.liuchink.chinkutils.wechat.ai.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

import java.util.List;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatMenuOcrContent {
    @JSONField(name = "menu_items")
    private List<WeChatMenuOcrItem> menuItems; // 菜单内容列表
}