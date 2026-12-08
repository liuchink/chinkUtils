package com.liuchink.chinkutils.wechat.fans.bean.user;

import com.alibaba.fastjson2.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.List;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class WeChatUserInfoResp extends WeChatCommonResp {

    @JSONField(name = "subscribe")
    private Integer subscribe; // 用户是否订阅该公众号标识，0代表未关注

    @JSONField(name = "openid")
    private String openId;

    @JSONField(name = "language")
    private String language; // 注意：该字段不再提供

    @JSONField(name = "subscribe_time")
    private Integer subscribeTime;

    @JSONField(name = "unionid")
    private String unionId;

    @JSONField(name = "remark")
    private String remark;

    @JSONField(name = "groupid")
    private Integer groupId;

    @JSONField(name = "tagid_list")
    private List<Integer> tagIdList;

    @JSONField(name = "subscribe_scene")
    private String subscribeScene;

    @JSONField(name = "qr_scene")
    private Integer qrScene;

    @JSONField(name = "qr_scene_str")
    private String qrSceneStr;
}