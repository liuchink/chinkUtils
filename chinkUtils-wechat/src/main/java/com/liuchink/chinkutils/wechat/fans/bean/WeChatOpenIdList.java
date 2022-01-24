package com.liuchink.chinkutils.wechat.fans.bean;

import java.io.Serializable;
import java.util.List;

import com.alibaba.fastjson.annotation.JSONField;

import lombok.Data;

/**
 * 批量获取微信openid列表
 *
 * @author liugang
 * @since 2018/1/4 13:23
 */
@Data
public class WeChatOpenIdList implements Serializable {
	private static final long serialVersionUID = -6896346842060722926L;
	@JSONField(name = "openid")
	private List<String> listOpenId;
}
