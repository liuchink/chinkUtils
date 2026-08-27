package com.liuchink.chinkutils.wechat.fans;

import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.liuchink.chinkutils.wechat.common.ChinkWeChatSendRequestUtils;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;
import com.liuchink.chinkutils.wechat.fans.bean.tag.*;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

/**
 * 标签
 *
 * @author liugang
 * @since 2020/12/28 9:43 2018/1/4 13:24
 */
@Slf4j
public final class ChinkWeChatTagUtils {

    private ChinkWeChatTagUtils() {}

    /**
     * 获取标签下粉丝列表
     *
     * @param accessToken accessToken
     * @param weChatUserTagGetReq 请求参数
     * @return 粉丝列表响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatUserTagGetResp getTagFans(String accessToken, WeChatUserTagGetReq weChatUserTagGetReq)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/user/tag/get?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatUserTagGetReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatUserTagGetResp.class, url, postValue,
            "chinkUtils-user-tag-get");
    }

    /**
     * 获取标签列表
     *
     * @param accessToken accessToken
     * @return 标签列表响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGetTagsResp getTags(String accessToken) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/tags/get?access_token=" + accessToken;
        return ChinkWeChatSendRequestUtils.sendGetRequest(WeChatGetTagsResp.class, url, "chinkUtils-user-tag-gettags");
    }

    /**
     * 创建标签
     *
     * @param accessToken accessToken
     * @param weChatCreateTagReq 请求参数
     * @return 创建标签响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCreateTagResp createTag(String accessToken, WeChatCreateTagReq weChatCreateTagReq)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/tags/create?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatCreateTagReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatCreateTagResp.class, url, postValue,
            "chinkUtils-user-tag-create");
    }

    /**
     * 编辑标签
     *
     * @param accessToken accessToken
     * @param weChatUpdateTagReq 请求参数
     * @return 标准响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommonResp updateTag(String accessToken, WeChatUpdateTagReq weChatUpdateTagReq)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/tags/update?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatUpdateTagReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatCommonResp.class, url, postValue,
            "chinkUtils-user-tag-update");
    }

    /**
     * 删除标签
     *
     * @param accessToken accessToken
     * @param weChatDeleteTagReq 请求参数
     * @return 标准响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommonResp deleteTag(String accessToken, WeChatDeleteTagReq weChatDeleteTagReq)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/tags/delete?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatDeleteTagReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatCommonResp.class, url, postValue,
            "chinkUtils-user-tag-delete");
    }

    /**
     * 批量为用户取消标签
     *
     * @param accessToken accessToken
     * @param weChatBatchUntaggingReq 请求参数
     * @return 标准响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommonResp batchUntagging(String accessToken, WeChatBatchUntaggingReq weChatBatchUntaggingReq)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/tags/members/batchuntagging?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatBatchUntaggingReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatCommonResp.class, url, postValue,
            "chinkUtils-user-tag-batchuntagging");
    }

    /**
     * 批量为用户打标签
     *
     * @param accessToken accessToken
     * @param weChatBatchTaggingReq 请求参数
     * @return 标准响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatCommonResp batchTagging(String accessToken, WeChatBatchTaggingReq weChatBatchTaggingReq)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/tags/members/batchtagging?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatBatchTaggingReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatCommonResp.class, url, postValue,
            "chinkUtils-user-tag-batchtagging");
    }

    /**
     * 获取用户的标签列表
     *
     * @param accessToken accessToken
     * @param weChatGetTagIdListReq 请求参数
     * @return 用户标签列表响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGetTagIdListResp getTagIdList(String accessToken, WeChatGetTagIdListReq weChatGetTagIdListReq)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/tags/getidlist?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatGetTagIdListReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatGetTagIdListResp.class, url, postValue,
            "chinkUtils-user-tag-getidlist");
    }
}
