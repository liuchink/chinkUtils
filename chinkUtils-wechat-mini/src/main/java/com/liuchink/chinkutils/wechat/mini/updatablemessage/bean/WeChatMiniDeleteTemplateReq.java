package com.liuchink.chinkutils.wechat.mini.updatablemessage.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liugang
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatMiniDeleteTemplateReq {
    @JSONField(name = "priTmplId")
    private String priTmplId; // 要删除的模板id
}