package com.liuchink.chinkutils.wechat.fans.bean.tag;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

import java.util.List;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatBatchUntaggingReq {
    @JSONField(name = "openid_list")
    private List<String> openIdList;

    @JSONField(name = "tagid")
    private Integer tagId;
}