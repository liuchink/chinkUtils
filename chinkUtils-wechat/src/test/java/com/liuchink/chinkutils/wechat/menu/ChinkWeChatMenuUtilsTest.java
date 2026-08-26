package com.liuchink.chinkutils.wechat.menu;

import com.google.common.collect.Lists;
import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;
import com.liuchink.chinkutils.wechat.menu.bean.*;
import com.liuchink.chinkutils.wechat.security.ChinkWeChatAccessTokenUtilsTest;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.List;

/**
 * @author liugang
 * @since 2023/2/6 15:49
 */
@Slf4j
public class ChinkWeChatMenuUtilsTest {
    public static final String accessToken =
        "79_By-ONa6JcGpdkjG3Dtu9s1HgkkB7Npn_XkKfj9wSu8ZRGbr4-MQMi9tcKi6JpGkWgj8-FrRdqw7euKNJ9Hh1y_XNbRvu8N1OILxrITOkZjJfyfw7TaDIG1Nuh5kEPHgAIANYQ";

    @Test
    public void createMenu() throws IOException, NoSuchAlgorithmException, KeyManagementException,
        InstantiationException, IllegalAccessException {
        List<WeChatCreateMenuButtonReq> listWeChatCreateMenuButtonReq = Lists.newArrayList();
        WeChatCreateMenuButtonReq weChatMenuButton1 = new WeChatCreateMenuButtonReq();
        weChatMenuButton1.setType("click");
        weChatMenuButton1.setName("今日歌曲");
        weChatMenuButton1.setKey("V1001_TODAY_MUSIC");
        WeChatCreateMenuButtonReq weChatMenuButton2 = new WeChatCreateMenuButtonReq();
        weChatMenuButton2.setName("菜单");
        WeChatCreateMenuSubButtonReq weChatMenuSubButtonResp1 = new WeChatCreateMenuSubButtonReq();
        weChatMenuSubButtonResp1.setType("view");
        weChatMenuSubButtonResp1.setName("搜索");
        weChatMenuSubButtonResp1.setUrl("http://www.soso.com/");
        WeChatCreateMenuSubButtonReq weChatMenuSubButtonResp2 = new WeChatCreateMenuSubButtonReq();
        weChatMenuSubButtonResp2.setType("click");
        weChatMenuSubButtonResp2.setName("赞一下我们");
        weChatMenuSubButtonResp2.setKey("V1001_GOOD");
        weChatMenuButton2.getSubButton().add(weChatMenuSubButtonResp1);
        weChatMenuButton2.getSubButton().add(weChatMenuSubButtonResp2);
        listWeChatCreateMenuButtonReq.add(weChatMenuButton1);
        listWeChatCreateMenuButtonReq.add(weChatMenuButton2);
        final WeChatCommonResp weChatCommonResp =
            ChinkWeChatMenuUtils.create(accessToken, listWeChatCreateMenuButtonReq);
        log.info("weChatCommonResp->{}", ChinkFastJson2Utils.toJsonString(weChatCommonResp));
    }

    @Test
    public void getCurrentSelfMenuInfo() throws IOException, NoSuchAlgorithmException, KeyManagementException,
        InstantiationException, IllegalAccessException {
        final WeChatCurrentSelfMenuResp weChatCurrentSelfMenuResp =
            ChinkWeChatMenuUtils.getCurrentSelfMenuInfo(accessToken);
        log.info("weChatCurrentSelfMenuResp->{}", ChinkFastJson2Utils.toJsonString(weChatCurrentSelfMenuResp));
    }

    @Test
    public void getMenu() throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        final WeChatGetMenuResp weChatGetMenuResp =
            ChinkWeChatMenuUtils.getMenu(ChinkWeChatAccessTokenUtilsTest.accessToken);
        log.info("weChatGetMenuResp->{}", ChinkFastJson2Utils.toJsonString(weChatGetMenuResp));
    }

    @Test
    public void deleteMenu() {}

    @Test
    public void createIndividualMenu() {}

    @Test
    public void deleteIndividualMenu() {}

    @Test
    public void testIndividualMenu() {}
}