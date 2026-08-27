package com.liuchink.chinkutils.wechat.datacube;

import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.liuchink.chinkutils.wechat.common.ChinkWeChatSendRequestUtils;
import com.liuchink.chinkutils.wechat.datacube.bean.*;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

/**
 * @author liugang
 * @since 2026/8/27 8:31
 */
@Slf4j
public class ChinkWeChatDatacubeUtils {
    private ChinkWeChatDatacubeUtils() {}

    /**
     * 获取用户增减数据
     *
     * @param accessToken accessToken
     * @param weChatGetUserSummaryReq 请求参数
     * @return 用户增减数据响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGetUserSummaryResp getUserSummary(String accessToken,
        WeChatGetUserSummaryReq weChatGetUserSummaryReq) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/datacube/getusersummary?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatGetUserSummaryReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatGetUserSummaryResp.class, url, postValue,
            "chinkUtils-datacube-usersummary");
    }

    /**
     * 获取累计用户数据
     *
     * @param accessToken accessToken
     * @param weChatGetUserCumulateReq 请求参数
     * @return 累计用户数据响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGetUserCumulateResp getUserCumulate(String accessToken,
        WeChatGetUserCumulateReq weChatGetUserCumulateReq) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/datacube/getusercumulate?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatGetUserCumulateReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatGetUserCumulateResp.class, url, postValue,
            "chinkUtils-datacube-usercumulate");
    }

    /**
     * 获取图文群发每日数据
     *
     * @param accessToken accessToken
     * @param weChatGetArticleSummaryReq 请求参数
     * @return 图文群发每日数据响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGetArticleSummaryResp getArticleSummary(String accessToken,
        WeChatGetArticleSummaryReq weChatGetArticleSummaryReq) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/datacube/getarticlesummary?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatGetArticleSummaryReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatGetArticleSummaryResp.class, url, postValue,
            "chinkUtils-datacube-articlesummary");
    }

    /**
     * 获取图文阅读分时数据
     *
     * @param accessToken accessToken
     * @param weChatGetUserReadHourReq 请求参数
     * @return 图文阅读分时数据响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGetUserReadHourResp getUserReadHour(String accessToken,
        WeChatGetUserReadHourReq weChatGetUserReadHourReq) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/datacube/getuserreadhour?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatGetUserReadHourReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatGetUserReadHourResp.class, url, postValue,
            "chinkUtils-datacube-userreadhour");
    }

    /**
     * 获取图文转发分时数据
     *
     * @param accessToken accessToken
     * @param weChatGetUserShareHourReq 请求参数
     * @return 图文转发分时数据响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGetUserShareHourResp getUserShareHour(String accessToken,
        WeChatGetUserShareHourReq weChatGetUserShareHourReq) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/datacube/getusersharehour?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatGetUserShareHourReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatGetUserShareHourResp.class, url, postValue,
            "chinkUtils-datacube-usersharehour");
    }

    /**
     * 获取图文阅读概况数据
     *
     * @param accessToken accessToken
     * @param weChatGetUserReadReq 请求参数
     * @return 图文阅读概况数据响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGetUserReadResp getUserRead(String accessToken, WeChatGetUserReadReq weChatGetUserReadReq)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/datacube/getuserread?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatGetUserReadReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatGetUserReadResp.class, url, postValue,
            "chinkUtils-datacube-userread");
    }

    /**
     * 获取图文群发总数据
     * <p>
     * 注意：本接口已停止维护，请尽快使用新接口替换
     * </p>
     *
     * @param accessToken accessToken
     * @param weChatGetArticleTotalReq 请求参数
     * @return 图文群发总数据响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGetArticleTotalResp getArticleTotal(String accessToken,
        WeChatGetArticleTotalReq weChatGetArticleTotalReq) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/datacube/getarticletotal?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatGetArticleTotalReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatGetArticleTotalResp.class, url, postValue,
            "chinkUtils-datacube-articletotal");
    }

    /**
     * 获取图文转发概况数据
     * <p>
     * 注意：本接口已停止维护，请尽快使用新接口替换
     * </p>
     *
     * @param accessToken accessToken
     * @param weChatGetUserShareReq 请求参数
     * @return 图文转发概况数据响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGetUserShareResp getUserShare(String accessToken, WeChatGetUserShareReq weChatGetUserShareReq)
        throws IOException, NoSuchAlgorithmException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        String url = "https://api.weixin.qq.com/datacube/getusershare?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatGetUserShareReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatGetUserShareResp.class, url, postValue,
            "chinkUtils-datacube-usershare");
    }

    /**
     * 获取发表内容每日阅读数据
     * <p>
     * 注意：日期范围仅支持查询1天
     * </p>
     *
     * @param accessToken accessToken
     * @param weChatGetArticleReadReq 请求参数
     * @return 发表内容每日阅读数据响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGetArticleReadResp getArticleRead(String accessToken,
        WeChatGetArticleReadReq weChatGetArticleReadReq) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/datacube/getarticleread?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatGetArticleReadReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatGetArticleReadResp.class, url, postValue,
            "chinkUtils-datacube-articleread");
    }

    /**
     * 获取发表内容每日分享数据
     * <p>
     * 注意：日期范围仅支持查询1天
     * </p>
     *
     * @param accessToken accessToken
     * @param weChatGetArticleShareReq 请求参数
     * @return 发表内容每日分享数据响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGetArticleShareResp getArticleShare(String accessToken,
        WeChatGetArticleShareReq weChatGetArticleShareReq) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/datacube/getarticleshare?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatGetArticleShareReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatGetArticleShareResp.class, url, postValue,
            "chinkUtils-datacube-articleshare");
    }

    /**
     * 获取发表内容概况总数据
     * <p>
     * 统计方式为：[开始日期-结束日期]期间内，每天发表内容指标的概览数据。
     * </p>
     * <p>
     * 注意：查询日期范围最长支持30天，数据存储起始时间为2025-11-01
     * </p>
     *
     * @param accessToken accessToken
     * @param weChatGetBizSummaryReq 请求参数
     * @return 发表内容概况总数据响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGetBizSummaryResp getBizSummary(String accessToken,
        WeChatGetBizSummaryReq weChatGetBizSummaryReq) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/datacube/getbizsummary?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatGetBizSummaryReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatGetBizSummaryResp.class, url, postValue,
            "chinkUtils-datacube-bizsummary");
    }

    /**
     * 获取发表内容发表详细数据
     * <p>
     * 返回 [开始日期-结束日期] 期间发表的所有内容的详细数据。
     * </p>
     * <p>
     * 统计方式为：每篇发表内容在统计周期内（最大30天），每天产生的指标数据的总和。
     * </p>
     * <p>
     * 注意：日期范围仅支持查询1天，数据存储起始时间为2025-11-01
     * </p>
     *
     * @param accessToken accessToken
     * @param weChatGetArticleTotalDetailReq 请求参数
     * @return 发表内容发表详细数据响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGetArticleTotalDetailResp getArticleTotalDetail(String accessToken,
        WeChatGetArticleTotalDetailReq weChatGetArticleTotalDetailReq) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/datacube/getarticletotaldetail?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatGetArticleTotalDetailReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatGetArticleTotalDetailResp.class, url, postValue,
            "chinkUtils-datacube-articletotaldetail");
    }

    /**
     * 获取消息发送概况数据
     * <p>
     * 返回 [开始日期-结束日期] 期间每天各类消息的上行发送概况。
     * </p>
     * <p>
     * 注意：begin_date与end_date差值小于7天，数据从2014-12-01开始存储
     * </p>
     *
     * @param accessToken accessToken
     * @param weChatGetUpstreamMsgReq 请求参数
     * @return 消息发送概况数据响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGetUpstreamMsgResp getUpstreamMsg(String accessToken,
        WeChatGetUpstreamMsgReq weChatGetUpstreamMsgReq) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/datacube/getupstreammsg?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatGetUpstreamMsgReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatGetUpstreamMsgResp.class, url, postValue,
            "chinkUtils-datacube-upstreammsg");
    }

    /**
     * 获取消息发送月数据
     * <p>
     * 每个月的周期数据的数据标注日期在当月的第一天（当月1日或周一）。
     * </p>
     * <p>
     * 注意：begin_date和end_date必须为同一天，在某一月过后去调用接口，才能获取到该周期的数据。
     * </p>
     *
     * @param accessToken accessToken
     * @param weChatGetUpstreamMsgMonthReq 请求参数
     * @return 消息发送月数据响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGetUpstreamMsgMonthResp getUpstreamMsgMonth(String accessToken,
        WeChatGetUpstreamMsgMonthReq weChatGetUpstreamMsgMonthReq) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/datacube/getupstreammsgmonth?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatGetUpstreamMsgMonthReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatGetUpstreamMsgMonthResp.class, url, postValue,
            "chinkUtils-datacube-upstreammsgmonth");
    }

    /**
     * 获取消息发送分布周数据
     * <p>
     * 返回 [开始日期-结束日期] 期间每天消息发送量的分布情况。
     * </p>
     * <p>
     * 注意：begin_date与end_date跨度不超过15天
     * </p>
     *
     * @param accessToken accessToken
     * @param weChatGetUpstreamMsgDistWeekReq 请求参数
     * @return 消息发送分布周数据响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGetUpstreamMsgDistWeekResp getUpstreamMsgDistWeek(String accessToken,
        WeChatGetUpstreamMsgDistWeekReq weChatGetUpstreamMsgDistWeekReq) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/datacube/getupstreammsgdistweek?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatGetUpstreamMsgDistWeekReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatGetUpstreamMsgDistWeekResp.class, url, postValue,
            "chinkUtils-datacube-upstreammsgdistweek");
    }

    /**
     * 获取消息发送分布月数据
     * <p>
     * 返回 [开始日期-结束日期] 期间每天消息发送量的分布情况。
     * </p>
     * <p>
     * 注意：begin_date与end_date跨度不超过15天
     * </p>
     *
     * @param accessToken accessToken
     * @param weChatGetUpstreamMsgDistMonthReq 请求参数
     * @return 消息发送分布月数据响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGetUpstreamMsgDistMonthResp getUpstreamMsgDistMonth(String accessToken,
        WeChatGetUpstreamMsgDistMonthReq weChatGetUpstreamMsgDistMonthReq) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/datacube/getupstreammsgdistmonth?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatGetUpstreamMsgDistMonthReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatGetUpstreamMsgDistMonthResp.class, url, postValue,
            "chinkUtils-datacube-upstreammsgdistmonth");
    }

    /**
     * 获取消息发送分时数据
     * <p>
     * 返回指定日期内每小时各类消息的上行发送概况。
     * </p>
     * <p>
     * 注意：begin_date与end_date必须为同一天，数据从2014-12-01开始存储
     * </p>
     *
     * @param accessToken accessToken
     * @param weChatGetUpstreamMsgHourReq 请求参数
     * @return 消息发送分时数据响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGetUpstreamMsgHourResp getUpstreamMsgHour(String accessToken,
        WeChatGetUpstreamMsgHourReq weChatGetUpstreamMsgHourReq) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/datacube/getupstreammsghour?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatGetUpstreamMsgHourReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatGetUpstreamMsgHourResp.class, url, postValue,
            "chinkUtils-datacube-upstreammsghour");
    }

    /**
     * 获取消息发送周数据
     * <p>
     * 每个周的周期数据的数据标注日期在当周的第一天（当月1日或周一）。
     * </p>
     * <p>
     * 注意：begin_date与end_date必须为同一天，在某一周过后去调用接口，才能获取到该周期的数据。
     * </p>
     *
     * @param accessToken accessToken
     * @param weChatGetUpstreamMsgWeekReq 请求参数
     * @return 消息发送周数据响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGetUpstreamMsgWeekResp getUpstreamMsgWeek(String accessToken,
        WeChatGetUpstreamMsgWeekReq weChatGetUpstreamMsgWeekReq) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/datacube/getupstreammsgweek?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatGetUpstreamMsgWeekReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatGetUpstreamMsgWeekResp.class, url, postValue,
            "chinkUtils-datacube-upstreammsgweek");
    }

    /**
     * 获取消息发送分布数据
     * <p>
     * 返回 [开始日期-结束日期] 期间消息发送量的分布情况。
     * </p>
     * <p>
     * 注意：begin_date与end_date跨度不超过15天，数据从2014-12-01开始存储
     * </p>
     *
     * @param accessToken accessToken
     * @param weChatGetUpstreamMsgDistReq 请求参数
     * @return 消息发送分布数据响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGetUpstreamMsgDistResp getUpstreamMsgDist(String accessToken,
        WeChatGetUpstreamMsgDistReq weChatGetUpstreamMsgDistReq) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/datacube/getupstreammsgdist?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatGetUpstreamMsgDistReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatGetUpstreamMsgDistResp.class, url, postValue,
            "chinkUtils-datacube-upstreammsgdist");
    }

    /**
     * 获取被动回复概要数据
     * <p>
     * 返回 [开始日期-结束日期] 期间每天被动回复消息的概况数据。
     * </p>
     * <p>
     * 注意：仅支持查询2014年12月1日之后的数据，最大时间跨度30天
     * </p>
     *
     * @param accessToken accessToken
     * @param weChatGetInterfaceSummaryReq 请求参数
     * @return 被动回复概要数据响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGetInterfaceSummaryResp getInterfaceSummary(String accessToken,
        WeChatGetInterfaceSummaryReq weChatGetInterfaceSummaryReq) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/datacube/getinterfacesummary?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatGetInterfaceSummaryReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatGetInterfaceSummaryResp.class, url, postValue,
            "chinkUtils-datacube-interfacesummary");
    }

    /**
     * 获取被动回复分布数据
     * <p>
     * 返回指定日期内每小时被动回复消息的分布数据。
     * </p>
     * <p>
     * 注意：仅支持查询2014年12月1日之后的数据，最大时间跨度为1天
     * </p>
     *
     * @param accessToken accessToken
     * @param weChatGetInterfaceSummaryHourReq 请求参数
     * @return 被动回复分布数据响应
     * @throws IOException IO异常
     * @throws NoSuchAlgorithmException 算法异常
     * @throws KeyManagementException 密钥管理异常
     * @throws InstantiationException 实例化异常
     * @throws IllegalAccessException 非法访问异常
     * @author liugang
     * @since 2026/8/27 8:35
     */
    public static WeChatGetInterfaceSummaryHourResp getInterfaceSummaryHour(String accessToken,
        WeChatGetInterfaceSummaryHourReq weChatGetInterfaceSummaryHourReq) throws IOException, NoSuchAlgorithmException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/datacube/getinterfacesummaryhour?access_token=" + accessToken;
        String postValue = ChinkFastJson2Utils.toJsonString(weChatGetInterfaceSummaryHourReq);
        return ChinkWeChatSendRequestUtils.sendPostRequest(WeChatGetInterfaceSummaryHourResp.class, url, postValue,
            "chinkUtils-datacube-interfacesummaryhour");
    }
}