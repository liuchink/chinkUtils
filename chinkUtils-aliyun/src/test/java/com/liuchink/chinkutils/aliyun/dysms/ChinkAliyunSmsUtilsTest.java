package com.liuchink.chinkutils.aliyun.dysms;

import java.util.Map;

import org.junit.Test;

import com.aliyun.dysmsapi20170525.models.SendSmsRequest;
import com.google.common.collect.Maps;
import com.liuchink.chinkutils.json.ChinkFastJson2Utils;

import cn.hutool.core.util.RandomUtil;

/**
 * @author liugang
 * @since 2024/12/3 13:57
 */
public class ChinkAliyunSmsUtilsTest {

    @Test
    public void sendSms() throws Exception {
        ChinkAliyunSmsUtils chinkAliyunSmsUtils =
            new ChinkAliyunSmsUtils("LTAIAJ0wARDUabpF", "DDzaapOHurADeguaNc3xRTxyGqCdHf");
        SendSmsRequest sendSmsRequest = new SendSmsRequest();
        sendSmsRequest.setPhoneNumbers("18646006388");
        sendSmsRequest.setSignName("万山科技");
        sendSmsRequest.setTemplateCode("SMS_241075154");
        Map<String, String> map = Maps.newHashMap();
        map.put("code", RandomUtil.randomNumbers(6));
        sendSmsRequest.setTemplateParam(ChinkFastJson2Utils.toJsonString(map));
        chinkAliyunSmsUtils.sendSms(sendSmsRequest);
    }

    @Test
    public void querySendDetails() {}
}