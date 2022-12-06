package com.liuchink.chinkutils.wechat.menu.bean;

import com.alibaba.fastjson.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * 微信菜单返回结果集
 *
 * @author liugang
 * @since 2018/1/3 10:12
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class WeChatMenuResp extends WeChatCommonResp {
	private static final long serialVersionUID = 299616999744476807L;

	@JSONField(name = "is_menu_open")
	private Integer isMenuOpen;
	@JSONField(name = "selfmenu_info")
	private WeChatMenuSelfMenuInfoResp weChatMenuSelfMenuInfoResp;
}
