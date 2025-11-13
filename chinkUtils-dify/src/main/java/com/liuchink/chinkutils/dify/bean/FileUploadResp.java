package com.liuchink.chinkutils.dify.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author wangluo
 * @since 2024/8/2 7:21
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class FileUploadResp extends DifyBaseResp {
    @JSONField(name = "id")
    private String id;
    @JSONField(name = "name")
    private String name;
    @JSONField(name = "size")
    private String size;
    @JSONField(name = "extension")
    private String extension;
    @JSONField(name = "mime_type")
    private String mimeType;
    @JSONField(name = "created_by")
    private String createdBy;
    @JSONField(name = "created_at")
    private String createdAt;
    @JSONField(name = "preview_url")
    private String previewUrl;
}
