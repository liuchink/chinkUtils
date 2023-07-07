package com.liuchink.chinkutils.dingtalk.certificate;

import com.aliyun.dingtalkoauth2_1_0.models.GetSsoUserInfoHeaders;
import com.aliyun.dingtalkoauth2_1_0.models.GetSsoUserInfoRequest;
import com.aliyun.dingtalkoauth2_1_0.models.GetSsoUserInfoResponse;
import com.aliyun.tea.TeaException;
import com.aliyun.teautil.models.RuntimeOptions;
import com.dingtalk.api.DefaultDingTalkClient;
import com.dingtalk.api.DingTalkClient;
import com.dingtalk.api.request.OapiSnsGetuserinfoBycodeRequest;
import com.dingtalk.api.request.OapiSsoGetuserinfoRequest;
import com.dingtalk.api.request.OapiV2UserGetuserinfoRequest;
import com.dingtalk.api.response.OapiSnsGetuserinfoBycodeResponse;
import com.dingtalk.api.response.OapiSsoGetuserinfoResponse;
import com.dingtalk.api.response.OapiV2UserGetuserinfoResponse;
import com.liuchink.chinkutils.dingtalk.common.ChinkUtilsDingTalkClient;
import com.liuchink.chinkutils.dingtalk.common.DingTalkCommonResult;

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
     * 查询微应用后台免登的用户信息
     *
     * @param accessToken accessToken
     *
     * @return com.liuchink.chinkutils.dingtalk.common.DingTalkCommonResult
     * @author liugang
     * @since 2022/4/18 11:21
     */
    public static DingTalkCommonResult<GetSsoUserInfoResponse> ssoUserInfo(String accessToken, String code) {
        DingTalkCommonResult<GetSsoUserInfoResponse> commonResult = new DingTalkCommonResult<>();
        try {
            com.aliyun.dingtalkoauth2_1_0.Client client = ChinkUtilsDingTalkClient.getClient();
            GetSsoUserInfoHeaders getSsoUserInfoHeaders = new GetSsoUserInfoHeaders();
            getSsoUserInfoHeaders.xAcsDingtalkAccessToken = accessToken;
            GetSsoUserInfoRequest getSsoUserInfoRequest = new GetSsoUserInfoRequest().setCode(code);
            GetSsoUserInfoResponse createJsapiTicketResponse =
                client.getSsoUserInfoWithOptions(getSsoUserInfoRequest, getSsoUserInfoHeaders, new RuntimeOptions());
            commonResult.setDate(createJsapiTicketResponse);
        } catch (TeaException teaException) {
            if (!com.aliyun.teautil.Common.empty(teaException.code)
                && !com.aliyun.teautil.Common.empty(teaException.message)) {
                commonResult.setCode(teaException.code);
                commonResult.setMessage(teaException.message);
            }

        } catch (Exception exception) {
            TeaException teaException = new TeaException(exception.getMessage(), exception);
            if (!com.aliyun.teautil.Common.empty(teaException.code)
                && !com.aliyun.teautil.Common.empty(teaException.message)) {
                commonResult.setCode(teaException.code);
                commonResult.setMessage(teaException.message);
            }
        }
        return commonResult;
    }

    /**
     * 通过免登码获取用户userid(v2)
     *
     * @param accessToken accessToken
     *
     * @return com.liuchink.chinkutils.dingtalk.common.DingTalkCommonResult
     * @author liugang
     * @since 2022/4/18 11:21
     */
    public static DingTalkCommonResult<OapiV2UserGetuserinfoResponse> getUserInfo(String accessToken, String code) {
        DingTalkCommonResult<OapiV2UserGetuserinfoResponse> commonResult = new DingTalkCommonResult<>();
        try {
            DingTalkClient client = new DefaultDingTalkClient("https://oapi.dingtalk.com/topapi/v2/user/getuserinfo");
            OapiV2UserGetuserinfoRequest oapiV2UserGetuserinfoRequest = new OapiV2UserGetuserinfoRequest();
            oapiV2UserGetuserinfoRequest.setCode(code);
            OapiV2UserGetuserinfoResponse oapiV2UserGetuserinfoResponse =
                client.execute(oapiV2UserGetuserinfoRequest, accessToken);
            commonResult.setCode(oapiV2UserGetuserinfoResponse.getErrorCode());
            commonResult.setMessage(oapiV2UserGetuserinfoResponse.getErrmsg());
            commonResult.setDate(oapiV2UserGetuserinfoResponse);
        } catch (TeaException teaException) {
            if (!com.aliyun.teautil.Common.empty(teaException.code)
                && !com.aliyun.teautil.Common.empty(teaException.message)) {
                commonResult.setCode(teaException.code);
                commonResult.setMessage(teaException.message);
            }

        } catch (Exception exception) {
            TeaException teaException = new TeaException(exception.getMessage(), exception);
            if (!com.aliyun.teautil.Common.empty(teaException.code)
                && !com.aliyun.teautil.Common.empty(teaException.message)) {
                commonResult.setCode(teaException.code);
                commonResult.setMessage(teaException.message);
            }
        }
        return commonResult;
    }

    /**
     * 根据sns临时授权码获取用户信息
     *
     * @param accessKey accessKey
     * @param accessSecret accessSecret
     * @param suiteTicket suiteTicket
     * @param tmpAuthCode tmpAuthCode
     *
     * @return com.liuchink.chinkutils.dingtalk.common.DingTalkCommonResult
     * @author liugang
     * @since 2022/4/18 11:21
     */
    public static DingTalkCommonResult<OapiSnsGetuserinfoBycodeResponse> getUserInfoByCode(String accessKey,
        String accessSecret, String suiteTicket, String tmpAuthCode) {
        DingTalkCommonResult<OapiSnsGetuserinfoBycodeResponse> commonResult = new DingTalkCommonResult<>();
        try {
            DingTalkClient client = new DefaultDingTalkClient("https://oapi.dingtalk.com/sns/getuserinfo_bycode");
            OapiSnsGetuserinfoBycodeRequest oapiSnsGetuserinfoBycodeRequest = new OapiSnsGetuserinfoBycodeRequest();
            oapiSnsGetuserinfoBycodeRequest.setTmpAuthCode(tmpAuthCode);
            OapiSnsGetuserinfoBycodeResponse oapiSnsGetuserinfoBycodeResponse =
                client.execute(oapiSnsGetuserinfoBycodeRequest, accessKey, accessSecret, suiteTicket);
            commonResult.setDate(oapiSnsGetuserinfoBycodeResponse);
        } catch (TeaException teaException) {
            if (!com.aliyun.teautil.Common.empty(teaException.code)
                && !com.aliyun.teautil.Common.empty(teaException.message)) {
                commonResult.setCode(teaException.code);
                commonResult.setMessage(teaException.message);
            }

        } catch (Exception exception) {
            TeaException teaException = new TeaException(exception.getMessage(), exception);
            if (!com.aliyun.teautil.Common.empty(teaException.code)
                && !com.aliyun.teautil.Common.empty(teaException.message)) {
                commonResult.setCode(teaException.code);
                commonResult.setMessage(teaException.message);
            }
        }
        return commonResult;
    }

    /**
     * 获取应用管理员的身份信息
     *
     * @param accessToken accessToken
     *
     * @return com.liuchink.chinkutils.dingtalk.common.DingTalkCommonResult
     * @author liugang
     * @since 2022/4/18 11:21
     */
    public static DingTalkCommonResult<OapiSsoGetuserinfoResponse> getAdminUserInfo(String accessToken, String code) {
        DingTalkCommonResult<OapiSsoGetuserinfoResponse> commonResult = new DingTalkCommonResult<>();
        try {
            DingTalkClient client = new DefaultDingTalkClient("https://oapi.dingtalk.com/sso/getuserinfo");
            OapiSsoGetuserinfoRequest oapiSsoGetuserinfoRequest = new OapiSsoGetuserinfoRequest();
            oapiSsoGetuserinfoRequest.setCode(code);
            oapiSsoGetuserinfoRequest.setAccessToken(accessToken);
            oapiSsoGetuserinfoRequest.setHttpMethod("GET");
            OapiSsoGetuserinfoResponse oapiSsoGetuserinfoResponse =
                client.execute(oapiSsoGetuserinfoRequest, accessToken);
            commonResult.setDate(oapiSsoGetuserinfoResponse);
        } catch (TeaException teaException) {
            if (!com.aliyun.teautil.Common.empty(teaException.code)
                && !com.aliyun.teautil.Common.empty(teaException.message)) {
                commonResult.setCode(teaException.code);
                commonResult.setMessage(teaException.message);
            }

        } catch (Exception exception) {
            TeaException teaException = new TeaException(exception.getMessage(), exception);
            if (!com.aliyun.teautil.Common.empty(teaException.code)
                && !com.aliyun.teautil.Common.empty(teaException.message)) {
                commonResult.setCode(teaException.code);
                commonResult.setMessage(teaException.message);
            }
        }
        return commonResult;
    }
}
