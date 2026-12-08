package com.liuchink.chinkutils.wechat.store.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatApplyStoreReq {
    @JSONField(name = "first_catid")
    private Integer firstCatId; // 一级类目id

    @JSONField(name = "second_catid")
    private Integer secondCatId; // 二级类目id

    @JSONField(name = "headimg_mediaid")
    private String headImgMediaId; // 头像临时素材mediaid

    @JSONField(name = "nickname")
    private String nickname; // 门店小程序昵称，4-30个字符（中文算两个字符）

    @JSONField(name = "intro")
    private String intro; // 门店小程序介绍

    @JSONField(name = "qualification_list")
    private String qualificationList; // 类目相关证件，临时素材mediaid

    @JSONField(name = "org_code")
    private String orgCode; // 非必填，营业执照或组织代码证，临时素材mediaid

    @JSONField(name = "other_files")
    private String otherFiles; // 非必填，补充材料，临时素材mediaid
}