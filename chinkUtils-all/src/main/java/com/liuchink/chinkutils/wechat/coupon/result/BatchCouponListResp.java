package com.liuchink.chinkutils.wechat.coupon.result;

import java.util.List;

import com.alibaba.fastjson2.annotation.JSONField;
import com.google.common.collect.Lists;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author liuchink
 * @since 2019/7/1 20:42
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class BatchCouponListResp extends WeChatCommonResp {

	public BatchCouponListResp() {
		this.listCardId = Lists.newArrayList();
	}

	@JSONField(name = "card_id_list")
	private List<String> listCardId;
	@JSONField(name = "total_num")
	private Integer totalNum;
}
