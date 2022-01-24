package com.liuchink.chinkutils.wechat.mini.qrcode.bean;

import java.io.File;
import java.io.Serializable;

import com.liuchink.chinkutils.wechat.common.bean.ErrorInfo;

import lombok.Data;

/**
 * @author liugang
 * @since 2018/11/28 10:37
 */
@Data
public class WeChatMiniCodeResult implements Serializable {
	private static final long serialVersionUID = 6168931151295090214L;
	private ErrorInfo errorInfo;
	private byte[] qrStr;
	private String qrStrBase64;
	private File file;

	public WeChatMiniCodeResult() {
		this.errorInfo = new ErrorInfo();
	}
}
