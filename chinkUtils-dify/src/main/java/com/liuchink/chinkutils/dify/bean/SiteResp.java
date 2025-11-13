package com.liuchink.chinkutils.dify.bean;

import com.alibaba.fastjson2.annotation.JSONField;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author wangluo
 * @since 2024/8/2 7:21
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class SiteResp extends DifyBaseResp {
    @JSONField(name = "title")
    private String title;
    @JSONField(name = "chat_color_theme")
    private String chatColorTheme;
    @JSONField(name = "chat_color_theme_inverted")
    private String chatColorThemeInverted;
    @JSONField(name = "icon_type")
    private String iconType;
    @JSONField(name = "icon")
    private String icon;
    @JSONField(name = "icon_background")
    private String iconBackground;
    @JSONField(name = "icon_url")
    private String iconUrl;
    @JSONField(name = "description")
    private String description;
    @JSONField(name = "copyright")
    private String copyright;
    @JSONField(name = "privacy_policy")
    private String privacyPolicy;
    @JSONField(name = "custom_disclaimer")
    private String customDisclaimer;
    @JSONField(name = "default_language")
    private String defaultLanguage;
    @JSONField(name = "show_workflow_steps")
    private String showWorkflowSteps;
    @JSONField(name = "use_icon_as_answer_icon")
    private String useIconAsAnswerIcon;
}
