package com.liuchink.chinkutils.baidu;

import com.liuchink.chinkutils.baidu.bean.placesearch.*;
import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;

/**
 * @author liugang
 * @since 2022/2/8 13:51
 */
@Slf4j
public class ChinkBaiDuMapPlaceSearch2Test {

	@Test
	public void placeSearchRegion() throws Exception {
		PlaceSearchRegionReq placeSearchRegionReq = new PlaceSearchRegionReq();
		placeSearchRegionReq.setQuery("ATM机");
		placeSearchRegionReq.setTag("银行");
		placeSearchRegionReq.setRegion("北京");
		placeSearchRegionReq.setAk("0XGtTj444pQ1PN5lRqvH77Ui");
		PlaceSearchResp<PlaceSearchRespResult> placeSearchRespBaiDuMapResp = ChinkBaiDuMapPlaceSearch2Utils
				.placeSearchRegion(placeSearchRegionReq);
		log.info("placeSearchRespBaiDuMapResp->{}", ChinkFastJson2Utils
				.toJsonStringByNoNull(placeSearchRespBaiDuMapResp));
	}

	@Test
	public void placeSearchRadius() throws Exception {
		PlaceSearchRadiusReq placeSearchRadiusReq = new PlaceSearchRadiusReq();
		placeSearchRadiusReq.setQuery("ATM机");
		placeSearchRadiusReq.setLocation("39.915,116.404");
		placeSearchRadiusReq.setRadius("2000");
		placeSearchRadiusReq.setAk("0XGtTj444pQ1PN5lRqvH77Ui");
		PlaceSearchResp<PlaceSearchRespResult> placeSearchRespBaiDuMapResp = ChinkBaiDuMapPlaceSearch2Utils
				.placeSearchRadius(placeSearchRadiusReq);
		log.info("placeSearchRespBaiDuMapResp->{}", ChinkFastJson2Utils
				.toJsonStringByNoNull(placeSearchRespBaiDuMapResp));
	}

	@Test
	public void placeSearchDetail() throws Exception {
		PlaceSearchDetailReq placeSearchDetailReq = new PlaceSearchDetailReq();
		placeSearchDetailReq.setUid("08f1f1f5a23b39ca88db73e6");
		placeSearchDetailReq.setAk("0XGtTj444pQ1PN5lRqvH77Ui");
		PlaceSearchResp<PlaceSearchRespResult> placeSearchRespBaiDuMapResp = ChinkBaiDuMapPlaceSearch2Utils
				.placeSearchDetail(placeSearchDetailReq);
		log.info("placeSearchRespBaiDuMapResp->{}", ChinkFastJson2Utils
				.toJsonStringByNoNull(placeSearchRespBaiDuMapResp));
	}
}