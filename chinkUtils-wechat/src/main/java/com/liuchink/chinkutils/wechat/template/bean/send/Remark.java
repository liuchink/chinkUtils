package com.liuchink.chinkutils.wechat.template.bean.send;

import java.io.Serializable;

import lombok.Data;

/**
 * @author liugang
 * @since 2018/1/4 14:59
 */
@Data
public class Remark implements Serializable {
	private static final long serialVersionUID = 4299274768224705920L;
	private String value;
	private String color;

}
