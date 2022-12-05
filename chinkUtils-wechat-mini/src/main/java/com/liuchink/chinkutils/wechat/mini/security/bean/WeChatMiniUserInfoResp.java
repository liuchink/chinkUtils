package com.liuchink.chinkutils.wechat.mini.security.bean;

import com.alibaba.fastjson.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;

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
public class WeChatMiniUserInfoResp extends WeChatCommonResp {
	private static final long serialVersionUID = -6712402882637009395L;

	public WeChatMiniUserInfoResp() {
		this.weChatMiniUserInfoWatermarkResp = new WeChatMiniUserInfoWatermarkResp();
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
	private WeChatMiniUserInfoWatermarkResp weChatMiniUserInfoWatermarkResp;
}
