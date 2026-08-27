package com.liuchink.chinkutils.wechat.mini.customservice;

import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.liuchink.chinkutils.wechat.common.ChinkWeChatSendRequestUtils;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;
import com.liuchink.chinkutils.wechat.customerservice.bean.WeChatSendCustomMsgReq;
import com.liuchink.chinkutils.wechat.mini.customservice.bean.*;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

/**
 * 小程序二维码
 *
 * @author liugang
 * @since 2019/7/30 11:50
 */
@Slf4j
public class ChinkWeChatMiniCustomServiceUtils {

    private ChinkWeChatMiniCustomServiceUtils() {

    }

    /**
     * 添加客服账号
     *
     * @param accessToken accessToken
     * @param weChatAddKfAccountReq 请求参数
     * @return 标准响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommonResp addKfAccount(String accessToken, WeChatAddKfAccountReq weChatAddKfAccountReq)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/customservice/kfaccount/add?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatAddKfAccountReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatCommonResp.class, url, postValue,
            "chinkUtils-customservice-add");
    }

    /**
     * 获取所有客服账号（无 business_id）
     *
     * @param accessToken accessToken
     * @return 客服列表响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGetKfListResp getKfList(String accessToken) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        return getKfList(accessToken, null);
    }

    /**
     * 获取所有客服账号（带 business_id）
     *
     * @param accessToken accessToken
     * @param weChatGetKfListReq 请求参数
     * @return 客服列表响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGetKfListResp getKfList(String accessToken, WeChatGetKfListReq weChatGetKfListReq)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        StringBuilder url = new StringBuilder("https://api.weixin.qq.com/cgi-bin/customservice/getkflist?access_token=")
            .append(accessToken);
        if (weChatGetKfListReq != null && weChatGetKfListReq.getBusinessId() != null
            && !weChatGetKfListReq.getBusinessId().isEmpty()) {
            url.append("&business_id=")
                .append(URLEncoder.encode(weChatGetKfListReq.getBusinessId(), StandardCharsets.UTF_8.name()));
        }
        return ChinkWeChatSendRequestUtils.sendGetRequest(WeChatGetKfListResp.class, url.toString(),
            "chinkUtils-customservice-getkflist");
    }

    /**
     * 获取在线客服列表（无 business_id）
     *
     * @param accessToken accessToken
     * @return 在线客服列表响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGetOnlineKfListResp getOnlineKfList(String accessToken) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        return getOnlineKfList(accessToken, null);
    }

    /**
     * 获取在线客服列表（带 business_id）
     *
     * @param accessToken accessToken
     * @param weChatGetOnlineKfListReq 请求参数
     * @return 在线客服列表响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGetOnlineKfListResp getOnlineKfList(String accessToken,
        WeChatGetOnlineKfListReq weChatGetOnlineKfListReq) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        StringBuilder url =
            new StringBuilder("https://api.weixin.qq.com/cgi-bin/customservice/getonlinekflist?access_token=")
                .append(accessToken);
        if (weChatGetOnlineKfListReq != null && weChatGetOnlineKfListReq.getBusinessId() != null
            && !weChatGetOnlineKfListReq.getBusinessId().isEmpty()) {
            url.append("&business_id=")
                .append(URLEncoder.encode(weChatGetOnlineKfListReq.getBusinessId(), StandardCharsets.UTF_8.name()));
        }
        return ChinkWeChatSendRequestUtils.sendGetRequest(WeChatGetOnlineKfListResp.class, url.toString(),
            "chinkUtils-customservice-getonlinekflist");
    }

    /**
     * 删除客服账号
     *
     * @param accessToken accessToken
     * @param weChatDeleteKfAccountReq 请求参数
     * @return 标准响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommonResp deleteKfAccount(String accessToken,
        WeChatDeleteKfAccountReq weChatDeleteKfAccountReq) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/customservice/kfaccount/del?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatDeleteKfAccountReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatCommonResp.class, url, postValue,
            "chinkUtils-customservice-delete");
    }

    /**
     * 发送客服消息
     *
     * @param accessToken accessToken
     * @param weChatSendCustomMsgReq 请求参数
     * @return 标准响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommonResp sendCustomMsg(String accessToken, WeChatSendCustomMsgReq weChatSendCustomMsgReq)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/message/custom/send?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatSendCustomMsgReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatCommonResp.class, url, postValue,
            "chinkUtils-customservice-sendmsg");
    }

    /**
     * 设置客服输入状态（小程序/小游戏）
     *
     * @param accessToken accessToken
     * @param weChatSetTypingReq 请求参数
     * @return 标准响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommonResp setTyping(String accessToken, WeChatSetTypingReq weChatSetTypingReq)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        // 小程序/小游戏调用地址
        String url = "https://api.weixin.qq.com/cgi-bin/message/custom/business/typing?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatSetTypingReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatCommonResp.class, url, postValue,
            "chinkUtils-customservice-typing");
    }

    /**
     * 设置客服管理员（无 business_id）
     *
     * @param accessToken accessToken
     * @param kfOpenId 账号openid
     * @return 标准响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommonResp setKfAdmin(String accessToken, String kfOpenId) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        WeChatSetKfAdminReq req = new WeChatSetKfAdminReq();
        req.setKfOpenId(kfOpenId);
        return setKfAdmin(accessToken, req);
    }

    /**
     * 设置客服管理员（带 business_id）
     *
     * @param accessToken accessToken
     * @param weChatSetKfAdminReq 请求参数
     * @return 标准响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommonResp setKfAdmin(String accessToken, WeChatSetKfAdminReq weChatSetKfAdminReq)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        StringBuilder url =
            new StringBuilder("https://api.weixin.qq.com/customservice/kfaccount/setadmin?access_token=")
                .append(accessToken).append("&kf_openid=")
                .append(URLEncoder.encode(weChatSetKfAdminReq.getKfOpenId(), StandardCharsets.UTF_8.name()));
        if (weChatSetKfAdminReq.getBusinessId() != null && !weChatSetKfAdminReq.getBusinessId().isEmpty()) {
            url.append("&business_id=")
                .append(URLEncoder.encode(weChatSetKfAdminReq.getBusinessId(), StandardCharsets.UTF_8.name()));
        }
        return ChinkWeChatSendRequestUtils.sendGetRequest(WeChatCommonResp.class, url.toString(),
            "chinkUtils-customservice-setkfadmin");
    }

    /**
     * 取消客服管理员（无 business_id）
     *
     * @param accessToken accessToken
     * @param kfOpenId 账号openid
     * @return 标准响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommonResp cancelKfAdmin(String accessToken, String kfOpenId) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        WeChatCancelKfAdminReq req = new WeChatCancelKfAdminReq();
        req.setKfOpenId(kfOpenId);
        return cancelKfAdmin(accessToken, req);
    }

    /**
     * 取消客服管理员（带 business_id）
     *
     * @param accessToken accessToken
     * @param weChatCancelKfAdminReq 请求参数
     * @return 标准响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommonResp cancelKfAdmin(String accessToken, WeChatCancelKfAdminReq weChatCancelKfAdminReq)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        StringBuilder url =
            new StringBuilder("https://api.weixin.qq.com/customservice/kfaccount/canceladmin?access_token=")
                .append(accessToken).append("&kf_openid=")
                .append(URLEncoder.encode(weChatCancelKfAdminReq.getKfOpenId(), StandardCharsets.UTF_8.name()));
        if (weChatCancelKfAdminReq.getBusinessId() != null && !weChatCancelKfAdminReq.getBusinessId().isEmpty()) {
            url.append("&business_id=")
                .append(URLEncoder.encode(weChatCancelKfAdminReq.getBusinessId(), StandardCharsets.UTF_8.name()));
        }
        return ChinkWeChatSendRequestUtils.sendGetRequest(WeChatCommonResp.class, url.toString(),
            "chinkUtils-customservice-cancelkfadmin");
    }

    /**
     * 注册客服子商户
     *
     * @param accessToken accessToken
     * @param weChatRegisterBusinessReq 请求参数
     * @return 注册商户响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatRegisterBusinessResp registerBusiness(String accessToken,
        WeChatRegisterBusinessReq weChatRegisterBusinessReq) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/business/register?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatRegisterBusinessReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatRegisterBusinessResp.class, url, postValue,
            "chinkUtils-customservice-business-register");
    }

    /**
     * 更新客服子商户信息
     *
     * @param accessToken accessToken
     * @param weChatUpdateBusinessReq 请求参数
     * @return 更新商户响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatUpdateBusinessResp updateBusiness(String accessToken,
        WeChatUpdateBusinessReq weChatUpdateBusinessReq) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/business/update?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatUpdateBusinessReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatUpdateBusinessResp.class, url, postValue,
            "chinkUtils-customservice-business-update");
    }

    /**
     * 拉取客服子商户信息（通过 business_id）
     *
     * @param accessToken accessToken
     * @param businessId 商户id
     * @return 商户信息响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGetBusinessResp getBusinessById(String accessToken, String businessId) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        WeChatGetBusinessReq req = new WeChatGetBusinessReq();
        req.setBusinessId(businessId);
        return getBusiness(accessToken, req);
    }

    /**
     * 拉取客服子商户信息（通过 account_name）
     *
     * @param accessToken accessToken
     * @param accountName 商户账号名称
     * @return 商户信息响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGetBusinessResp getBusinessByAccount(String accessToken, String accountName) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        WeChatGetBusinessReq req = new WeChatGetBusinessReq();
        req.setAccountName(accountName);
        return getBusiness(accessToken, req);
    }

    /**
     * 拉取客服子商户信息（自定义配置）
     *
     * @param accessToken accessToken
     * @param weChatGetBusinessReq 请求参数
     * @return 商户信息响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGetBusinessResp getBusiness(String accessToken, WeChatGetBusinessReq weChatGetBusinessReq)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/business/get?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatGetBusinessReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatGetBusinessResp.class, url, postValue,
            "chinkUtils-customservice-business-get");
    }

    /**
     * 拉取客服子商户列表
     *
     * @param accessToken accessToken
     * @param offset 分页偏移量，从0开始
     * @param count 拉取个数，最多200
     * @return 商户列表响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatListBusinessResp listBusiness(String accessToken, Integer offset, Integer count)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        WeChatListBusinessReq req = new WeChatListBusinessReq();
        req.setOffset(offset);
        req.setCount(count);
        return listBusiness(accessToken, req);
    }

    /**
     * 拉取客服子商户列表（自定义配置）
     *
     * @param accessToken accessToken
     * @param weChatListBusinessReq 请求参数
     * @return 商户列表响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatListBusinessResp listBusiness(String accessToken, WeChatListBusinessReq weChatListBusinessReq)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/business/list?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatListBusinessReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatListBusinessResp.class, url, postValue,
            "chinkUtils-customservice-business-list");
    }
}
