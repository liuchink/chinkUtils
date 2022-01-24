package com.liuchink.chinkutils.wechat.template.bean.send;

import java.io.Serializable;

import lombok.Data;

/**
 * @author liugang
 * @since 2018/1/4 14:59
 */
@Data
public class MiniProgram implements Serializable {
	private static final long serialVersionUID = 5765932125044959927L;
	private String appId;
	private String pagePath;

}
