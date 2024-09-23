package com.liuchink.chinkutils.aliyun.sms;

import java.util.Map;

import org.junit.Test;

import com.alibaba.fastjson2.JSON;
import com.aliyun.dysmsapi20170525.models.SendSmsResponse;
import com.google.common.collect.Maps;
import com.liuchink.chinkutils.sms.aliyun.ChinkAliyunSmsUtils;
import com.liuchink.chinkutils.sms.aliyun.bean.AliyunSmsBatchSendReq;
import com.liuchink.chinkutils.sms.aliyun.bean.AliyunSmsQuerySendDetailsReq;
import com.liuchink.chinkutils.sms.aliyun.bean.AliyunSmsSendReq;

import lombok.extern.slf4j.Slf4j;

/**
 * @author liugang
 * @since 2023/7/6 16:26
 */
@Slf4j
public class ChinkAliyunSmsUtilsTest {

    @Test
    public void send() throws Exception {
        ChinkAliyunSmsUtils chinkAliyunSmsUtils =
            new ChinkAliyunSmsUtils("LTAIAJ0wARDUabpF", "DDzaapOHurADeguaNc3xRTxyGqCdHf");
        AliyunSmsSendReq aliyunSmsSendReq = new AliyunSmsSendReq();
        aliyunSmsSendReq.setPhone("18646006388");
        aliyunSmsSendReq.setSignName("万山科技");
        aliyunSmsSendReq.setTemplateCode("SMS_153716257");
        Map<String, String> map = Maps.newHashMap();
        map.put("code", "liuchink");
        aliyunSmsSendReq.setTemplateParam(JSON.toJSONString(map));
        final SendSmsResponse sendSmsResponse = chinkAliyunSmsUtils.send(aliyunSmsSendReq);
        log.info("sendSmsResponse:{}", JSON.toJSONString(sendSmsResponse));
    }

    @Test
    public void batchSend() throws Exception {
        ChinkAliyunSmsUtils chinkAliyunSmsUtils =
            new ChinkAliyunSmsUtils("LTAIAJ0wARDUabpF", "DDzaapOHurADeguaNc3xRTxyGqCdHf");
        AliyunSmsBatchSendReq aliyunSmsBatchSendReq = new AliyunSmsBatchSendReq();
        aliyunSmsBatchSendReq.getPhone().add("18646006388");
        aliyunSmsBatchSendReq.getPhone().add("17614510426");
        aliyunSmsBatchSendReq.getSignName().add("万山科技");
        aliyunSmsBatchSendReq.getSignName().add("万山科技");
        aliyunSmsBatchSendReq.setTemplateCode("SMS_153716257");
        Map<String, String> map = Maps.newHashMap();
        map.put("code", "123456");
        aliyunSmsBatchSendReq.getTemplateParam().add(JSON.toJSONString(map));
        map.put("code", "654321");
        aliyunSmsBatchSendReq.getTemplateParam().add(JSON.toJSONString(map));
        chinkAliyunSmsUtils.batchSend(aliyunSmsBatchSendReq);
    }

    @Test
    public void querySendDetails() throws Exception {
        ChinkAliyunSmsUtils chinkAliyunSmsUtils =
            new ChinkAliyunSmsUtils("LTAIAJ0wARDUabpF", "DDzaapOHurADeguaNc3xRTxyGqCdHf");
        AliyunSmsQuerySendDetailsReq aliyunSmsQuerySendDetailsReq = new AliyunSmsQuerySendDetailsReq();
        aliyunSmsQuerySendDetailsReq.setPhoneNumber("18646006388");
//        aliyunSmsQuerySendDetailsReq.setSendDate("20230707");
//        aliyunSmsQuerySendDetailsReq.setCurrentPage(1L);
//        aliyunSmsQuerySendDetailsReq.setPageSize(10L);
        chinkAliyunSmsUtils.querySendDetails(aliyunSmsQuerySendDetailsReq);
    }
}