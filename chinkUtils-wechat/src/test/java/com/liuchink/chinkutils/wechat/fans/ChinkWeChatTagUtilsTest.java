package com.liuchink.chinkutils.wechat.fans;

import com.google.common.collect.Lists;
import com.liuchink.chinkutils.wechat.fans.bean.tag.*;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.List;

/**
 * @author 刘钢
 * @since 2022/12/5 15:37
 */
@Slf4j
public class ChinkWeChatTagUtilsTest {
    public static final String accessToken =
        "63_gUFONRaIsyAiz6idVPd40kY-SSSjT9Cab3andYzvJmawj_VRCzHz5X2yZLoi0vSuumfXSU_3KlXvbdcgqcIGkqgoIra-D9k1OjyADXzd1E_OBw0zSOAmWxx6d6gAONiAAARFE";

    @Test
    public void createTag() throws IOException, NoSuchAlgorithmException, KeyManagementException,
        InstantiationException, IllegalAccessException {
        WeChatCreateTagReq weChatCreateTagReq = new WeChatCreateTagReq();
        WeChatCreateTagName weChatCreateTagName = new WeChatCreateTagName();
        weChatCreateTagName.setName("黑龙江");
        weChatCreateTagReq.setTag(weChatCreateTagName);
        final WeChatCreateTagResp weChatCreateTagResp = ChinkWeChatTagUtils.createTag(accessToken, weChatCreateTagReq);
        log.info("WeChatCreateTagResult:{}", weChatCreateTagResp);
    }

    @Test
    public void getTag() throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        final WeChatGetTagResp weChatGetTagResp = ChinkWeChatTagUtils.getTag(accessToken);
        log.info("WeChatGetTagResult:{}", weChatGetTagResp);
    }

    @Test
    public void updateTag() throws IOException, NoSuchAlgorithmException, KeyManagementException,
        InstantiationException, IllegalAccessException {
        WeChatUpdateTagReq weChatUpdateTagReq = new WeChatUpdateTagReq();
        WeChatUpdateTagId weChatUpdateTagId = new WeChatUpdateTagId();
        weChatUpdateTagId.setId("100");
        weChatUpdateTagId.setName("哈尔滨123");
        weChatUpdateTagReq.setTag(weChatUpdateTagId);
        final WeChatUpdateTagResp weChatUpdateTagResp = ChinkWeChatTagUtils.updateTag(accessToken, weChatUpdateTagReq);
        log.info("WeChatGetTagResult:{}", weChatUpdateTagResp);
    }

    @Test
    public void deleteTag() throws IOException, NoSuchAlgorithmException, KeyManagementException,
        InstantiationException, IllegalAccessException {
        WeChatDeleteTagReq weChatDeleteTagReq = new WeChatDeleteTagReq();
        WeChatDeleteTagId weChatDeleteTagId = new WeChatDeleteTagId();
        weChatDeleteTagId.setId("100");
        weChatDeleteTagReq.setTag(weChatDeleteTagId);
        final WeChatDeleteTagResp weChatDeleteTagResp = ChinkWeChatTagUtils.deleteTag(accessToken, weChatDeleteTagReq);
        log.info("WeChatGetTagResult:{}", weChatDeleteTagResp);
    }

    @Test
    public void getTagUserInfo() throws IOException, NoSuchAlgorithmException, KeyManagementException,
        InstantiationException, IllegalAccessException {
        WeChatGetTagUserInfoReq weChatGetTagUserInfoReq = new WeChatGetTagUserInfoReq();
        weChatGetTagUserInfoReq.setTagid("101");
        final WeChatGetTagUserInfoResp weChatGetTagUserInfoResp =
            ChinkWeChatTagUtils.getTagUserInfo(accessToken, weChatGetTagUserInfoReq);
        log.info("weChatGetTagUserInfoResp:{}", weChatGetTagUserInfoResp);
    }

    @Test
    public void batchTagUserInfo() throws IOException, NoSuchAlgorithmException, KeyManagementException,
        InstantiationException, IllegalAccessException {
        WeChatBatchMakeTagReq weChatBatchMakeTagReq = new WeChatBatchMakeTagReq();
        List<String> list = Lists.newArrayList();
        list.add("oi2hs5vbsy5xdz-gMQWA9V7DWSI4");
        weChatBatchMakeTagReq.setOpenidList(list);
        weChatBatchMakeTagReq.setTagId("101");
        final WeChatBatchMakeTagResp weChatBatchMakeTagResp =
            ChinkWeChatTagUtils.batchTagUserInfo(accessToken, weChatBatchMakeTagReq);
        log.info("weChatBatchMakeTagResult:{}", weChatBatchMakeTagResp);
    }

    @Test
    public void getIdList() throws IOException, NoSuchAlgorithmException, KeyManagementException,
        InstantiationException, IllegalAccessException {
        final WeChatGetGetIdListResp weChatGetGetIdListResp =
            ChinkWeChatTagUtils.getIdList(accessToken, "oi2hs5vbsy5xdz-gMQWA9V7DWSI4");
        log.info("WeChatGetGetIdListResult:{}", weChatGetGetIdListResp);
    }
}