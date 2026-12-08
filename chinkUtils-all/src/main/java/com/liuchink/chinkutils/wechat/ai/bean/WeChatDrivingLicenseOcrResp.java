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
public class WeChatDrivingLicenseOcrResp extends WeChatCommonResp {

    @JSONField(name = "id_num")
    private String idNum; // 证号

    @JSONField(name = "name")
    private String name; // 姓名

    @JSONField(name = "sex")
    private String sex; // 性别

    @JSONField(name = "address")
    private String address; // 地址

    @JSONField(name = "birth_date")
    private String birthDate; // 出生日期

    @JSONField(name = "issue_date")
    private String issueDate; // 初次领证日期

    @JSONField(name = "car_class")
    private String carClass; // 准驾车型

    @JSONField(name = "valid_from")
    private String validFrom; // 有效期限起始日

    @JSONField(name = "valid_to")
    private String validTo; // 有效期限终止日

    @JSONField(name = "official_seal")
    private String officialSeal; // 印章文构
}