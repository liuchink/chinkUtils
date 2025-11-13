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
public class ConversationsVariablesResp extends DifyBaseResp {
    @JSONField(name = "limit")
    private Integer limit;
    @JSONField(name = "has_more")
    private boolean hasMore;
    @JSONField(name = "data")
    private List<ConversationsVariablesDataResp> data;
}
