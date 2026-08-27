package com.liuchink.chinkutils.wechat.mini.updatablemessage.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liugang
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatMiniCategory {
    @JSONField(name = "id")
    private Integer id; // 类目id

    @JSONField(name = "name")
    private String name; // 类目中文名
}