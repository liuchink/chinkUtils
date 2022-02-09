package com.liuchink.chinkutils.baidu;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

import org.junit.Test;

import com.liuchink.chinkutils.baidu.bean.suggestion.PlaceSuggestionReq;
import com.liuchink.chinkutils.baidu.bean.suggestion.PlaceSuggestionResp;
import com.liuchink.chinkutils.baidu.bean.suggestion.PlaceSuggestionRespResult;

import lombok.extern.slf4j.Slf4j;

/**
 * @author liugang
 * @since 2022/2/9 13:55
 */
@Slf4j
public class ChinkBaiDuMapPlaceSuggestion2Test {

	@Test
	public void suggestion() throws NoSuchAlgorithmException, IOException,
			KeyManagementException {
		PlaceSuggestionReq placeSuggestionReq = new PlaceSuggestionReq();
		placeSuggestionReq.setQuery("中关");
		placeSuggestionReq.setRegion("北京");
		placeSuggestionReq.setCityLimit(Boolean.TRUE);
		placeSuggestionReq.setAk("0XGtTj444pQ1PN5lRqvH77Ui");
		PlaceSuggestionResp<PlaceSuggestionRespResult> suggestion = ChinkBaiDuMapPlaceSuggestion2Utils
				.suggestion(placeSuggestionReq);
		log.info("suggestion->{}", suggestion);
	}
}