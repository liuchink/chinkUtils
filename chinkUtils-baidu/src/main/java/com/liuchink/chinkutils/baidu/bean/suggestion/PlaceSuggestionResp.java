package com.liuchink.chinkutils.baidu.bean.suggestion;

import java.io.Serializable;
import java.util.List;

import com.liuchink.chinkutils.baidu.bean.BaiDuMapResp;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author liugang
 * @since 2020/9/21 16:13
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class PlaceSuggestionResp<T> extends BaiDuMapResp
		implements Serializable {
	private static final long serialVersionUID = 1676552694729262052L;
	private List<T> result;
	private String xmlResult;
}
