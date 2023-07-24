package com.liuchink.chinkutils.dingtalk.identity;

import com.aliyun.dingtalkoauth2_1_0.models.GetSsoUserInfoResponse;
import com.aliyun.teautil.models.RuntimeOptions;
import com.dingtalk.api.DefaultDingTalkClient;
import com.dingtalk.api.DingTalkClient;
import com.dingtalk.api.request.OapiSnsGetuserinfoBycodeRequest;
import com.dingtalk.api.request.OapiSsoGetuserinfoRequest;
import com.dingtalk.api.request.OapiV2UserGetuserinfoRequest;
import com.dingtalk.api.response.OapiSnsGetuserinfoBycodeResponse;
import com.dingtalk.api.response.OapiSsoGetuserinfoResponse;
import com.dingtalk.api.response.OapiV2UserGetuserinfoResponse;
import com.liuchink.chinkutils.dingtalk.ChinkUtilsDingTalkClient;
import com.liuchink.chinkutils.dingtalk.identity.bean.DingTalkGetAdminUserInfoReq;
import com.liuchink.chinkutils.dingtalk.identity.bean.DingTalkGetUserInfoByCodeReq;
import com.liuchink.chinkutils.dingtalk.identity.bean.DingTalkGetUserInfoV2Req;
import com.liuchink.chinkutils.dingtalk.identity.bean.DingTalkSsoUserInfoReq;
import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.taobao.api.ApiException;

import lombok.extern.slf4j.Slf4j;

/**
 *
 * 身份验证
 *
 * @author liugang
 * @since 2022/5/7 15:06
 */
@Slf4j
public class ChinkDingTalkIdentityUtils {
    private ChinkDingTalkIdentityUtils() {

    }

    /**
     * 获取应用管理后台免登的用户信息
     *
     * @param dingTalkSsoUserInfoReq dingTalkSsoUserInfoReq
     *
     * @return com.liuchink.chinkutils.dingtalk.common.DingTalkCommonResult
     * @author liugang
     * @since 2022/4/18 11:21
     */
    public static GetSsoUserInfoResponse ssoUserInfo(DingTalkSsoUserInfoReq dingTalkSsoUserInfoReq) throws Exception {
        com.aliyun.dingtalkoauth2_1_0.Client client = ChinkUtilsDingTalkClient.getClient();
        com.aliyun.dingtalkoauth2_1_0.models.GetSsoUserInfoHeaders getSsoUserInfoHeaders =
            new com.aliyun.dingtalkoauth2_1_0.models.GetSsoUserInfoHeaders();
        getSsoUserInfoHeaders.xAcsDingtalkAccessToken = dingTalkSsoUserInfoReq.getAccessToken();
        com.aliyun.dingtalkoauth2_1_0.models.GetSsoUserInfoRequest getSsoUserInfoRequest =
            new com.aliyun.dingtalkoauth2_1_0.models.GetSsoUserInfoRequest().setCode(dingTalkSsoUserInfoReq.getCode());
        log.debug("钉钉开放平台-身份验证-获取应用管理后台免登的用户信息-请求报文：{}", ChinkFastJson2Utils.toJsonString(dingTalkSsoUserInfoReq));
        final GetSsoUserInfoResponse getSsoUserInfoResponse =
            client.getSsoUserInfoWithOptions(getSsoUserInfoRequest, getSsoUserInfoHeaders, new RuntimeOptions());
        log.debug("钉钉开放平台-身份验证-获取应用管理后台免登的用户信息-返回报文：{}", ChinkFastJson2Utils.toJsonString(getSsoUserInfoResponse));
        return getSsoUserInfoResponse;
    }

    /**
     * 通过免登码获取用户userid(v2)
     *
     * @param dingTalkGetUserInfoV2Req dingTalkGetUserInfoV2Req
     *
     * @return com.liuchink.chinkutils.dingtalk.common.DingTalkCommonResult
     * @author liugang
     * @since 2022/4/18 11:21
     */
    public static OapiV2UserGetuserinfoResponse getUserInfo(DingTalkGetUserInfoV2Req dingTalkGetUserInfoV2Req)
        throws ApiException {
        DingTalkClient client = new DefaultDingTalkClient("https://oapi.dingtalk.com/topapi/v2/user/getuserinfo");
        OapiV2UserGetuserinfoRequest oapiV2UserGetuserinfoRequest = new OapiV2UserGetuserinfoRequest();
        oapiV2UserGetuserinfoRequest.setCode(dingTalkGetUserInfoV2Req.getCode());
        log.debug("钉钉开放平台-身份验证-通过免登码获取用户userid(v2)-请求报文：{}", ChinkFastJson2Utils.toJsonString(dingTalkGetUserInfoV2Req));
        OapiV2UserGetuserinfoResponse oapiV2UserGetuserinfoResponse =
            client.execute(oapiV2UserGetuserinfoRequest, dingTalkGetUserInfoV2Req.getAccessToken());
        log.debug("钉钉开放平台-身份验证-通过免登码获取用户userid(v2)-返回报文：{}",
            ChinkFastJson2Utils.toJsonString(oapiV2UserGetuserinfoResponse));
        return oapiV2UserGetuserinfoResponse;
    }

    /**
     * 根据sns临时授权码获取用户信息
     *
     * @param dingTalkGetUserInfoByCodeReq dingTalkGetUserInfoByCodeReq
     *
     * @return com.liuchink.chinkutils.dingtalk.common.DingTalkCommonResult
     * @author liugang
     * @since 2022/4/18 11:21
     */
    public static OapiSnsGetuserinfoBycodeResponse
        getUserInfoByCode(DingTalkGetUserInfoByCodeReq dingTalkGetUserInfoByCodeReq) throws ApiException {
        DingTalkClient client = new DefaultDingTalkClient("https://oapi.dingtalk.com/sns/getuserinfo_bycode");
        OapiSnsGetuserinfoBycodeRequest oapiSnsGetuserinfoBycodeRequest = new OapiSnsGetuserinfoBycodeRequest();
        oapiSnsGetuserinfoBycodeRequest.setTmpAuthCode(dingTalkGetUserInfoByCodeReq.getTmpAuthCode());
        log.debug("钉钉开放平台-身份验证-根据sns临时授权码获取用户信息-请求报文：{}",
            ChinkFastJson2Utils.toJsonString(dingTalkGetUserInfoByCodeReq));
        OapiSnsGetuserinfoBycodeResponse oapiSnsGetuserinfoBycodeResponse =
            client.execute(oapiSnsGetuserinfoBycodeRequest, dingTalkGetUserInfoByCodeReq.getAccessKey(),
                dingTalkGetUserInfoByCodeReq.getAccessSecret(), dingTalkGetUserInfoByCodeReq.getSuiteTicket());
        log.debug("钉钉开放平台-身份验证-根据sns临时授权码获取用户信息-返回报文：{}",
            ChinkFastJson2Utils.toJsonString(oapiSnsGetuserinfoBycodeResponse));
        return oapiSnsGetuserinfoBycodeResponse;
    }

    /**
     * 获取应用管理员的身份信息
     *
     * @param dingTalkGetAdminUserInfoReq dingTalkGetAdminUserInfoReq
     *
     * @return com.liuchink.chinkutils.dingtalk.common.DingTalkCommonResult
     * @author liugang
     * @since 2022/4/18 11:21
     */
    public static OapiSsoGetuserinfoResponse getAdminUserInfo(DingTalkGetAdminUserInfoReq dingTalkGetAdminUserInfoReq)
        throws ApiException {
        DingTalkClient client = new DefaultDingTalkClient("https://oapi.dingtalk.com/sso/getuserinfo");
        OapiSsoGetuserinfoRequest oapiSsoGetuserinfoRequest = new OapiSsoGetuserinfoRequest();
        oapiSsoGetuserinfoRequest.setCode(dingTalkGetAdminUserInfoReq.getCode());
        oapiSsoGetuserinfoRequest.setAccessToken(dingTalkGetAdminUserInfoReq.getAccessToken());
        oapiSsoGetuserinfoRequest.setHttpMethod("GET");
        log.debug("钉钉开放平台-身份验证-获取应用管理员的身份信息-请求报文：{}", ChinkFastJson2Utils.toJsonString(dingTalkGetAdminUserInfoReq));
        OapiSsoGetuserinfoResponse oapiSsoGetuserinfoResponse =
            client.execute(oapiSsoGetuserinfoRequest, dingTalkGetAdminUserInfoReq.getAccessToken());
        log.debug("钉钉开放平台-身份验证-获取应用管理员的身份信息-返回报文：{}", ChinkFastJson2Utils.toJsonString(oapiSsoGetuserinfoResponse));
        return oapiSsoGetuserinfoResponse;
    }
}
