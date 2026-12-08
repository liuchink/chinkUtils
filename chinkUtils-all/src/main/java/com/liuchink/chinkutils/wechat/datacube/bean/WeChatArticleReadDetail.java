package com.liuchink.chinkutils.wechat.datacube.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

import java.util.List;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatArticleReadDetail {
    @JSONField(name = "read_user")
    private Integer readUser; // 阅读人数（全部来源）

    @JSONField(name = "read_user_source")
    private List<WeChatArticleReadSource> readUserSource; // 阅读数据（包含来源）
}