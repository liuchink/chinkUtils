package com.liuchink.chinkutils.wechat.fans.bean;

import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResult;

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
public class WeChatFansInfo extends WeChatCommonResult {
	private static final long serialVersionUID = -4657909770377945664L;
	private Integer subscribe;
	private String openId;
	private String nickName;
	private Integer sex;
	private String province;
	private String city;
	private String country;
	private String headImgUrl;
	private Long subscribeTime;
	private String unionId;
	private String remark;
	private String groupId;
	private String tagidList;

}
