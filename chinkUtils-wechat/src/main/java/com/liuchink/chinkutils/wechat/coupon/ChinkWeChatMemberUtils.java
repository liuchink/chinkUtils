package com.liuchink.chinkutils.wechat.coupon;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;

import com.google.common.collect.Maps;
import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.liuchink.chinkutils.wechat.common.ChinkWeChatSendRequestUtils;
import com.liuchink.chinkutils.wechat.common.bean.ErrorInfo;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;
import com.liuchink.chinkutils.wechat.coupon.bean.member.activate.ActivateMember;
import com.liuchink.chinkutils.wechat.coupon.bean.member.activate.ActivateMemberOpenCardField;
import com.liuchink.chinkutils.wechat.coupon.bean.member.create.MemberCard;
import com.liuchink.chinkutils.wechat.coupon.bean.member.pay.MemberPayCoupon;
import com.liuchink.chinkutils.wechat.coupon.bean.member.recommend.MemberRecommend;
import com.liuchink.chinkutils.wechat.coupon.result.MemberInfoResp;
import com.liuchink.chinkutils.wechat.coupon.result.MemberPayCouponResp;
import com.liuchink.chinkutils.wechat.coupon.result.MemberResp;

import lombok.extern.slf4j.Slf4j;

/**
 * 微信会员卡
 *
 * @author liugang
 * @since 2018/7/17 19:01
 */
@Slf4j
public class ChinkWeChatMemberUtils {

    private ChinkWeChatMemberUtils() {

    }

    /**
     * 微信创建会员卡
     *
     * @param accessToken accessToken
     * @param memberCard memberCard
     * @return com.liuchink.chinkutils.wechat.coupon.result.MemberResult
     * @author liugang
     * @since 2018/7/17 20:23
     */
    public static MemberResp createMember(String accessToken, MemberCard memberCard) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/card/create?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(memberCard);
        return ChinkWeChatSendRequestUtils.sendPostRequest(MemberResp.class, url, postValue,
            "chinkUtils-wechat-member-createMember>");
    }

    /**
     * 微信激活会员卡
     *
     * @param accessToken accessToken
     * @param activateMember activateMember
     * @return com.liuchink.chinkutils.wechat.common.bean.ErrorInfo
     * @author liugang
     * @since 2019/7/1 21:49
     */
    public static ErrorInfo activateMember(String accessToken, ActivateMember activateMember) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/card/membercard/activate?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(activateMember);
        return ChinkWeChatSendRequestUtils
            .sendPostRequest(WeChatCommonResp.class, url, postValue, "chinkUtils-wechat-member-activateMember>")
            .getErrorInfo();
    }

    /**
     * 微信设置开卡字段
     *
     * @param accessToken accessToken
     * @param activateMemberOpenCardField activateMemberOpenCardField
     * @return java.lang.String
     * @author liugang
     * @since 2018/7/31 13:40
     */
    public static ErrorInfo setCreateMemberField(String accessToken,
        ActivateMemberOpenCardField activateMemberOpenCardField) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/card/membercard/activateuserform/set?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(activateMemberOpenCardField);
        return ChinkWeChatSendRequestUtils
            .sendPostRequest(MemberResp.class, url, postValue, "chinkUtils-wechat-member-setCreateMemberField>")
            .getErrorInfo();
    }

    /**
     * 微信获取会员信息
     *
     * @param accessToken accessToken
     * @param code code
     * @param cardId cardId
     * @return com.liuchink.chinkutils.wechat.coupon.result.MemberInfoResult
     * @author liugang
     * @since 2019/7/2 9:58
     */
    public static MemberInfoResp getMemberInfo(String accessToken, String cardId, String code) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/card/membercard/userinfo/get?access_token=" + accessToken;
        Map<String, String> map = Maps.newHashMap();
        map.put("card_id", cardId);
        map.put("code", code);
        String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(map);
        return ChinkWeChatSendRequestUtils.sendPostRequest(MemberInfoResp.class, url, postValue,
            "chinkUtils-wechat-member-getMemberInfo>");
    }

    /**
     * 微信修改会员卡
     *
     * @param accessToken accessToken
     * @param cardId cardId
     * @param memberCard memberCard
     * @return com.liuchink.chinkutils.wechat.coupon.result.MemberResult
     * @author liugang
     * @since 2018/8/13 9:54
     */
    public static MemberResp updateMemer(String accessToken, String cardId, MemberCard memberCard) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        Map<String, Object> map = Maps.newHashMap();
        String url = "https://api.weixin.qq.com/card/update?access_token=" + accessToken;
        map.put("card_id", cardId);
        map.put("member_card", memberCard);
        String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(map);
        return ChinkWeChatSendRequestUtils.sendPostRequest(MemberResp.class, url, postValue,
            "chinkUtils-wechat-member-updateMemer>");
    }

    /**
     * 微信会员卡设置跟随推荐接口
     *
     * @param accessToken accessToken
     * @param memberRecommend memberRecommend
     * @return com.liuchink.chinkutils.wechat.common.bean.ErrorInfo
     * @author liugang
     * @since 2019/7/2 10:22
     */
    public static ErrorInfo setRecommend(String accessToken, MemberRecommend memberRecommend) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/card/update?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(memberRecommend);
        return ChinkWeChatSendRequestUtils
            .sendPostRequest(WeChatCommonResp.class, url, postValue, "chinkUtils-wechat-member-setRecommend>")
            .getErrorInfo();
    }

    /**
     * 微信设置支付后投放卡券接口
     *
     * @param accessToken accessToken
     * @param memberPayCoupon memberPayCoupon
     * @return com.liuchink.chinkutils.wechat.coupon.result.MemberPayCouponResult
     * @author liugang
     * @since 2019/7/2 10:38
     */
    public static MemberPayCouponResp setPayCoupon(String accessToken, MemberPayCoupon memberPayCoupon)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/card/paygiftcard/add?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(memberPayCoupon);
        return ChinkWeChatSendRequestUtils.sendPostRequest(MemberPayCouponResp.class, url, postValue,
            "chinkUtils-wechat-member-setPayCoupon>");
    }

    /**
     * 微信删除支付后投放卡券规则接口
     *
     * @param accessToken accessToken
     * @param ruleId ruleId
     * @return com.liuchink.chinkutils.wechat.common.bean.ErrorInfo
     * @author liugang
     * @since 2019/7/2 11:50
     */
    public static ErrorInfo deletePayCoupon(String accessToken, String ruleId) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/card/paygiftcard/delete?access_token=" + accessToken;
        Map<String, String> map = Maps.newHashMap();
        map.put("rule_id", ruleId);
        String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(map);
        return ChinkWeChatSendRequestUtils
            .sendPostRequest(MemberPayCouponResp.class, url, postValue, "chinkUtils-wechat-member-deletePayCoupon>")
            .getErrorInfo();
    }

    /**
     * 会员卡号解密
     *
     * @param accessToken accessToken
     * @param decryptStr decryptStr
     * @return com.liuchink.chinkutils.wechat.coupon.result.MemberResult
     * @author liugang
     * @since 2018/8/1 13:46
     */
    public static MemberResp decrypt(String accessToken, String decryptStr) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/card/code/decrypt?access_token=" + accessToken;
        Map<String, String> map = Maps.newHashMap();
        map.put("encrypt_code", decryptStr);
        String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(map);
        return ChinkWeChatSendRequestUtils.sendPostRequest(MemberResp.class, url, postValue,
            "chinkUtils-wechat-member-decrypt>");
    }

    /**
     * 小程序获取开卡插件参数
     *
     * @param accessToken accessToken
     * @param cardId cardId
     * @param outerStr outerStr
     * @return com.liuchink.chinkutils.wechat.coupon.result.MemberResult
     * @author liugang
     * @since 2018/7/18 14:58
     */
    public static MemberResp getAppletCreateParams(String accessToken, String cardId, String outerStr)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/card/membercard/activate/geturl?access_token=" + accessToken;
        Map<String, String> map = Maps.newHashMap();
        map.put("card_id", cardId);
        map.put("outer_str", outerStr);
        String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(map);
        return ChinkWeChatSendRequestUtils.sendPostRequest(MemberResp.class, url, postValue,
            "chinkUtils-wechat-member-getAppletCreateParams>");
    }

}
