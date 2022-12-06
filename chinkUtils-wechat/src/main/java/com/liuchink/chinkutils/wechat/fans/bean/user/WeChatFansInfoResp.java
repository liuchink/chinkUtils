package com.liuchink.chinkutils.wechat.fans.bean.user;

import com.alibaba.fastjson.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.List;

/**
 * @author liugang
 * @since 2018/1/4 13:23
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatFansInfoResp extends WeChatCommonResp {
	private static final long serialVersionUID = -4657909770377945664L;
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
	private Long subscribeScene;
	@JSONField(name = "qr_scene")
	private String qrScene;
	@JSONField(name = "qr_scene_str")
	private String qrSceneStr;
}
