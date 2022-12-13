package com.liuchink.chinkutils.baidu.bean.suggestion;

import java.util.List;

import com.liuchink.chinkutils.baidu.bean.BaiDuMapResult;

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
public class PlaceSuggestionResp<T> extends BaiDuMapResult
		 {
	private List<T> result;
	private String xmlResult;
}
