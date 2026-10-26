package com.liuchink.chinkutils.tianditu;

import com.liuchink.chinkutils.tianditu.bean.GeoCoderRequest;
import com.liuchink.chinkutils.tianditu.bean.GeoCoderResponse;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;

/**
 * @author liugang
 * @since 2024/03/20 10:02
 */
@Slf4j
public class ChinkTianDiTuWebApiUtilsTest {

    @Test
    public void geocoder() throws Exception {
        GeoCoderRequest geoCoderRequest = new GeoCoderRequest();
        geoCoderRequest.setKeyWord("黑龙江省哈尔滨市南岗区联通大厦");
        geoCoderRequest.setTk("827807bea248ca55d59c41a5f9f862e2");
        final GeoCoderResponse geoCoderResponse = ChinkTianDiTuWebApiUtils.geocoder(geoCoderRequest);
        log.info("geocoder response:{}", geoCoderResponse);
    }
}