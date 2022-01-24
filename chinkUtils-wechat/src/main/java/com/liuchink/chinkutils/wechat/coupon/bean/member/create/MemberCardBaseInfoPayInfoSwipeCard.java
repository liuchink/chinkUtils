package com.liuchink.chinkutils.wechat.coupon.bean.member.create;

import java.io.Serializable;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * @author liugang
 * @since 2018/8/2 14:52
 */
@Data
public class MemberCardBaseInfoPayInfoSwipeCard implements Serializable {
	private static final long serialVersionUID = 5123826940199126151L;
	@JSONField(name = "is_swipe_card")
	private Boolean isSwipeCard;
}
