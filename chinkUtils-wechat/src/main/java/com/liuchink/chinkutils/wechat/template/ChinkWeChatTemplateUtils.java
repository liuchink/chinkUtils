package com.liuchink.chinkutils.wechat.template;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.google.common.collect.Maps;
import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.liuchink.chinkutils.wechat.common.ChinkWeChatSendRequestUtils;
import com.liuchink.chinkutils.wechat.common.bean.ErrorInfo;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;
import com.liuchink.chinkutils.wechat.template.bean.send.KeyWord;
import com.liuchink.chinkutils.wechat.template.bean.send.Template;
import com.liuchink.chinkutils.wechat.template.result.SendTemplateResp;
import com.liuchink.chinkutils.wechat.template.result.TemplateIdResp;
import com.liuchink.chinkutils.wechat.template.result.TemplateListResp;

import lombok.extern.slf4j.Slf4j;

/**
 * 微信模板消息类
 *
 * @author liugang
 * @since 2020/12/28 9:43 2017/12/3 10:22
 */
@Slf4j
public final class ChinkWeChatTemplateUtils {

    private ChinkWeChatTemplateUtils() {

    }

    /**
     * 获得模板ID
     *
     * @param accessToken accessToken
     * @param templateIdShort templateIdShort
     * @return com.liuchink.chinkutils.wechat.error.bean.ErrorInfo
     * @author liugang
     * @since 2020/12/28 9:43
     */
    public static TemplateIdResp getTemplateId(String accessToken, String templateIdShort)
        throws NoSuchAlgorithmException, IOException, KeyManagementException, InstantiationException,
        IllegalAccessException {
        Map<String, Object> map = Maps.newHashMap();
        String url = "https://api.weixin.qq.com/cgi-bin/template/api_add_template?access_token=" + accessToken;
        map.put("template_id_short", templateIdShort);
        String postValue = ChinkFastJson2Utils.toJsonString(map);
        return ChinkWeChatSendRequestUtils.sendPostRequest(TemplateIdResp.class, url, postValue,
            "chinkUtils-wechat-template-getTemplateId");
    }

    /**
     * 获取模板列表
     *
     * @param accessToken accessToken
     * @return com.liuchink.chinkutils.wechat.template.result.TemplateIdResult
     * @author liugang
     * @since 2020/12/28 9:43
     */
    public static TemplateListResp getTemplateList(String accessToken) throws NoSuchAlgorithmException, IOException,
        KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/template/get_all_private_template?access_token=" + accessToken;
        return ChinkWeChatSendRequestUtils.sendGetRequest(TemplateListResp.class, url,
            "chinkUtils-wechat-template-getTemplateList");
    }

    /**
     * 删除模板
     *
     * @param accessToken accessToken
     * @return com.liuchink.chinkutils.wechat.template.result.TemplateIdResult
     * @author liugang
     * @since 2020/12/28 9:43
     */
    public static ErrorInfo deleteTemplate(String accessToken, String templateId) throws NoSuchAlgorithmException,
        IOException, KeyManagementException, InstantiationException, IllegalAccessException {
        String url = "https://api.weixin.qq.com/cgi-bin/template/del_private_template?access_token=" + accessToken;
        Map<String, String> map = Maps.newHashMap();
        map.put("template_id", templateId);
        String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(map);
        return ChinkWeChatSendRequestUtils
            .sendPostRequest(WeChatCommonResp.class, url, postValue, "chinkUtils-wechat-template-deleteTemplate")
            .getErrorInfo();
    }

    /**
     * 发送模板消息
     *
     * @param accessToken accessToken
     * @param template template
     * @return com.liuchink.chinkutils.wechat.template.result.SendTemplateResult
     * @author liugang
     * @since 2020/12/28 9:43
     */
    public static SendTemplateResp sendTemplate(String accessToken, Template template) throws IOException,
        NoSuchAlgorithmException, KeyManagementException, InstantiationException, IllegalAccessException {
        Map<String, Object> map = Maps.newHashMap();
        String url = "https://api.weixin.qq.com/cgi-bin/message/template/send?access_token=" + accessToken;
        map.put("touser", template.getOpenId());
        map.put("template_id", template.getTemplateId());
        map.put("url", template.getUrl());
        if (template.getMiniProgram() != null) {
            Map<String, String> miniProgramMap = new HashMap<>(32);
            miniProgramMap.put("appid", template.getMiniProgram().getAppId());
            miniProgramMap.put("pagepath", template.getMiniProgram().getPagePath());
            map.put("miniprogram", miniProgramMap);
        }
        Map<String, Object> mapDate = Maps.newHashMap();
        mapDate.put("first", template.getTemplateContent().getFirst());
        List<KeyWord> listKeyWord = template.getTemplateContent().getListKeyWord();
        for (KeyWord aListKeyWord : listKeyWord) {
            mapDate.put(aListKeyWord.getName(), aListKeyWord);
        }
        mapDate.put("remark", template.getTemplateContent().getRemark());
        map.put("data", mapDate);
        String postValue = ChinkFastJson2Utils.toJsonStringByNoNull(map);
        return ChinkWeChatSendRequestUtils.sendPostRequest(SendTemplateResp.class, url, postValue,
            "chinkUtils-wechat-template-sendTemplate");
    }

}
