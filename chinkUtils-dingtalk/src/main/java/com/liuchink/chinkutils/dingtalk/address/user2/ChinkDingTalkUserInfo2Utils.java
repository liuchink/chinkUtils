package com.liuchink.chinkutils.dingtalk.address.user2;

import com.dingtalk.api.DefaultDingTalkClient;
import com.dingtalk.api.DingTalkClient;
import com.dingtalk.api.request.OapiV2UserGetRequest;
import com.dingtalk.api.request.OapiV2UserGetbymobileRequest;
import com.dingtalk.api.response.OapiV2UserGetResponse;
import com.dingtalk.api.response.OapiV2UserGetbymobileResponse;
import com.liuchink.chinkutils.dingtalk.address.user2.bean.DingTalkGetUserInfoDetailReq;
import com.liuchink.chinkutils.dingtalk.address.user2.bean.DingTalkGetUserInfoMobileReq;
import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.taobao.api.ApiException;

import lombok.extern.slf4j.Slf4j;

/**
 *
 * user
 *
 * @author liugang
 * @since 2022/5/7 15:06
 */
@Slf4j
public class ChinkDingTalkUserInfo2Utils {
    private ChinkDingTalkUserInfo2Utils() {

    }

    /**
     *
     * 查询用户详情
     *
     * @param dingTalkGetUserInfoDetailReq dingTalkGetUserInfoDetailV2Req
     * @return com.liuchink.chinkutils.dingtalk.common.DingTalkCommonResult
     * @author liugang
     * @since 2022/5/7 14:37
     */
    public static OapiV2UserGetResponse getUserInfoDetail(DingTalkGetUserInfoDetailReq dingTalkGetUserInfoDetailReq)
        throws ApiException {
        DingTalkClient client = new DefaultDingTalkClient("https://oapi.dingtalk.com/topapi/v2/user/get");
        OapiV2UserGetRequest oapiV2UserGetRequest = new OapiV2UserGetRequest();
        oapiV2UserGetRequest.setUserid(dingTalkGetUserInfoDetailReq.getUserId());
        oapiV2UserGetRequest.setLanguage(dingTalkGetUserInfoDetailReq.getLanguage());
        log.debug("dingTalk-user-getUserInfoDetail-req：{}",
            ChinkFastJson2Utils.toJsonString(dingTalkGetUserInfoDetailReq));
        OapiV2UserGetResponse oapiV2UserGetResponse =
            client.execute(oapiV2UserGetRequest, dingTalkGetUserInfoDetailReq.getAccessToken());
        log.debug("dingTalk-user-getUserInfoDetail-resp：{}", ChinkFastJson2Utils.toJsonString(oapiV2UserGetResponse));
        return oapiV2UserGetResponse;
    }

    /**
     *
     * 根据手机号查询用户
     *
     * @param dingTalkGetUserInfoMobileReq dingTalkGetUserInfoMobileReq
     * @return com.liuchink.chinkutils.dingtalk.common.DingTalkCommonResult
     * @author liugang
     * @since 2022/5/7 14:37
     */
    public static OapiV2UserGetbymobileResponse getByMobile(DingTalkGetUserInfoMobileReq dingTalkGetUserInfoMobileReq)
        throws ApiException {
        DingTalkClient client = new DefaultDingTalkClient("https://oapi.dingtalk.com/topapi/v2/user/getbymobile");
        OapiV2UserGetbymobileRequest oapiV2UserGetbymobileRequest = new OapiV2UserGetbymobileRequest();
        oapiV2UserGetbymobileRequest.setMobile(dingTalkGetUserInfoMobileReq.getMobile());
        log.debug("dingTalk-user-getByMobile-req：{}", ChinkFastJson2Utils.toJsonString(dingTalkGetUserInfoMobileReq));
        OapiV2UserGetbymobileResponse oapiV2UserGetbymobileResponse =
            client.execute(oapiV2UserGetbymobileRequest, dingTalkGetUserInfoMobileReq.getAccessToken());
        log.debug("dingTalk-user-getByMobile-resp：{}", ChinkFastJson2Utils.toJsonString(oapiV2UserGetbymobileResponse));
        return oapiV2UserGetbymobileResponse;
    }
}
