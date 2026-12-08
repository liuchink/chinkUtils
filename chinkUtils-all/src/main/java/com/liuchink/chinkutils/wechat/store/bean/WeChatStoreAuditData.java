package com.liuchink.chinkutils.wechat.store.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatStoreAuditData {
    @JSONField(name = "audit_id")
    private Long auditId; // 审核单id

    @JSONField(name = "status")
    private Integer status; // 0-未提交审核，1-审核成功，2-审核中，3-审核失败，4-管理员拒绝

    @JSONField(name = "reason")
    private Integer reason; // 审核状态为3或4时，列出审核失败的原因
}