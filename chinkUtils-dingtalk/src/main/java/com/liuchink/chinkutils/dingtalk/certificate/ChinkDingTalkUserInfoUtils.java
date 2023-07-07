package com.liuchink.chinkutils.dingtalk.certificate;

import com.dingtalk.api.DefaultDingTalkClient;
import com.dingtalk.api.DingTalkClient;
import com.dingtalk.api.request.OapiV2UserGetRequest;
import com.dingtalk.api.response.OapiV2UserGetResponse;
import com.liuchink.chinkutils.dingtalk.common.DingTalkCommonResult;
import com.taobao.api.ApiException;

import lombok.extern.slf4j.Slf4j;

/**
 *
 * 用户管理2.0
 *
 * @author liugang
 * @since 2022/5/7 15:06
 */
@Slf4j
public class ChinkDingTalkUserInfoUtils {
    private ChinkDingTalkUserInfoUtils() {

    }

    /**
     *
     * 查询用户详情
     *
     * @param accessToken accessToken
     * @param userId userId
     * @param language language
     * @return com.liuchink.chinkutils.dingtalk.common.DingTalkCommonResult
     * @author liugang
     * @since 2022/5/7 14:37
     */
    public static DingTalkCommonResult<OapiV2UserGetResponse> getUserInfoDetailV2(String accessToken, String userId,
        String language) {
        DingTalkCommonResult<OapiV2UserGetResponse> commonResult = new DingTalkCommonResult<>();
        try {
            DingTalkClient client = new DefaultDingTalkClient("https://oapi.dingtalk.com/topapi/v2/user/get");
            OapiV2UserGetRequest req = new OapiV2UserGetRequest();
            req.setUserid(userId);
            req.setLanguage(language);
            OapiV2UserGetResponse oapiV2UserGetResponse = client.execute(req, accessToken);
            commonResult.setCode(oapiV2UserGetResponse.getErrorCode());
            commonResult.setMessage(oapiV2UserGetResponse.getErrmsg());
            commonResult.setDate(oapiV2UserGetResponse);
        } catch (ApiException apiException) {
            if (!com.aliyun.teautil.Common.empty(apiException.getErrCode())
                && !com.aliyun.teautil.Common.empty(apiException.getMessage())) {
                commonResult.setCode(apiException.getErrCode());
                commonResult.setMessage(apiException.getMessage());
            }
        }
        return commonResult;
    }
}
