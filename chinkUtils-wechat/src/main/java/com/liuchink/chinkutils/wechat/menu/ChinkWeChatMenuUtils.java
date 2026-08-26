package com.liuchink.chinkutils.wechat.menu;

import com.google.common.collect.Maps;
import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.liuchink.chinkutils.wechat.common.ChinkWeChatSendRequestUtils;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;
import com.liuchink.chinkutils.wechat.menu.bean.*;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Map;

/**
 * 微信菜单管理工具类
 *
 * @author liugang
 * @since 2020/12/28 9:43
 */
@Slf4j
public final class ChinkWeChatMenuUtils {

    private ChinkWeChatMenuUtils() {}

    /**
     * 微信自定义菜单创建接口
     *
     * @param accessToken accessToken
     * @param listWeChatCreateMenuButtonReq 微信菜单集合
     * @return java.lang.String
     * @author liugang
     * @since 2020/12/28 9:43
     */
    public static WeChatCommonResp create(String accessToken,
        List<WeChatCreateMenuButtonReq> listWeChatCreateMenuButtonReq) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/menu/create?access_token=" + accessToken;
        Map<String, Object> map = Maps.newHashMap();
        for (WeChatCreateMenuButtonReq weChatCreateMenuButtonReq : listWeChatCreateMenuButtonReq) {
            if (StringUtils.isNotBlank(weChatCreateMenuButtonReq.getType())) {
                weChatCreateMenuButtonReq.setType(weChatCreateMenuButtonReq.getType().toLowerCase());
            }
            if (weChatCreateMenuButtonReq.getSubButton().isEmpty()) {
                weChatCreateMenuButtonReq.setSubButton(null);
            } else {
                for (WeChatCreateMenuSubButtonReq weChatCreateMenuSubButtonReq : weChatCreateMenuButtonReq
                    .getSubButton()) {
                    if (StringUtils.isNotBlank(weChatCreateMenuSubButtonReq.getType())) {
                        weChatCreateMenuSubButtonReq.setType(weChatCreateMenuSubButtonReq.getType().toLowerCase());
                    }
                }
            }
        }
        map.put("button", listWeChatCreateMenuButtonReq);
        String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(map);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatCommonResp.class, url, postValue,
            "chinkUtils-wechat-menu-createMenu");
    }

    /**
     * 查询自定义菜单信息
     *
     * @param accessToken accessToken
     * @return com.liuchink.chinkutils.menu.bean.WeChatMenuResult
     * @author liugang
     * @since 2020/12/28 9:43
     */

    public static WeChatCurrentSelfMenuResp getCurrentSelfMenuInfo(String accessToken) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/get_current_selfmenu_info?access_token=" + accessToken;
        return ChinkWeChatSendRequestUtils.sendGetRequest(WeChatCurrentSelfMenuResp.class, url,
            "chinkUtils-wechat-menu-getCurrentSelfMenuInfo");
    }

    /**
     *
     * 获取自定义菜单配置
     *
     * @param accessToken accessToken
     *
     * @return com.liuchink.chinkutils.wechat.menu.bean.WeChatCurrentSelfMenuResp
     * @author liugang
     * @since 2026/8/26 9:56
     */
    public static WeChatGetMenuResp getMenu(String accessToken) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/menu/get?access_token=" + accessToken;
        return ChinkWeChatSendRequestUtils.sendGetRequest(WeChatGetMenuResp.class, url,
            "chinkUtils-wechat-menu-getMenu");
    }

    /**
     * 微信自定义菜单删除接口
     *
     * @param accessToken accessToken
     * @return com.liuchink.chinkutils.error.bean.ErrorInfo
     * @author liugang
     * @since 2020/12/28 9:43
     */

    public static WeChatCommonResp deleteMenu(String accessToken) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/menu/delete?access_token=" + accessToken;
        return ChinkWeChatSendRequestUtils.sendGetRequest(WeChatCommonResp.class, url,
            "chinkUtils-wechat-menu-deleteMenu");
    }

    // -----------------------个性化菜单-----------------------
    /**
     * 微信创建个性化菜单
     *
     * @param accessToken accessToken
     * @param listWeChatCreateMenuButtonReq listWeChatMenuButtonReq
     * @param weChatCreateMenuMatchrule weChatMenuIndividual
     * @return com.liuchink.chinkutils.menu.bean.WeChatMenuResult
     * @author liugang
     * @since 2020/12/28 9:43
     */
    public static WeChatCreateIndividualMenuResp createIndividualMenu(String accessToken,
        List<WeChatCreateMenuButtonReq> listWeChatCreateMenuButtonReq,
        WeChatCreateMenuMatchrule weChatCreateMenuMatchrule) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/menu/addconditional?access_token=" + accessToken;
        Map<String, Object> map = Maps.newHashMap();
        map.put("button", listWeChatCreateMenuButtonReq);
        map.put("matchrule", weChatCreateMenuMatchrule);
        String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(map);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatCreateIndividualMenuResp.class, url, postValue,
            "chinkUtils-wechat-menu-createIndividualMenu");
    }

    /**
     * 微信删除个性化菜单
     *
     * @param accessToken accessToken
     * @param menuId menuId
     * @return com.liuchink.chinkutils.menu.bean.WeChatMenuResult
     * @author liugang
     * @since 2020/12/28 9:43
     */
    public static WeChatCommonResp deleteIndividualMenu(String accessToken, String menuId) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/menu/delconditional?access_token=" + accessToken;
        Map<String, String> map = Maps.newHashMap();
        map.put("menuid", menuId);
        String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(map);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatCurrentSelfMenuResp.class, url, postValue,
            "chinkUtils-wechat-menu-deleteIndividualMenu");
    }

    /**
     * 微信测试个性化菜单匹配结果
     *
     * @param accessToken accessToken
     * @param userId userId
     * @return com.liuchink.chinkutils.wechat.menu.result.WeChatTestMenuResult
     * @author liugang
     * @since 2020/12/28 9:43
     */
    public static WeChatTestMenuResp testIndividualMenu(String accessToken, String userId) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/menu/trymatch?access_token=" + accessToken;
        Map<String, String> map = Maps.newHashMap();
        map.put("user_id", userId);
        String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(map);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatTestMenuResp.class, url, postValue,
            "chinkUtils-wechat-menu-testIndividualMenu");
    }
}
