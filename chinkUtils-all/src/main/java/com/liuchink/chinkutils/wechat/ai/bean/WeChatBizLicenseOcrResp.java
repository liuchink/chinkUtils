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
public class WeChatBizLicenseOcrResp extends WeChatCommonResp {

    @JSONField(name = "reg_num")
    private String regNum; // 注册号

    @JSONField(name = "serial")
    private String serial; // 编号

    @JSONField(name = "legal_representative")
    private String legalRepresentative; // 法定代表人姓名

    @JSONField(name = "enterprise_name")
    private String enterpriseName; // 企业名称

    @JSONField(name = "type_of_organization")
    private String typeOfOrganization; // 组成形式

    @JSONField(name = "address")
    private String address; // 经营场所/企业住所

    @JSONField(name = "type_of_enterprise")
    private String typeOfEnterprise; // 公司类型

    @JSONField(name = "business_scope")
    private String businessScope; // 经营范围

    @JSONField(name = "registered_capital")
    private String registeredCapital; // 注册资本

    @JSONField(name = "paid_in_capital")
    private String paidInCapital; // 实收资本

    @JSONField(name = "valid_period")
    private String validPeriod; // 营业期限

    @JSONField(name = "registered_date")
    private String registeredDate; // 注册日期/成立日期

    @JSONField(name = "cert_position")
    private WeChatOcrPos certPosition; // 营业执照位置（复用已有类）

    @JSONField(name = "img_size")
    private WeChatOcrImgSize imgSize; // 图片大小（复用已有类）
}