package com.liuchink.chinkutils.wechat.template;

import com.liuchink.chinkutils.wechat.template.bean.send.*;
import com.liuchink.chinkutils.wechat.template.result.SendTemplateResp;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

/**
 * @author liugang
 * @since 2023/2/8 9:09
 */
@Slf4j
public class ChinkWeChatTemplateUtilsTest {
    public static final String accessToken =
        "65__E0snwE9eArrzCLZa-xqZmtp7UInhMxOXtbbo4xXoIfNotzTs6k4Xzp0htOucoUWYn1KgjhSJENyHaADuGggHjSsDYz5vVZYyg8NIEyhkJd0kehVU9rSvVdOugYNSZjAHACHO";

    @Test
    public void sendTemplate() throws IOException, NoSuchAlgorithmException, KeyManagementException,
        InstantiationException, IllegalAccessException {
        Template template = new Template();
        template.setOpenId("oi2hs5vbsy5xdz-gMQWA9V7DWSI4");
        template.setTemplateId("Iqf1lDPxJ_zEoh90qt5abCudKxr-ZKBg0TgdiKv1sCo");
        template.setUrl("http://www.baidu.com");
        TemplateContent templateContent = new TemplateContent();
        First first = new First();
        first.setValue("您已提交领奖申请");
        templateContent.setFirst(first);
        KeyWord keyWord1 = new KeyWord();
        keyWord1.setName("withdrawMoney");
        keyWord1.setValue("128元");
        KeyWord keyWord2 = new KeyWord();
        keyWord2.setName("withdrawTime");
        keyWord2.setValue("2013-10-10 12:22:22");
        KeyWord keyWord3 = new KeyWord();
        keyWord3.setName("cardInfo");
        keyWord3.setValue("中国工商银行");
        KeyWord keyWord4 = new KeyWord();
        keyWord4.setName("arrivedTime");
        keyWord4.setValue("今天24点前");
        templateContent.getListKeyWord().add(keyWord1);
        templateContent.getListKeyWord().add(keyWord2);
        templateContent.getListKeyWord().add(keyWord3);
        templateContent.getListKeyWord().add(keyWord4);
        Remark remark = new Remark();
        remark.setValue("预计将于 xxxx 到达您的银行卡");
        templateContent.setRemark(remark);
        template.setTemplateContent(templateContent);
        final SendTemplateResp sendTemplateResp = ChinkWeChatTemplateUtils.sendTemplate(accessToken, template);
        log.info("sendTemplateResult->{}", sendTemplateResp);
    }
}