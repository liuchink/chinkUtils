package com.liuchink.chinkutils.wechat.menu.bean;


import com.alibaba.fastjson2.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 微信菜单返回结果集
 *
 * @author liuchink
 * @since 2018/1/3 10:12
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatCreateIndividualMenuResp extends WeChatCommonResp {

	@JSONField(name = "menuid")
	private String menuid;
}
