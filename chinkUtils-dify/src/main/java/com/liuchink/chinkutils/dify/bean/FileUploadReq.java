package com.liuchink.chinkutils.dify.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.io.File;

/**
 * @author liugang
 * @since 2025/11/12 10:46
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class FileUploadReq extends DifyBaseReq {
    @JSONField(name = "file")
    private File file;
}
