package com.liuchink.chinkutils.wechat.store.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

import java.util.List;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatCategoryInfo {
    @JSONField(name = "id")
    private Integer id; // 类目id

    @JSONField(name = "name")
    private String name; // 类目名称

    @JSONField(name = "level")
    private Integer level; // 类目级别：0-root，1-一级，2-二级

    @JSONField(name = "father")
    private Integer father; // 父类目id

    @JSONField(name = "children")
    private List<Integer> children; // 子类目id列表

    @JSONField(name = "sensitive_type")
    private Integer sensitiveType; // 0-无需特殊处理，1-需添加相关证件

    @JSONField(name = "qualify")
    private WeChatCategoryQualify qualify; // 资质要求
}