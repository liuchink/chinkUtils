package com.liuchink.chinkutils.wechat.coupon.result;

import java.util.List;

import com.alibaba.fastjson.annotation.JSONField;
import com.google.common.collect.Lists;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResult;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author liugang
 * @since 2019/7/1 20:42
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class StatisticsCouponResult extends WeChatCommonResult {
	private static final long serialVersionUID = -2719633889508359386L;

	public StatisticsCouponResult() {
		this.listStatisticsCouponResultList = Lists.newArrayList();
	}

	@JSONField(name = "list")
	private List<StatisticsCouponResultList> listStatisticsCouponResultList;
}
