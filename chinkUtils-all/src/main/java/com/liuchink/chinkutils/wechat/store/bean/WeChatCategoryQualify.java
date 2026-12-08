package com.liuchink.chinkutils.wechat.store.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

import java.util.List;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatCategoryQualify {
    @JSONField(name = "exter_list")
    private List<ExterInfo> exterList;

    @Data
    public static class ExterInfo {
        @JSONField(name = "inner_list")
        private List<InnerInfo> innerList;

        @Data
    public static class InnerInfo {
            @JSONField(name = "name")
            private String name; // 资质要求描述
        }
    }
}