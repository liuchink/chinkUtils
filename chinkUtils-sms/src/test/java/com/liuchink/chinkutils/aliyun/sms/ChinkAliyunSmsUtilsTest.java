package com.liuchink.chinkutils.aliyun.sms;

import java.util.Map;

import org.junit.Test;

import com.alibaba.fastjson2.JSON;
import com.google.common.collect.Maps;
import com.liuchink.chinkutils.date.ChinkDateFormatUtils;
import com.liuchink.chinkutils.date.ChinkDateValueUtils;
import com.liuchink.chinkutils.sms.aliyun.ChinkAliyunSmsUtils;
import com.liuchink.chinkutils.sms.aliyun.bean.req.AliyunQuerySendDetailsReq;
import com.liuchink.chinkutils.sms.aliyun.bean.req.AliyunSmsSendReq;
import com.liuchink.chinkutils.sms.aliyun.bean.resp.AliyunQuerySendDetailsResp;
import com.liuchink.chinkutils.sms.aliyun.bean.resp.AliyunSendSmsResp;

import lombok.extern.slf4j.Slf4j;

/**
 * @author liugang
 * @since 2023/7/6 16:26
 */
@Slf4j
public class ChinkAliyunSmsUtilsTest {

    @Test
    public void sendSms() throws Exception {
        AliyunSmsSendReq aliyunSmsSendReq = new AliyunSmsSendReq();
        aliyunSmsSendReq.setPhone("18646006388");
        aliyunSmsSendReq.setSignName("万山科技");
        aliyunSmsSendReq.setTemplateCode("SMS_153716257");
        Map<String, String> map = Maps.newHashMap();
        map.put("code", "liuchink");
        aliyunSmsSendReq.setTemplateParam(JSON.toJSONString(map));
        ChinkAliyunSmsUtils chinkAliyunSmsUtils =
            new ChinkAliyunSmsUtils("LTAIAJ0wARDUabpF", "DDzaapOHurADeguaNc3xRTxyGqCdHf");
        chinkAliyunSmsUtils.sendSms(aliyunSmsSendReq);
    }

    @Test
    public void querySendDetails() throws Exception {
        AliyunQuerySendDetailsReq aliyunQuerySendDetailsReq = new AliyunQuerySendDetailsReq();
        aliyunQuerySendDetailsReq.setPhoneNumber("18646006388");
        aliyunQuerySendDetailsReq.setBizId("586514927241052167^0");
        aliyunQuerySendDetailsReq
            .setSendDate(ChinkDateValueUtils.getNowDateTime().toString(ChinkDateFormatUtils.DATEFORMAT_YYYYMMDD));
        aliyunQuerySendDetailsReq.setPageSize(10);
        aliyunQuerySendDetailsReq.setCurrentPage(1);
        ChinkAliyunSmsUtils chinkAliyunSmsUtils =
            new ChinkAliyunSmsUtils("LTAIAJ0wARDUabpF", "DDzaapOHurADeguaNc3xRTxyGqCdHf");
        chinkAliyunSmsUtils.querySendDetails(aliyunQuerySendDetailsReq);
    }

    @Test
    public void test1() {
        String str =
            "{\"Message\":\"OK\",\"RequestId\":\"000D693D-0486-5C88-BE23-4F44C97ECA9D\",\"Code\":\"OK\",\"BizId\":\"586514927241052167^0\"}";
        final AliyunSendSmsResp aliyunSendSmsResp = JSON.parseObject(str, AliyunSendSmsResp.class);
        log.info("aliyunSmsResp:{}", aliyunSendSmsResp);
    }

    @Test
    public void test2() {
        String str =
            "{\"TotalCount\":1,\"Message\":\"OK\",\"RequestId\":\"0494D7DB-0458-5EE0-8523-24F858AA7FCA\",\"Code\":\"OK\",\"SmsSendDetailDTOs\":{\"SmsSendDetailDTO\":[{\"TemplateCode\":\"SMS_153716257\",\"ReceiveDate\":\"2024-09-25 13:10:57\",\"PhoneNum\":\"18646006388\",\"Content\":\"【万山科技】您的验证码为:liuchink，十分钟内有效。\",\"SendStatus\":3,\"SendDate\":\"2024-09-25 13:10:52\",\"ErrCode\":\"DELIVERED\"}]}}";
        final AliyunQuerySendDetailsResp aliyunQuerySendDetailsResp = JSON.parseObject(str, AliyunQuerySendDetailsResp.class);
        log.info("aliyunQuerySendDetailsResp:{}", aliyunQuerySendDetailsResp);
    }
    // @Test
    // public void send() throws Exception {
    // ChinkAliyunSmsUtils chinkAliyunSmsUtils =
    // new ChinkAliyunSmsUtils("LTAIAJ0wARDUabpF", "DDzaapOHurADeguaNc3xRTxyGqCdHf");
    // AliyunSmsSendReq aliyunSmsSendReq = new AliyunSmsSendReq();
    // aliyunSmsSendReq.setPhone("18646006388");
    // aliyunSmsSendReq.setSignName("万山科技");
    // aliyunSmsSendReq.setTemplateCode("SMS_153716257");
    // Map<String, String> map = Maps.newHashMap();
    // map.put("code", "liuchink");
    // aliyunSmsSendReq.setTemplateParam(JSON.toJSONString(map));
    // final SendSmsResponse sendSmsResponse = chinkAliyunSmsUtils.send(aliyunSmsSendReq);
    // log.info("sendSmsResponse:{}", JSON.toJSONString(sendSmsResponse));
    // }
    //
    // @Test
    // public void batchSend() throws Exception {
    // ChinkAliyunSmsUtils chinkAliyunSmsUtils =
    // new ChinkAliyunSmsUtils("LTAIAJ0wARDUabpF", "DDzaapOHurADeguaNc3xRTxyGqCdHf");
    // AliyunSmsBatchSendReq aliyunSmsBatchSendReq = new AliyunSmsBatchSendReq();
    // aliyunSmsBatchSendReq.getPhone().add("18646006388");
    // aliyunSmsBatchSendReq.getPhone().add("17614510426");
    // aliyunSmsBatchSendReq.getSignName().add("万山科技");
    // aliyunSmsBatchSendReq.getSignName().add("万山科技");
    // aliyunSmsBatchSendReq.setTemplateCode("SMS_153716257");
    // Map<String, String> map = Maps.newHashMap();
    // map.put("code", "123456");
    // aliyunSmsBatchSendReq.getTemplateParam().add(JSON.toJSONString(map));
    // map.put("code", "654321");
    // aliyunSmsBatchSendReq.getTemplateParam().add(JSON.toJSONString(map));
    // chinkAliyunSmsUtils.batchSend(aliyunSmsBatchSendReq);
    // }
    //
    // @Test
    // public void querySendDetails() throws Exception {
    // ChinkAliyunSmsUtils chinkAliyunSmsUtils =
    // new ChinkAliyunSmsUtils("LTAIAJ0wARDUabpF", "DDzaapOHurADeguaNc3xRTxyGqCdHf");
    // AliyunSmsQuerySendDetailsReq aliyunSmsQuerySendDetailsReq = new AliyunSmsQuerySendDetailsReq();
    // aliyunSmsQuerySendDetailsReq.setPhoneNumber("18646006388");
    //// aliyunSmsQuerySendDetailsReq.setSendDate("20230707");
    //// aliyunSmsQuerySendDetailsReq.setCurrentPage(1L);
    //// aliyunSmsQuerySendDetailsReq.setPageSize(10L);
    // chinkAliyunSmsUtils.querySendDetails(aliyunSmsQuerySendDetailsReq);
    // }
}