package com.liuchink.chinkutils.wechat.even.bean.coupon;

import com.liuchink.chinkutils.wechat.even.bean.base.WeChatBaseEventReq;
import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 库存报警
 *
 * @author liugang
 * @since 2019/4/24 22:33
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatCouponInventoryrEventReq extends WeChatBaseEventReq {
	private static final long serialVersionUID = 9029199748285644668L;
	@XStreamAlias("CardId")
	private String cardId;
	@XStreamAlias("Detail")
	private String detail;
}
