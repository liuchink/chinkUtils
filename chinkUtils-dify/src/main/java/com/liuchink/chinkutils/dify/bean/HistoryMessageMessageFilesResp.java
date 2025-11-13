package com.liuchink.chinkutils.dify.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author wangluo
 * @since 2024/8/2 7:21
 */
@Data
public class HistoryMessageMessageFilesResp {
    @JSONField(name = "id")
    private String id;
    @JSONField(name = "type")
    private String type;
    @JSONField(name = "url")
    private String url;
    @JSONField(name = "belongs_to")
    private String belongsTo;
}
