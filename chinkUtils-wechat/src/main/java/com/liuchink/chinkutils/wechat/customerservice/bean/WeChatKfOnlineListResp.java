package com.liuchink.chinkutils.wechat.customerservice.bean;

import java.util.List;

import com.alibaba.fastjson2.annotation.JSONField;
import com.google.common.collect.Lists;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * KfAccountList
 *
 * @author liugang
 * @since 2018/6/29 15:30
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatKfOnlineListResp extends WeChatCommonResp {

	public WeChatKfOnlineListResp() {
		this.kfOnLineList = Lists.newArrayList();
	}

	@JSONField(name = "kf_online_list")
	private List<WeChatKfOnLine> kfOnLineList;
}
