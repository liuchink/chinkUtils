package com.liuchink.chinkutils.wechat.store.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatUpdateStoreData {
    @JSONField(name = "has_audit_id")
    private Integer hasAuditId; // 是否需要审核(1-需要，0-不需要)

    @JSONField(name = "audit_id")
    private Long auditId; // 审核单id
}