package com.liuchink.chinkutils.dingtalk.certificate;

import com.aliyun.dingtalkoauth2_1_0.models.*;
import com.aliyun.teautil.models.RuntimeOptions;
import com.dingtalk.api.DefaultDingTalkClient;
import com.dingtalk.api.DingTalkClient;
import com.dingtalk.api.request.OapiGetJsapiTicketRequest;
import com.dingtalk.api.request.OapiGettokenRequest;
import com.dingtalk.api.request.OapiServiceGetCorpTokenRequest;
import com.dingtalk.api.request.OapiSsoGettokenRequest;
import com.dingtalk.api.response.OapiGetJsapiTicketResponse;
import com.dingtalk.api.response.OapiGettokenResponse;
import com.dingtalk.api.response.OapiServiceGetCorpTokenResponse;
import com.dingtalk.api.response.OapiSsoGettokenResponse;
import com.liuchink.chinkutils.dingtalk.certificate.bean.*;
import com.liuchink.chinkutils.dingtalk.ChinkUtilsDingTalkClient;
import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.taobao.api.ApiException;

import lombok.extern.slf4j.Slf4j;

/**
 *
 * 获取凭证
 *
 * @author liugang
 * @since 2022/5/7 15:06
 */
@Slf4j
public class ChinkDingTalkCertificateUtils {
    private ChinkDingTalkCertificateUtils() {

    }

    /**
     * 生成jsapi ticket
     *
     * @param accessToken accessToken
     *
     * @return com.liuchink.chinkutils.dingtalk.common.DingTalkCommonResult
     * @author liugang
     * @since 2022/4/18 11:21
     */
    public static CreateJsapiTicketResponse createJsapiTickets(String accessToken) throws Exception {
        com.aliyun.dingtalkoauth2_1_0.Client client = ChinkUtilsDingTalkClient.getClient();
        com.aliyun.dingtalkoauth2_1_0.models.CreateJsapiTicketHeaders createJsapiTicketHeaders =
            new com.aliyun.dingtalkoauth2_1_0.models.CreateJsapiTicketHeaders();
        createJsapiTicketHeaders.xAcsDingtalkAccessToken = accessToken;
        log.debug("钉钉开放平台-获取凭证-生成jsapi ticket-请求报文：{}", accessToken);
        final CreateJsapiTicketResponse createJsapiTicketResponse = client
            .createJsapiTicketWithOptions(createJsapiTicketHeaders, new com.aliyun.teautil.models.RuntimeOptions());
        log.debug("钉钉开放平台-获取凭证-生成jsapi ticket-返回报文：{}", ChinkFastJson2Utils.toJsonString(createJsapiTicketResponse));
        return createJsapiTicketResponse;
    }

    /**
     * 生成微应用管理后台accessToken
     *
     * @param dingTalkCreateSsoAccessTokenReq createSsoAccessTokenReq
     *
     * @return com.liuchink.chinkutils.dingtalk.common.DingTalkCommonResult
     * @author liugang
     * @since 2022/4/18 11:21
     */
    public static GetSsoAccessTokenResponse
        createSsoAccessToken(DingTalkCreateSsoAccessTokenReq dingTalkCreateSsoAccessTokenReq) throws Exception {
        com.aliyun.dingtalkoauth2_1_0.Client client = ChinkUtilsDingTalkClient.getClient();
        com.aliyun.dingtalkoauth2_1_0.models.GetSsoAccessTokenRequest getSsoAccessTokenRequest =
            new com.aliyun.dingtalkoauth2_1_0.models.GetSsoAccessTokenRequest()
                .setCorpid(dingTalkCreateSsoAccessTokenReq.getCorpid())
                .setSsoSecret(dingTalkCreateSsoAccessTokenReq.getSsoSecret());
        log.debug("钉钉开放平台-获取凭证-生成微应用管理后台accessToken-请求报文：{}",
            ChinkFastJson2Utils.toJsonString(dingTalkCreateSsoAccessTokenReq));
        final GetSsoAccessTokenResponse getSsoAccessTokenResponse = client.getSsoAccessToken(getSsoAccessTokenRequest);
        log.debug("钉钉开放平台-获取凭证-生成微应用管理后台accessToken-返回报文：{}",
            ChinkFastJson2Utils.toJsonString(getSsoAccessTokenResponse));
        return getSsoAccessTokenResponse;
    }

    /**
     * 查询个人授权记录
     *
     * @param accessToken accessToken
     *
     * @return com.liuchink.chinkutils.dingtalk.common.DingTalkCommonResult
     * @author liugang
     * @since 2022/4/18 11:21
     */
    public static GetPersonalAuthRuleResponse queryAuthRules(String accessToken) throws Exception {
        com.aliyun.dingtalkoauth2_1_0.Client client = ChinkUtilsDingTalkClient.getClient();
        com.aliyun.dingtalkoauth2_1_0.models.GetPersonalAuthRuleHeaders getPersonalAuthRuleHeaders =
            new com.aliyun.dingtalkoauth2_1_0.models.GetPersonalAuthRuleHeaders();
        getPersonalAuthRuleHeaders.xAcsDingtalkAccessToken = "accessToken";
        log.debug("钉钉开放平台-获取凭证-查询个人授权记录-请求报文：{}", accessToken);
        final GetPersonalAuthRuleResponse personalAuthRuleWithOptions =
            client.getPersonalAuthRuleWithOptions(getPersonalAuthRuleHeaders, new RuntimeOptions());
        log.debug("钉钉开放平台-获取凭证-查询个人授权记录-返回报文：{}", ChinkFastJson2Utils.toJsonString(personalAuthRuleWithOptions));
        return personalAuthRuleWithOptions;
    }

    /**
     *
     * 获取企业内部应用的accessToken
     *
     * @param dingTalkCreateAccessTokenReq createAccessTokenReq
     *
     * @return com.liuchink.chinkutils.dingtalk.common.DingTalkCommonResult
     * @author liugang
     * @since 2022/4/18 11:04
     */
    public static GetAccessTokenResponse createAccessToken(DingTalkCreateAccessTokenReq dingTalkCreateAccessTokenReq)
        throws Exception {
        com.aliyun.dingtalkoauth2_1_0.Client client = ChinkUtilsDingTalkClient.getClient();
        com.aliyun.dingtalkoauth2_1_0.models.GetAccessTokenRequest getAccessTokenRequest =
            new com.aliyun.dingtalkoauth2_1_0.models.GetAccessTokenRequest()
                .setAppKey(dingTalkCreateAccessTokenReq.getAppKey())
                .setAppSecret(dingTalkCreateAccessTokenReq.getAppSecret());
        log.debug("钉钉开放平台-获取凭证-获取企业内部应用的accessToken-请求报文：{}",
            ChinkFastJson2Utils.toJsonString(dingTalkCreateAccessTokenReq));
        final GetAccessTokenResponse getAccessTokenResponse = client.getAccessToken(getAccessTokenRequest);
        log.debug("钉钉开放平台-获取凭证-获取企业内部应用的accessToken-返回报文：{}", ChinkFastJson2Utils.toJsonString(getAccessTokenResponse));
        return getAccessTokenResponse;
    }

    /**
     *
     * 获取企业accessToken(应用商店应用)
     *
     * @param dingTalkCreateCorpAccessTokenReq createCorpAccessTokenReq
     *
     * @return com.liuchink.chinkutils.dingtalk.common.DingTalkCommonResult
     * @author liugang
     * @since 2022/4/18 11:04
     */
    public static GetCorpAccessTokenResponse
        createCorpAccessToken(DingTalkCreateCorpAccessTokenReq dingTalkCreateCorpAccessTokenReq) throws Exception {
        com.aliyun.dingtalkoauth2_1_0.Client client = ChinkUtilsDingTalkClient.getClient();
        com.aliyun.dingtalkoauth2_1_0.models.GetCorpAccessTokenRequest getCorpAccessTokenRequest =
            new com.aliyun.dingtalkoauth2_1_0.models.GetCorpAccessTokenRequest()
                .setSuiteKey(dingTalkCreateCorpAccessTokenReq.getSuiteKey())
                .setSuiteSecret(dingTalkCreateCorpAccessTokenReq.getSuiteSecret())
                .setAuthCorpId(dingTalkCreateCorpAccessTokenReq.getAuthCorpId())
                .setSuiteTicket(dingTalkCreateCorpAccessTokenReq.getSuiteTicket());
        log.debug("钉钉开放平台-获取凭证-获取企业应用商店应用的accessToken-请求报文：{}",
            ChinkFastJson2Utils.toJsonString(dingTalkCreateCorpAccessTokenReq));
        final GetCorpAccessTokenResponse getCorpAccessTokenResponse =
            client.getCorpAccessToken(getCorpAccessTokenRequest);
        log.debug("钉钉开放平台-获取凭证-获取企业应用商店应用的accessToken-返回报文：{}",
            ChinkFastJson2Utils.toJsonString(getCorpAccessTokenResponse));
        return getCorpAccessTokenResponse;
    }

    /**
     *
     * 获取用户token
     *
     * @param dingTalkGetUserAccessTokenReq getUserAccessTokenReq
     *
     * @return com.liuchink.chinkutils.dingtalk.common.DingTalkCommonResult
     * @author liugang
     * @since 2022/4/18 11:04
     */
    public static GetUserTokenResponse getUserAccessToken(DingTalkGetUserAccessTokenReq dingTalkGetUserAccessTokenReq)
        throws Exception {
        com.aliyun.dingtalkoauth2_1_0.Client client = ChinkUtilsDingTalkClient.getClient();
        com.aliyun.dingtalkoauth2_1_0.models.GetUserTokenRequest getUserTokenRequest =
            new com.aliyun.dingtalkoauth2_1_0.models.GetUserTokenRequest()
                .setClientId(dingTalkGetUserAccessTokenReq.getClientId())
                .setClientSecret(dingTalkGetUserAccessTokenReq.getClientSecret())
                .setCode(dingTalkGetUserAccessTokenReq.getCode())
                .setGrantType(dingTalkGetUserAccessTokenReq.getGrantType())
                .setRefreshToken(dingTalkGetUserAccessTokenReq.getRefreshToken());
        log.debug("钉钉开放平台-获取凭证-获取用户token-请求报文：{}", ChinkFastJson2Utils.toJsonString(dingTalkGetUserAccessTokenReq));
        final GetUserTokenResponse getUserTokenResponse = client.getUserToken(getUserTokenRequest);
        log.debug("钉钉开放平台-获取凭证-获取用户token-返回报文：{}", ChinkFastJson2Utils.toJsonString(getUserTokenResponse));
        return getUserTokenResponse;
    }

    /**
     *
     * 获取第三方应用授权企业的access_token
     *
     * @param dingTalkGetCorpTokenReq dingTalkGetCorpTokenReq
     *
     * @return com.liuchink.chinkutils.dingtalk.common.DingTalkCommonResult
     * @author liugang
     * @since 2022/4/18 11:04
     */
    public static OapiServiceGetCorpTokenResponse getCorpToken(DingTalkGetCorpTokenReq dingTalkGetCorpTokenReq)
        throws Exception {
        DingTalkClient client = new DefaultDingTalkClient("https://oapi.dingtalk.com/service/get_corp_token");
        OapiServiceGetCorpTokenRequest oapiServiceGetCorpTokenRequest = new OapiServiceGetCorpTokenRequest();
        oapiServiceGetCorpTokenRequest.setAuthCorpid(dingTalkGetCorpTokenReq.getAuthCorpid());
        log.debug("钉钉开放平台-获取凭证-获取第三方应用授权企业的access_token-请求报文：{}",
            ChinkFastJson2Utils.toJsonString(dingTalkGetCorpTokenReq));
        OapiServiceGetCorpTokenResponse oapiServiceGetCorpTokenResponse =
            client.execute(oapiServiceGetCorpTokenRequest, dingTalkGetCorpTokenReq.getAccessKey(),
                dingTalkGetCorpTokenReq.getAccessSecret(), dingTalkGetCorpTokenReq.getSuiteTicket());
        log.debug("钉钉开放平台-获取凭证-获取第三方应用授权企业的access_token-返回报文：{}",
            ChinkFastJson2Utils.toJsonString(oapiServiceGetCorpTokenResponse));
        return oapiServiceGetCorpTokenResponse;
    }

    /**
     *
     * 获取应用后台免登凭证
     *
     * @param dingTalkGetSsoToken dingTalkGetSsoToken
     *
     * @return com.liuchink.chinkutils.dingtalk.common.DingTalkCommonResult
     * @author liugang
     * @since 2022/4/18 11:04
     */
    public static OapiSsoGettokenResponse getSsoToken(DingTalkGetSsoToken dingTalkGetSsoToken) throws ApiException {
        DingTalkClient client = new DefaultDingTalkClient("https://oapi.dingtalk.com/sso/gettoken");
        OapiSsoGettokenRequest oapiSsoGettokenRequest = new OapiSsoGettokenRequest();
        oapiSsoGettokenRequest.setCorpid(dingTalkGetSsoToken.getCorpId());
        oapiSsoGettokenRequest.setCorpsecret(dingTalkGetSsoToken.getCorpSecret());
        oapiSsoGettokenRequest.setHttpMethod("GET");
        log.debug("钉钉开放平台-获取凭证-获取应用后台免登凭证-请求报文：{}", ChinkFastJson2Utils.toJsonString(dingTalkGetSsoToken));
        OapiSsoGettokenResponse oapiSsoGettokenResponse = client.execute(oapiSsoGettokenRequest);
        log.debug("钉钉开放平台-获取凭证-获取应用后台免登凭证-返回报文：{}", ChinkFastJson2Utils.toJsonString(oapiSsoGettokenResponse));
        return oapiSsoGettokenResponse;
    }

    /**
     *
     * 获取jsapi_ticket
     *
     * @param accessToken accessToken
     *
     * @return com.liuchink.chinkutils.dingtalk.common.DingTalkCommonResult
     * @author liugang
     * @since 2022/4/18 11:04
     */
    public static OapiGetJsapiTicketResponse getJsApiTicket(String accessToken) throws ApiException {
        DingTalkClient client = new DefaultDingTalkClient("https://oapi.dingtalk.com/get_jsapi_ticket");
        OapiGetJsapiTicketRequest req = new OapiGetJsapiTicketRequest();
        req.setHttpMethod("GET");
        log.debug("钉钉开放平台-获取凭证-获取jsapi_ticket-请求报文：{}", accessToken);
        OapiGetJsapiTicketResponse oapiGetJsapiTicketResponse = client.execute(req, accessToken);
        log.debug("钉钉开放平台-获取凭证-获取jsapi_ticket-返回报文：{}", ChinkFastJson2Utils.toJsonString(oapiGetJsapiTicketResponse));
        return oapiGetJsapiTicketResponse;
    }

    /**
     *
     * 获取企业内部应用的accessToken
     *
     * @param dingTalkGetToken dingTalkGetToken
     *
     * @return com.liuchink.chinkutils.dingtalk.common.DingTalkCommonResult
     * @author liugang
     * @since 2022/4/18 11:04
     */
    public static OapiGettokenResponse getToken(DingTalkGetToken dingTalkGetToken) throws ApiException {
        DingTalkClient client = new DefaultDingTalkClient("https://oapi.dingtalk.com/gettoken");
        OapiGettokenRequest req = new OapiGettokenRequest();
        req.setAppkey(dingTalkGetToken.getAppkey());
        req.setAppsecret(dingTalkGetToken.getAppsecret());
        req.setHttpMethod("GET");
        log.debug("钉钉开放平台-获取企业内部应用的accessToken-请求报文：{}", ChinkFastJson2Utils.toJsonString(dingTalkGetToken));
        OapiGettokenResponse oapiGettokenResponse = client.execute(req);
        log.debug("钉钉开放平台-获取凭证-获取企业内部应用的accessToken-返回报文：{}", ChinkFastJson2Utils.toJsonString(oapiGettokenResponse));
        return oapiGettokenResponse;
    }
}
