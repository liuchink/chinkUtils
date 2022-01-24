package com.liuchink.chinkutils.wechat.template.bean.send;

import java.io.Serializable;
import java.util.List;

import com.google.common.collect.Lists;

import lombok.Data;

/**
 * @author liugang
 * @since 2018/1/4 14:59
 */
@Data
public class TemplateContent implements Serializable {
	private static final long serialVersionUID = -2009213145236055617L;
	private First first;
	private List<KeyWord> listKeyWord;
	private Remark remark;

	public TemplateContent() {
		this.first = new First();
		this.listKeyWord = Lists.newArrayList();
		this.remark = new Remark();
	}
}
