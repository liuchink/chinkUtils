package com.liuchink.chinkutils.wechat.fans.bean.user;


import java.util.List;

import com.alibaba.fastjson2.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResponse;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author liugang
 * @since 2018/1/4 13:23
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatFansInfoResponse extends WeChatCommonResponse {
	@JSONField(name = "subscribe")
	private Integer subscribe;
	@JSONField(name = "openid")
	private String openid;
	@JSONField(name = "language")
	private String language;
	@JSONField(name = "subscribe_time")
	private Integer subscribeTime;
	@JSONField(name = "unionid")
	private String unionid;
	@JSONField(name = "remark")
	private String remark;
	@JSONField(name = "groupid")
	private String groupid;
	@JSONField(name = "tagid_list")
	private List<Integer> tagidList;
	@JSONField(name = "subscribe_scene")
	private String subscribeScene;
	@JSONField(name = "qr_scene")
	private String qrScene;
	@JSONField(name = "qr_scene_str")
	private String qrSceneStr;
}
