package com.liuchink.chinkutils.wechat.fans.bean;

import com.alibaba.fastjson.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResult;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 微信粉丝openid列表结果集
 *
 * @author liugang
 * @since 2018/1/4 13:24
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatOpenIdListResult extends WeChatCommonResult {
	private static final long serialVersionUID = 2931628795242322417L;

	public WeChatOpenIdListResult() {
		this.weChatOpenIdList = new WeChatOpenIdList();
	}

	@JSONField(name = "total")
	private Integer total;
	@JSONField(name = "count")
	private Integer count;
	@JSONField(name = "next_openid")
	private String nextOpenId;
	@JSONField(name = "data")
	private WeChatOpenIdList weChatOpenIdList;
}
