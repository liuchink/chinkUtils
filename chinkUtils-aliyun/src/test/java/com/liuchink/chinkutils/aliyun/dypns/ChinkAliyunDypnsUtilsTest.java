package com.liuchink.chinkutils.aliyun.dypns;

import com.liuchink.chinkutils.aliyun.dypns.bean.AliyunDypnsGetMobileReq;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * @author liugang
 * @since 2023/7/7 9:56
 */
public class ChinkAliyunDypnsUtilsTest {

    @Test
    public void getMobile() throws Exception {
        ChinkAliyunDypnsUtils chinkAliyunDypnsUtils =
            new ChinkAliyunDypnsUtils("LTAI5tHGnRU2mHtwQ2LmAYY2", "Y4ONXfhhNGoJTGSVRINMvPGBALLIVl");
        AliyunDypnsGetMobileReq aliyunDypnsGetMobileReq = new AliyunDypnsGetMobileReq();
        aliyunDypnsGetMobileReq.setAccessToken("12345");
        chinkAliyunDypnsUtils.getMobile(aliyunDypnsGetMobileReq);
    }

    @Test
    public void verifyMobile() {}
}