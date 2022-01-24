package com.liuchink.chinkutils.wechat.coupon.bean.member.create;


import com.liuchink.chinkutils.wechat.coupon.bean.coupon.base.WeChatCouponAdvancedInfo;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 会员卡基础信息
 *
 * @author liugang
 * @since  2018/7/17 20:09
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class MemberCardAdvancedInfo extends WeChatCouponAdvancedInfo {
    private static final long serialVersionUID = -5525070584861731501L;
}
