package com.liuchink.chinkutils.wechat.mini.updatablemessage;

import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.liuchink.chinkutils.wechat.common.ChinkWeChatSendRequestUtils;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;
import com.liuchink.chinkutils.wechat.mini.updatablemessage.bean.*;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;

/**
 * @author liugang
 * @since 2026/8/27 8:31
 */
@Slf4j
public class ChinkWeChatMiniSubscribeMessageUtils {
    private ChinkWeChatMiniSubscribeMessageUtils() {}

    /**
     * 删除模板
     *
     * @param accessToken accessToken
     * @param weChatMiniDeleteTemplateReq 请求参数
     * @return 标准响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommonResp deleteTemplate(String accessToken,
        WeChatMiniDeleteTemplateReq weChatMiniDeleteTemplateReq) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/wxaapi/newtmpl/deltemplate?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatMiniDeleteTemplateReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatCommonResp.class, url, postValue,
            "chinkUtils-mini-subscribemessage-deletetemplate");
    }

    /**
     * 获取小程序账号的类目
     *
     * @param accessToken accessToken
     * @return 类目列表响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatMiniGetCategoryResp getCategory(String accessToken) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/wxaapi/newtmpl/getcategory?access_token=" + accessToken;
        return ChinkWeChatSendRequestUtils.sendGetRequest(WeChatMiniGetCategoryResp.class, url,
            "chinkUtils-mini-subscribemessage-getcategory");
    }

    /**
     * 获取模板标题下的关键词列表（默认）
     *
     * @param accessToken accessToken
     * @param tid 模板标题id
     * @return 关键词列表响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatMiniGetPubTemplateKeywordsResp getPubTemplateKeywords(String accessToken, String tid)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        WeChatMiniGetPubTemplateKeywordsReq req = new WeChatMiniGetPubTemplateKeywordsReq();
        req.setTid(tid);
        return getPubTemplateKeywords(accessToken, req);
    }

    /**
     * 获取模板标题下的关键词列表
     *
     * @param accessToken accessToken
     * @param weChatMiniGetPubTemplateKeywordsReq 请求参数
     * @return 关键词列表响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatMiniGetPubTemplateKeywordsResp getPubTemplateKeywords(String accessToken,
        WeChatMiniGetPubTemplateKeywordsReq weChatMiniGetPubTemplateKeywordsReq) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/wxaapi/newtmpl/getpubtemplatekeywords?access_token=" + accessToken
            + "&tid=" + URLEncoder.encode(weChatMiniGetPubTemplateKeywordsReq.getTid(), StandardCharsets.UTF_8.name());
        return ChinkWeChatSendRequestUtils.sendGetRequest(WeChatMiniGetPubTemplateKeywordsResp.class, url,
            "chinkUtils-mini-subscribemessage-getpubtemplatekeywords");
    }

    /**
     * 获取类目下的公共模板（默认分页：从0开始，拉取10条）
     *
     * @param accessToken accessToken
     * @param ids 类目id，多个用英文逗号隔开
     * @return 公共模板列表响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatMiniGetPubTemplateTitlesResp getPubTemplateTitles(String accessToken, String ids)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        return getPubTemplateTitles(accessToken, ids, 0, 10);
    }

    /**
     * 获取类目下的公共模板（自定义分页）
     *
     * @param accessToken accessToken
     * @param ids 类目id，多个用英文逗号隔开
     * @param start 分页起始位置，从0开始
     * @param limit 拉取条数，最大30
     * @return 公共模板列表响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatMiniGetPubTemplateTitlesResp getPubTemplateTitles(String accessToken, String ids, Integer start,
        Integer limit) throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        WeChatMiniGetPubTemplateTitlesReq req = new WeChatMiniGetPubTemplateTitlesReq();
        req.setIds(ids);
        req.setStart(start);
        req.setLimit(limit);
        return getPubTemplateTitles(accessToken, req);
    }

    /**
     * 获取类目下的公共模板
     *
     * @param accessToken accessToken
     * @param weChatMiniGetPubTemplateTitlesReq 请求参数
     * @return 公共模板列表响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatMiniGetPubTemplateTitlesResp getPubTemplateTitles(String accessToken,
        WeChatMiniGetPubTemplateTitlesReq weChatMiniGetPubTemplateTitlesReq) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        String encodedIds =
            URLEncoder.encode(weChatMiniGetPubTemplateTitlesReq.getIds(), StandardCharsets.UTF_8.name());
        String url = "https://api.weixin.qq.com/wxaapi/newtmpl/getpubtemplatetitles?access_token=" + accessToken
            + "&ids=" + encodedIds + "&start=" + weChatMiniGetPubTemplateTitlesReq.getStart() + "&limit="
            + weChatMiniGetPubTemplateTitlesReq.getLimit();
        return ChinkWeChatSendRequestUtils.sendGetRequest(WeChatMiniGetPubTemplateTitlesResp.class, url,
            "chinkUtils-mini-subscribemessage-getpubtemplatetitles");
    }

    /**
     * 获取已有模板列表
     *
     * @param accessToken accessToken
     * @return 模板列表响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatMiniGetTemplateResp getTemplate(String accessToken) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/wxaapi/newtmpl/gettemplate?access_token=" + accessToken;
        return ChinkWeChatSendRequestUtils.sendGetRequest(WeChatMiniGetTemplateResp.class, url,
            "chinkUtils-mini-subscribemessage-gettemplate");
    }

    /**
     * 发送订阅消息（默认正式版 + 简体中文）
     *
     * @param accessToken accessToken
     * @param toUser 接收者 openid
     * @param templateId 订阅模板 id
     * @param data 模板内容
     * @return 标准响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommonResp sendSubscribeMessage(String accessToken, String toUser, String templateId,
        Map<String, WeChatMiniSubscribeDataItem> data) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        return sendSubscribeMessage(accessToken, toUser, templateId, null, data, "formal", "zh_CN");
    }

    /**
     * 发送订阅消息（带跳转页面）
     *
     * @param accessToken accessToken
     * @param toUser 接收者 openid
     * @param templateId 订阅模板 id
     * @param page 点击模板卡片后的跳转页面
     * @param data 模板内容
     * @return 标准响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommonResp sendSubscribeMessage(String accessToken, String toUser, String templateId,
        String page, Map<String, WeChatMiniSubscribeDataItem> data) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        return sendSubscribeMessage(accessToken, toUser, templateId, page, data, "formal", "zh_CN");
    }

    /**
     * 发送订阅消息（完整参数）
     *
     * @param accessToken accessToken
     * @param toUser 接收者 openid
     * @param templateId 订阅模板 id
     * @param page 点击模板卡片后的跳转页面（可选）
     * @param data 模板内容
     * @param miniprogramState 小程序类型：developer/trial/formal
     * @param lang 语言：zh_CN/en_US/zh_HK/zh_TW
     * @return 标准响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommonResp sendSubscribeMessage(String accessToken, String toUser, String templateId,
        String page, Map<String, WeChatMiniSubscribeDataItem> data, String miniprogramState, String lang)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        WeChatMiniSendSubscribeMessageReq req = new WeChatMiniSendSubscribeMessageReq();
        req.setToUser(toUser);
        req.setTemplateId(templateId);
        req.setPage(page);
        req.setData(data);
        req.setMiniprogramState(miniprogramState);
        req.setLang(lang);
        return sendSubscribeMessage(accessToken, req);
    }

    /**
     * 发送订阅消息（自定义配置）
     *
     * @param accessToken accessToken
     * @param weChatMiniSendSubscribeMessageReq 请求参数
     * @return 标准响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommonResp sendSubscribeMessage(String accessToken,
        WeChatMiniSendSubscribeMessageReq weChatMiniSendSubscribeMessageReq) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/message/subscribe/send?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatMiniSendSubscribeMessageReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatCommonResp.class, url, postValue,
            "chinkUtils-mini-subscribemessage-send");
    }

    /**
     * 选用模板（从公共模板库中选用模板到私有模板库）
     *
     * @param accessToken accessToken
     * @param weChatMiniAddTemplateReq 请求参数
     * @return 选用模板响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatMiniAddTemplateResp addTemplate(String accessToken,
        WeChatMiniAddTemplateReq weChatMiniAddTemplateReq) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/wxaapi/newtmpl/addtemplate?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatMiniAddTemplateReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatMiniAddTemplateResp.class, url, postValue,
            "chinkUtils-mini-subscribemessage-addtemplate");
    }

    /**
     * 激活与更新服务卡片
     *
     * @param accessToken accessToken
     * @param weChatMiniSetUserNotifyReq 请求参数
     * @return 标准响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommonResp setUserNotify(String accessToken,
        WeChatMiniSetUserNotifyReq weChatMiniSetUserNotifyReq) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/wxa/set_user_notify?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatMiniSetUserNotifyReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatCommonResp.class, url, postValue,
            "chinkUtils-mini-subscribemessage-setusernotify");
    }

    /**
     * 更新服务卡片扩展信息
     *
     * @param accessToken accessToken
     * @param weChatMiniSetUserNotifyExtReq 请求参数
     * @return 标准响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommonResp setUserNotifyExt(String accessToken,
        WeChatMiniSetUserNotifyExtReq weChatMiniSetUserNotifyExtReq) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/wxa/set_user_notifyext?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatMiniSetUserNotifyExtReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatCommonResp.class, url, postValue,
            "chinkUtils-mini-subscribemessage-setusernotifyext");
    }

    /**
     * 查询服务卡片状态
     *
     * @param accessToken accessToken
     * @param weChatMiniGetUserNotifyReq 请求参数
     * @return 服务卡片状态响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatMiniGetUserNotifyResp getUserNotify(String accessToken,
        WeChatMiniGetUserNotifyReq weChatMiniGetUserNotifyReq) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/wxa/get_user_notify?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatMiniGetUserNotifyReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatMiniGetUserNotifyResp.class, url, postValue,
            "chinkUtils-mini-subscribemessage-getusernotify");
    }
}