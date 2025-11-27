package com.liuchink.chinkutils.aliyun.dysms;

import cn.hutool.core.util.RandomUtil;
import com.aliyun.dysmsapi20170525.models.SendSmsRequest;
import com.aliyun.dysmsapi20170525.models.SendSmsResponse;
import com.google.common.collect.Maps;
import com.liuchink.chinkutils.aliyun.ChinkAliyunClient;
import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;

import java.util.Map;

/**
 * @author liugang
 * @since 2024/12/3 13:57
 */
@Slf4j
public class ChinkAliyunSmsUtilsTest {

    @Test
    public void sendSms() throws Exception {
        ChinkAliyunClient chinkAliyunClient = new ChinkAliyunClient();
        SendSmsRequest sendSmsRequest = new SendSmsRequest();
        sendSmsRequest.setPhoneNumbers("18646006388");
        sendSmsRequest.setSignName("万山科技");
        sendSmsRequest.setTemplateCode("SMS_241075154");
        Map<String, String> map = Maps.newHashMap();
        map.put("code", RandomUtil.randomNumbers(6));
        sendSmsRequest.setTemplateParam(ChinkFastJson2Utils.toJsonString(map));
        final SendSmsResponse sendSmsResponse = ChinkAliyunSmsUtils.sendSms(
            chinkAliyunClient.getDysmsapi20170525Client("LTAIAJ0wARDUabpF", "DDzaapOHurADeguaNc3xRTxyGqCdHf"),
            sendSmsRequest);
        log.debug("aliyun-sendSms-resp：{}", ChinkFastJson2Utils.toJsonString(sendSmsResponse));
    }

    @Test
    public void querySendDetails() {}
}