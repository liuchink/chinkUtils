package com.liuchink.chinkutils.dify.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author wangluo
 * @since 2024/8/2 7:21
 */
@Data
public class ParametersFileUploadResp{
    @JSONField(name = "document")
    private ParametersFileTypeConfigResp document;
    @JSONField(name = "image")
    private ParametersFileTypeConfigResp image;
    @JSONField(name = "audio")
    private ParametersFileTypeConfigResp audio;
    @JSONField(name = "video")
    private ParametersFileTypeConfigResp video;
    @JSONField(name = "custom")
    private ParametersFileTypeConfigResp custom;
}
