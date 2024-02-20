package com.liuchink.chinkutils.wechat.mini.security.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResponse;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 小程序用户信息加密
 *
 * @author liugang
 * @since 2018/7/19 13:28
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatMiniUserInfoResponse extends WeChatCommonResponse {

    public WeChatMiniUserInfoResponse() {
        this.watermark = new WeChatMiniUserInfoWatermarkResponse();
    }

    @JSONField(name = "phoneNumber")
    private String phoneNumber;
    @JSONField(name = "purePhoneNumber")
    private String purePhoneNumber;
    @JSONField(name = "countryCode")
    private String countryCode;
    @JSONField(name = "openId")
    private String openId;
    @JSONField(name = "nickName")
    private String nickName;
    @JSONField(name = "gender")
    private String gender;
    @JSONField(name = "city")
    private String city;
    @JSONField(name = "province")
    private String province;
    @JSONField(name = "country")
    private String country;
    @JSONField(name = "avatarUrl")
    private String avatarUrl;
    @JSONField(name = "unionId")
    private String unionId;
    @JSONField(name = "watermark")
    private WeChatMiniUserInfoWatermarkResponse watermark;
}
