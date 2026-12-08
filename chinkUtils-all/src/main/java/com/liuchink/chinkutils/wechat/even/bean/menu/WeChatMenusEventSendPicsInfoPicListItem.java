package com.liuchink.chinkutils.wechat.even.bean.menu;

import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;

/**
 *
 *
 * @author liuchink
 * @since 2017/5/28 22:51
 */
@Data
public class WeChatMenusEventSendPicsInfoPicListItem {
	@XStreamAlias("PicMd5Sum")
	private String picMd5Sum;
}
