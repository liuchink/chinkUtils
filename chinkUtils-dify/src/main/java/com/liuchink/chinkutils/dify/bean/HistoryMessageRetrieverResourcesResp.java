package com.liuchink.chinkutils.dify.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author wangluo
 * @since 2024/8/2 7:21
 */
@Data
public class HistoryMessageRetrieverResourcesResp {
    @JSONField(name = "position")
    private Integer position;
    @JSONField(name = "dataset_id")
    private String datasetId;
    @JSONField(name = "dataset_name")
    private String datasetName;
    @JSONField(name = "document_id")
    private String documentId;
    @JSONField(name = "document_name")
    private String documentName;
    @JSONField(name = "segment_id")
    private String segmentId;
    @JSONField(name = "score")
    private String score;
    @JSONField(name = "content")
    private String content;

}
