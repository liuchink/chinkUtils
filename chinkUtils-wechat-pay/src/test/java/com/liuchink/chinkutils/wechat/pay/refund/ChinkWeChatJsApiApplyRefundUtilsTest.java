package com.liuchink.chinkutils.wechat.pay.refund;

import com.liuchink.chinkutils.wechat.pay.refund.bean.WeChatApplyRefund;
import lombok.extern.slf4j.Slf4j;
import org.dom4j.DocumentException;
import org.junit.Test;
import org.xml.sax.SAXException;

import javax.xml.parsers.ParserConfigurationException;
import java.io.IOException;
import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;

import static org.junit.Assert.*;

/**
 * @author liugang
 * @since 2024/11/22 11:09
 */
@Slf4j
public class ChinkWeChatJsApiApplyRefundUtilsTest {

    @Test
    public void applyRefund() {
        WeChatApplyRefund weChatApplyRefund = new WeChatApplyRefund();
        String credentialPath = "E:\\我的文件夹\\工作资料\\卓创科技\\西克\\041 商户\\apiclient_cert.p12";
        String key = "a851e2fbb301d779e2f3422b6fef82b2";
        String mchId = "1566128041";
        try {
            ChinkWeChatJsApiApplyRefundUtils.applyRefund(weChatApplyRefund, credentialPath, key, mchId);
        } catch (ParserConfigurationException | SAXException | IOException | UnrecoverableKeyException
            | CertificateException | NoSuchAlgorithmException | KeyStoreException | KeyManagementException
            | DocumentException e) {
            log.error(e.getMessage());
        }
    }
}