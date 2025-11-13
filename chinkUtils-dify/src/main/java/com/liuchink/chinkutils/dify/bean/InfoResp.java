package com.liuchink.chinkutils.dify.bean;

import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.List;

/**
 * @author wangluo
 * @since 2024/8/2 7:21
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class InfoResp extends DifyBaseResp {
    @JSONField(name = "name")
    private String name;
    @JSONField(name = "description")
    private String description;
    @JSONField(name = "tags")
    private List<String> tags;
    @JSONField(name = "mode")
    private String mode;
    @JSONField(name = "author_name")
    private String authorName;
}
