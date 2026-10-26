package com.liuchink.chinkutils.baidu;

import com.liuchink.chinkutils.baidu.bean.geocoding.*;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;

/**
 * @author liugang
 * @since 2022/2/9 14:08
 */
@Slf4j
public class ChinkBaiDuMapGeocoding3Test {

	@Test
	public void geocoding() throws Exception {
		GeocodingReq geocodingReq = new GeocodingReq();
		geocodingReq.setAddress("黑龙江省哈尔滨是南岗区国民街沈老头包子");
		geocodingReq.setAk("0XGtTj444pQ1PN5lRqvH77Ui");
		GeocodingResp<GeocodingRespResult> geocoding = ChinkBaiDuMapGeocoding3Utils
				.geocoding(geocodingReq);
		log.info("geocoding->{}", geocoding);

	}

	@Test
	public void reverGeocoding() throws Exception {
		ReverseGeocodingReq reverseGeocodingReq = new ReverseGeocodingReq();
		reverseGeocodingReq.setLocation("43.67432652639998,126.63157571595284");
		reverseGeocodingReq.setAk("0XGtTj444pQ1PN5lRqvH77Ui");
		ReverseGeocodingResp<ReverseGeocodingRespResult> reverGeocoding = ChinkBaiDuMapGeocoding3Utils
				.reverGeocoding(reverseGeocodingReq);
		log.info("reverseGeocodingRespBaiDuMapResp->{}", reverGeocoding);
	}
}