package com.liuchink.chinkutils.baidu;

import com.liuchink.chinkutils.baidu.bean.BaiDuMapResp;
import com.liuchink.chinkutils.baidu.bean.placesearch.PlaceSearchDetailReq;
import com.liuchink.chinkutils.baidu.bean.placesearch.PlaceSearchRadiusReq;
import com.liuchink.chinkutils.baidu.bean.placesearch.PlaceSearchRegionReq;
import com.liuchink.chinkutils.baidu.bean.placesearch.PlaceSearchResp;
import com.liuchink.chinkutils.json.ChinkFastJsonUtils;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

import static org.junit.Assert.*;

/**
 * @author liugang
 * @since 2022/2/8 13:51
 */
@Slf4j
public class ChinkBaiDuMapPlaceSearch2Test {

	@Test
	public void placeSearchRegion() throws NoSuchAlgorithmException, IOException,
			KeyManagementException {
		PlaceSearchRegionReq placeSearchRegionReq = new PlaceSearchRegionReq();
		placeSearchRegionReq.setQuery("ATM机");
		placeSearchRegionReq.setTag("银行");
		placeSearchRegionReq.setRegion("北京");
		placeSearchRegionReq.setAk("0XGtTj444pQ1PN5lRqvH77Ui1");
		BaiDuMapResp<PlaceSearchResp> placeSearchRespBaiDuMapResp = ChinkBaiDuMapPlaceSearch2
				.placeSearchRegion(placeSearchRegionReq);
		log.info("placeSearchRespBaiDuMapResp->{}", ChinkFastJsonUtils
				.toJsonStringByNoNull(placeSearchRespBaiDuMapResp));
	}

	@Test
	public void placeSearchRadius() throws NoSuchAlgorithmException,
			IOException, KeyManagementException {
		PlaceSearchRadiusReq placeSearchRadiusReq = new PlaceSearchRadiusReq();
		placeSearchRadiusReq.setQuery("ATM机");
		placeSearchRadiusReq.setLocation("39.915,116.404");
		placeSearchRadiusReq.setRadius("2000");
		placeSearchRadiusReq.setAk("0XGtTj444pQ1PN5lRqvH77Ui");
		BaiDuMapResp<PlaceSearchResp> placeSearchRespBaiDuMapResp = ChinkBaiDuMapPlaceSearch2
				.placeSearchRadius(placeSearchRadiusReq);
		log.info("placeSearchRespBaiDuMapResp->{}", ChinkFastJsonUtils
				.toJsonStringByNoNull(placeSearchRespBaiDuMapResp));
	}
	@Test
	public void placeSearchDetail() throws NoSuchAlgorithmException,
			IOException, KeyManagementException {
		PlaceSearchDetailReq placeSearchDetailReq = new PlaceSearchDetailReq();
		placeSearchDetailReq.setUid("08f1f1f5a23b39ca88db73e6");
		placeSearchDetailReq.setAk("0XGtTj444pQ1PN5lRqvH77Ui");
		BaiDuMapResp<PlaceSearchResp> placeSearchRespBaiDuMapResp = ChinkBaiDuMapPlaceSearch2
				.placeSearchDetail(placeSearchDetailReq);
		log.info("placeSearchRespBaiDuMapResp->{}", ChinkFastJsonUtils
				.toJsonStringByNoNull(placeSearchRespBaiDuMapResp));
	}
}