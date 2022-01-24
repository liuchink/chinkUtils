package com.liuchink.chinkutils.wechat.even.bean.menu;

import java.io.Serializable;

import com.thoughtworks.xstream.annotations.XStreamAlias;

import lombok.Data;

/**
 *
 *
 * @author liugang
 * @since 2017/5/28 22:51
 */
@Data
public class WeChatMenusEventSendPicsInfoPicListItem implements Serializable {
	private static final long serialVersionUID = -4241779881701557066L;
	@XStreamAlias("PicMd5Sum")
	private String picMd5Sum;
}
