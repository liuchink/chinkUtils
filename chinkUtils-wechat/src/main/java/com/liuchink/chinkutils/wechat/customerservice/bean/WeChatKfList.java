package com.liuchink.chinkutils.wechat.customerservice.bean;

import java.io.Serializable;
import java.util.List;

import com.alibaba.fastjson.annotation.JSONField;
import com.google.common.collect.Lists;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResult;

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
public class WeChatKfList extends WeChatCommonResult implements Serializable {
	private static final long serialVersionUID = -8653085961781238349L;

	public WeChatKfList() {
		this.listWeChatKfAccountList = Lists.newArrayList();
	}

	@JSONField(name = "kf_list")
	private List<WeChatKfAccountList> listWeChatKfAccountList;
}
