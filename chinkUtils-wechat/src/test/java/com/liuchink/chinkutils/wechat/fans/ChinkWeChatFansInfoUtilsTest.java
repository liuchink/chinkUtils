package com.liuchink.chinkutils.wechat.fans;

import com.google.common.collect.Lists;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;
import com.liuchink.chinkutils.wechat.fans.bean.user.*;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.List;

/**
 * @author 刘钢
 * @since 2022/12/5 15:09
 */
@Slf4j
public class ChinkWeChatFansInfoUtilsTest {
    public final static String accessToken =
        "65_ty_jaVSzdn8rVAdOG1vy9Q3TRiffKbedKE3xf_5VQVxwR3SuTWE2Ef-NRZuVTuNfR83hpN-9atbSnhq68adyqtd7u_K-mjr12xioufOskMecVM3AFfAQklKpFXEAREbAFAPGT";

    @Test
    public void getUserInfo() throws IOException, NoSuchAlgorithmException, KeyManagementException,
        InstantiationException, IllegalAccessException {
        final WeChatFansInfoResp userInfo =
            ChinkWeChatFansInfoUtils.getUserInfo(accessToken, "oi2hs5vbsy5xdz-gMQWA9V7DWSI4");
        log.info("userInfo->{}", userInfo);
    }

    @Test
    public void getFansList() throws IOException, NoSuchAlgorithmException, KeyManagementException,
        InstantiationException, IllegalAccessException {
        final WeChatFansListResp fansList = ChinkWeChatFansInfoUtils.getFansList(accessToken, "");
        log.info("fansList->{}", fansList);
    }

    @Test
    public void batchGet() throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        WeChatFansBatchGet weChatFansBatchGet = new WeChatFansBatchGet();
        WeChatFansBatchGetUserList weChatFansBatchGetUserList = new WeChatFansBatchGetUserList();
        weChatFansBatchGetUserList.setOpenId("oi2hs5vbsy5xdz-gMQWA9V7DWSI4");
        weChatFansBatchGet.getUserList().add(weChatFansBatchGetUserList);
        final WeChatFansBatchGetResp batchget = ChinkWeChatFansInfoUtils.batchGet(accessToken, weChatFansBatchGet);
        log.info("batchget->{}", batchget);
    }

    @Test
    public void batchBlackList() throws IOException, NoSuchAlgorithmException, KeyManagementException,
        InstantiationException, IllegalAccessException {
        List<String> list = Lists.newArrayList();
        list.add("oi2hs5vbsy5xdz-gMQWA9V7DWSI4");
        final WeChatCommonResp weChatCommonResp = ChinkWeChatFansInfoUtils.batchBlackList(accessToken, list);
        log.info("weChatCommonResp->{}", weChatCommonResp);
    }

    @Test
    public void batchUnBlackList() throws IOException, NoSuchAlgorithmException, KeyManagementException,
        InstantiationException, IllegalAccessException {
        List<String> list = Lists.newArrayList();
        list.add("oi2hs5vbsy5xdz-gMQWA9V7DWSI4");
        final WeChatCommonResp weChatCommonResp = ChinkWeChatFansInfoUtils.batchUnBlackList(accessToken, list);
        log.info("weChatCommonResp->{}", weChatCommonResp);
    }

    @Test
    public void getBlackList() throws IOException, NoSuchAlgorithmException, KeyManagementException,
        InstantiationException, IllegalAccessException {
        String openId = "oi2hs5vbsy5xdz-gMQWA9V7DWSI4";
        final WeChatGetBlackListResp weChatGetBlackListResp =
            ChinkWeChatFansInfoUtils.getBlackList(accessToken, openId);
        log.info("WeChatGetBlackListResponse->{}", weChatGetBlackListResp);
    }

    @Test
    public void getUserInfoSns() throws IOException, NoSuchAlgorithmException, KeyManagementException,
        InstantiationException, IllegalAccessException {
        String openId = "oi2hs5vbsy5xdz-gMQWA9V7DWSI4";
        final WeChatFansInfoSnsResp weChatFansInfoSnsResp =
            ChinkWeChatFansInfoUtils.getUserInfoSns(accessToken, openId);
        log.info("WeChatFansInfoSnsResponse->{}", weChatFansInfoSnsResp);
    }
}