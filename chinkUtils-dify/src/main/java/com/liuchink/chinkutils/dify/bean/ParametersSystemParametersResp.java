package com.liuchink.chinkutils.dify.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author wangluo
 * @since 2024/8/2 7:21
 */
@Data
public class ParametersSystemParametersResp {
    @JSONField(name = "file_size_limit")
    private int fileSizeLimit;
    @JSONField(name = "image_file_size_limit")
    private int imageFileSizeLimit;
    @JSONField(name = "audio_file_size_limit")
    private int audioFileSizeLimit;
    @JSONField(name = "video_file_size_limit")
    private int videoFileSizeLimit;
}
