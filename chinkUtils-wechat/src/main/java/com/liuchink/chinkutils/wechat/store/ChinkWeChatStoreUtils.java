package com.liuchink.chinkutils.wechat.store;

import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.liuchink.chinkutils.wechat.common.ChinkWeChatSendRequestUtils;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;
import com.liuchink.chinkutils.wechat.store.bean.*;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

/**
 * @author liugang
 * @since 2026/8/27 8:31
 */
@Slf4j
public class ChinkWeChatStoreUtils {
    private ChinkWeChatStoreUtils() {}

    /**
     * 拉取门店小程序类目
     *
     * @param accessToken accessToken
     * @return 门店小程序类目响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGetStoreCategoryResp getStoreCategory(String accessToken) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/wxa/get_merchant_category?access_token=" + accessToken;
        return ChinkWeChatSendRequestUtils.sendGetRequest(WeChatGetStoreCategoryResp.class, url,
            "chinkUtils-store-getcategory");
    }

    /**
     * 创建门店小程序
     *
     * @param accessToken accessToken
     * @param weChatApplyStoreReq 请求参数
     * @return 标准响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommonResp applyStore(String accessToken, WeChatApplyStoreReq weChatApplyStoreReq)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/wxa/apply_merchant?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatApplyStoreReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatCommonResp.class, url, postValue,
            "chinkUtils-store-apply");
    }

    /**
     * 获取门店小程序审核结果（通过auditId）
     *
     * @param accessToken accessToken
     * @param auditId 审核单id
     * @return 审核结果响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGetStoreAuditInfoResp getStoreAuditInfo(String accessToken, Long auditId) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        WeChatGetStoreAuditInfoReq req = new WeChatGetStoreAuditInfoReq();
        req.setAuditId(auditId);
        return getStoreAuditInfo(accessToken, req);
    }

    /**
     * 获取门店小程序审核结果
     *
     * @param accessToken accessToken
     * @param weChatGetStoreAuditInfoReq 请求参数
     * @return 审核结果响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGetStoreAuditInfoResp getStoreAuditInfo(String accessToken,
        WeChatGetStoreAuditInfoReq weChatGetStoreAuditInfoReq) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/wxa/get_merchant_audit_info?access_token=" + accessToken + "&audit_id="
            + weChatGetStoreAuditInfoReq.getAuditId();
        return ChinkWeChatSendRequestUtils.sendGetRequest(WeChatGetStoreAuditInfoResp.class, url,
            "chinkUtils-store-getauditinfo");
    }

    /**
     * 修改门店小程序信息
     *
     * @param accessToken accessToken
     * @param weChatModifyStoreReq 请求参数
     * @return 标准响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommonResp modifyStore(String accessToken, WeChatModifyStoreReq weChatModifyStoreReq)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/wxa/modify_merchant?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatModifyStoreReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatCommonResp.class, url, postValue,
            "chinkUtils-store-modify");
    }

    /**
     * 获取省市区信息
     *
     * @param accessToken accessToken
     * @return 省市区信息响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGetDistrictListResp getDistrictList(String accessToken) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/wxa/get_district?access_token=" + accessToken;
        return ChinkWeChatSendRequestUtils.sendGetRequest(WeChatGetDistrictListResp.class, url,
            "chinkUtils-store-getdistrictlist");
    }

    /**
     * 搜索门店地图信息
     *
     * @param accessToken accessToken
     * @param weChatSearchMapPoiReq 请求参数
     * @return 门店地图信息响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatSearchMapPoiResp searchMapPoi(String accessToken, WeChatSearchMapPoiReq weChatSearchMapPoiReq)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/wxa/search_map_poi?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatSearchMapPoiReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatSearchMapPoiResp.class, url, postValue,
            "chinkUtils-store-searchpoi");
    }

    /**
     * 新增门店
     *
     * @param accessToken accessToken
     * @param weChatAddStoreReq 请求参数
     * @return 新增门店响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatAddStoreResp addStore(String accessToken, WeChatAddStoreReq weChatAddStoreReq)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/wxa/add_store?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatAddStoreReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatAddStoreResp.class, url, postValue,
            "chinkUtils-store-addstore");
    }

    /**
     * 获取门店详情
     *
     * @param accessToken accessToken
     * @param weChatGetStoreInfoReq 请求参数
     * @return 门店详情响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGetStoreInfoResp getStoreInfo(String accessToken, WeChatGetStoreInfoReq weChatGetStoreInfoReq)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/wxa/get_store_info?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatGetStoreInfoReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatGetStoreInfoResp.class, url, postValue,
            "chinkUtils-store-getstoreinfo");
    }

    /**
     * 获取门店列表
     *
     * @param accessToken accessToken
     * @param weChatGetStoreListReq 请求参数
     * @return 门店列表响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGetStoreListResp getStoreList(String accessToken, WeChatGetStoreListReq weChatGetStoreListReq)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/wxa/get_store_list?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatGetStoreListReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatGetStoreListResp.class, url, postValue,
            "chinkUtils-store-getstorelist");
    }

    /**
     * 删除门店
     *
     * @param accessToken accessToken
     * @param weChatDelStoreReq 请求参数
     * @return 标准响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommonResp delStore(String accessToken, WeChatDelStoreReq weChatDelStoreReq) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/wxa/del_store?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatDelStoreReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatCommonResp.class, url, postValue,
            "chinkUtils-store-delstore");
    }

    /**
     * 更新门店信息
     *
     * @param accessToken accessToken
     * @param weChatUpdateStoreReq 请求参数
     * @return 更新门店响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatUpdateStoreResp updateStore(String accessToken, WeChatUpdateStoreReq weChatUpdateStoreReq)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/wxa/update_store?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatUpdateStoreReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatUpdateStoreResp.class, url, postValue,
            "chinkUtils-store-updatestore");
    }

    /**
     * 在腾讯地图中创建门店
     *
     * @param accessToken accessToken
     * @param weChatCreateMapPoiReq 请求参数
     * @return 创建门店响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCreateMapPoiResp createMapPoi(String accessToken, WeChatCreateMapPoiReq weChatCreateMapPoiReq)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/wxa/create_map_poi?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatCreateMapPoiReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatCreateMapPoiResp.class, url, postValue,
            "chinkUtils-store-createmappoi");
    }
}