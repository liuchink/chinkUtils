package com.liuchink.chinkutils.wechat.ai.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class WeChatIdcardOcrResp extends WeChatCommonResp {

    @JSONField(name = "type")
    private String type; // 正面或背面，Front / Back

    @JSONField(name = "name")
    private String name; // 正面返回，姓名

    @JSONField(name = "id")
    private String id; // 正面返回，身份证号

    @JSONField(name = "addr")
    private String addr; // 正面返回，地址

    @JSONField(name = "gender")
    private String gender; // 正面返回，性别

    @JSONField(name = "nationality")
    private String nationality; // 正面返回，民族

    @JSONField(name = "valid_date")
    private String validDate; // 背面返回，有效期
}