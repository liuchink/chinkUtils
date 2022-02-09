package com.liuchink.chinkutils.baidu;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

import org.junit.Test;

import com.liuchink.chinkutils.baidu.bean.weather.WeatherReq;
import com.liuchink.chinkutils.baidu.bean.weather.WeatherResp;
import com.liuchink.chinkutils.baidu.bean.weather.WeatherRespResult;

import lombok.extern.slf4j.Slf4j;

/**
 * @author liugang
 * @since 2022/2/9 14:36
 */
@Slf4j
public class ChinkBaiDuMapWeatherTest {

	@Test
	public void weather() throws NoSuchAlgorithmException, IOException,
			KeyManagementException {
		WeatherReq weatherReq = new WeatherReq();
		weatherReq.setDistrictId("230103");
		weatherReq.setAk("0XGtTj444pQ1PN5lRqvH77Ui");
		weatherReq.setDataType("now");
		WeatherResp<WeatherRespResult> weather = ChinkBaiDuMapWeatherUtils
				.weather(weatherReq);
		log.info("weather->{}", weather);
	}
}