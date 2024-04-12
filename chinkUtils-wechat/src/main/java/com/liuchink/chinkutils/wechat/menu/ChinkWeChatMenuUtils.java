package com.liuchink.chinkutils.wechat.menu;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;

import com.google.common.collect.Maps;
import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.liuchink.chinkutils.wechat.common.ChinkWeChatSendRequestUtils;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;
import com.liuchink.chinkutils.wechat.menu.bean.WeChatMenuButton;
import com.liuchink.chinkutils.wechat.menu.bean.WeChatMenuMatchrule;
import com.liuchink.chinkutils.wechat.menu.bean.WeChatMenuResp;
import com.liuchink.chinkutils.wechat.menu.bean.WeChatMenuSubButton;
import com.liuchink.chinkutils.wechat.menu.bean.WeChatTestMenu;

import lombok.extern.slf4j.Slf4j;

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
     * @param listWeChatMenuButton 微信菜单集合
     * @return java.lang.String
     * @author liugang
     * @since 2020/12/28 9:43
     */
    public static WeChatCommonResp createMenu(String accessToken, List<WeChatMenuButton> listWeChatMenuButton)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/menu/create?access_token=" + accessToken;
        Map<String, Object> map = Maps.newHashMap();
        // 消息类型转小写，否则会报编码格式错误
        for (WeChatMenuButton weChatMenuButton : listWeChatMenuButton) {
            if (StringUtils.isNotBlank(weChatMenuButton.getType())) {
                weChatMenuButton.setType(weChatMenuButton.getType().toLowerCase());
            }
            if (weChatMenuButton.getSubButton().isEmpty()) {
                weChatMenuButton.setSubButton(null);
            } else {
                for (WeChatMenuSubButton weChatMenuSubButton : weChatMenuButton.getSubButton()) {
                    if (StringUtils.isNotBlank(weChatMenuSubButton.getType())) {
                        weChatMenuSubButton.setType(weChatMenuSubButton.getType().toLowerCase());
                    }
                }
            }
        }
        map.put("button", listWeChatMenuButton);
        String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(map);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatMenuResp.class, url, postValue,
            "<chink工具包-素材模块-微信自定义菜单创建接口>");
    }

    /**
     * 微信自定义菜单查询接口
     *
     * @param accessToken accessToken
     * @return com.liuchink.chinkutils.menu.bean.WeChatMenuResult
     * @author liugang
     * @since 2020/12/28 9:43
     */

    public static WeChatMenuResp getCurrentSelfMenuInfo(String accessToken) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/get_current_selfmenu_info?access_token=" + accessToken;
        return ChinkWeChatSendRequestUtils.sendGetRequest(WeChatMenuResp.class, url, "<chink工具包-素材模块-微信自定义菜单查询接口>");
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
        return ChinkWeChatSendRequestUtils.sendGetRequest(WeChatCommonResp.class, url, "<chink工具包-素材模块-微信自定义菜单删除接口>");
    }

    // -----------------------个性化菜单-----------------------
    /**
     * 微信创建个性化菜单
     *
     * @param accessToken accessToken
     * @param listWeChatMenuButtonReq listWeChatMenuButtonReq
     * @param weChatMenuMatchrule weChatMenuIndividual
     * @return com.liuchink.chinkutils.menu.bean.WeChatMenuResult
     * @author liugang
     * @since 2020/12/28 9:43
     */
    public static WeChatMenuResp createIndividualMenu(String accessToken,
        List<WeChatMenuButton> listWeChatMenuButtonReq, WeChatMenuMatchrule weChatMenuMatchrule) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/menu/addconditional?access_token=" + accessToken;
        Map<String, Object> map = Maps.newHashMap();
        map.put("button", listWeChatMenuButtonReq);
        map.put("matchrule", weChatMenuMatchrule);
        String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(map);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatMenuResp.class, url, postValue,
            "<chink工具包-素材模块-微信创建个性化菜单>");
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
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatMenuResp.class, url, postValue,
            "<chink工具包-素材模块-微信删除个性化菜单>");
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
    public static WeChatTestMenu testIndividualMenu(String accessToken, String userId) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/menu/trymatch?access_token=" + accessToken;
        Map<String, String> map = Maps.newHashMap();
        map.put("user_id", userId);
        String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(map);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatTestMenu.class, url, postValue,
            "<chink工具包-素材模块-微信测试个性化菜单匹配结果>");
    }
}
