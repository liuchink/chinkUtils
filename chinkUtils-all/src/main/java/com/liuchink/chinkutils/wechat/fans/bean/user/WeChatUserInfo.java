package com.liuchink.chinkutils.wechat.fans.bean.user;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

import java.util.List;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
public class WeChatUserInfo {
    @JSONField(name = "subscribe")
    private Integer subscribe;

    @JSONField(name = "openid")
    private String openId;

    @JSONField(name = "nickname")
    private String nickname; // 注意：该字段不再提供

    @JSONField(name = "sex")
    private Integer sex; // 注意：该字段不再提供

    @JSONField(name = "language")
    private String language; // 注意：该字段不再提供

    @JSONField(name = "city")
    private String city; // 注意：该字段不再提供

    @JSONField(name = "province")
    private String province; // 注意：该字段不再提供

    @JSONField(name = "country")
    private String country; // 注意：该字段不再提供

    @JSONField(name = "headimgurl")
    private String headImgUrl; // 注意：该字段不再提供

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