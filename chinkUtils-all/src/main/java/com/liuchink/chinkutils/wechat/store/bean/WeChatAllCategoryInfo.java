package com.liuchink.chinkutils.wechat.store.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

import java.util.List;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatAllCategoryInfo {
    @JSONField(name = "categories")
    private List<WeChatCategoryInfo> categories;
}