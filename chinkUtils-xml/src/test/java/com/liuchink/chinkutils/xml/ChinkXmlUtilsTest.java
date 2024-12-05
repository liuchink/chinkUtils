package com.liuchink.chinkutils.xml;

import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.xml.sax.SAXException;

import javax.xml.parsers.ParserConfigurationException;
import java.io.IOException;
import java.util.Map;

import static org.junit.Assert.*;

/**
 * @author liugang
 * @since 2024/12/5 15:44
 */
@Slf4j
public class ChinkXmlUtilsTest {

    @Test
    public void simpleXmlToMap() throws ParserConfigurationException, IOException, SAXException {
        String xml = "<Root>\n" +
                "<SttlCntNb>2</SttlCntNb>\n" +
                "<DebitCntAmt>CNY0.00</DebitCntAmt>\n" +
                "<CreditCntAmt>CNY4700.00</CreditCntAmt>\n" +
                "<SttlList>\n" +
                "<SttlInf>\n" +
                "<SttlReptFlg>2018052500170139</SttlReptFlg>\n" +
                "<SttlDCFlg>2</SttlDCFlg>\n" +
                "<SttlAmt>CNY100.00</SttlAmt>\n" +
                "<BatchList>\n" +
                "<BatchInf>\n" +
                "<BatchId>B201805230015</BatchId>\n" +
                "<BatchDCFlg>2</BatchDCFlg>\n" +
                "<BatchNetAmt>CNY100.00</BatchNetAmt>\n" +
                "<SubItemList>\n" +
                "<SubItemInf>0113|C3228644000018|04|CNY0.00|0|CNY5.00|1|</SubItemInf>\n" +
                "<SubItemInf>0120|C3228640000020|05|CNY50.00|1|CNY0.00|0|</SubItemInf>\n" +
                "<SubItemInf>0114|C3228640000029|07|CNY0.00|0|CNY5.00|1|</SubItemInf>\n" +
                "<SubItemInf>0115|C3228640000019|06|CNY0.00|0|CNY5.00|1|</SubItemInf>\n" +
                "<SubItemInf>0111|C3228640000016|03|CNY0.00|0|CNY10.00|1|</SubItemInf>\n" +
                "<SubItemInf>0110|C3228644000016|01|CNY0.00|0|CNY110.00|1|</SubItemInf>\n" +
                "<SubItemInf>0112|C3228644000017|99|CNY0.00|0|CNY5.00|1|</SubItemInf>\n" +
                "<SubItemInf>0110|C3228644000016|02|CNY0.00|0|CNY10.00|1|</SubItemInf>\n" +
                "</SubItemList>\n" +
                "</BatchInf>\n" +
                "</BatchList>\n" +
                "</SttlInf>\n" +
                "<SttlInf>\n" +
                "<SttlReptFlg>2018052500170138</SttlReptFlg>\n" +
                "<SttlDCFlg>2</SttlDCFlg>\n" +
                "<SttlAmt>CNY4600.00</SttlAmt>\n" +
                "<BatchList>\n" +
                "<BatchInf>\n" +
                "<BatchId>B201805240001</BatchId>\n" +
                "<BatchDCFlg>2</BatchDCFlg>\n" +
                "<BatchNetAmt>CNY400.00</BatchNetAmt>\n" +
                "<SubItemList>\n" +
                "<SubItemInf>0126|C1010511003703|00|CNY0.00|4|CNY0.00|0|</SubItemInf>\n" +
                "<SubItemInf>0125|C1010211000012|01|CNY0.00|8|CNY0.00|0|</SubItemInf>\n" +
                "<SubItemInf>0126|C1010211000012|01|CNY0.00|8|CNY0.00|0|</SubItemInf>\n" +
                "<SubItemInf>0124|C1010211000012|01|CNY0.00|8|CNY0.00|0|</SubItemInf>\n" +
                "<SubItemInf>0123|C1010211000012|01|CNY0.00|4|CNY0.00|0|</SubItemInf>\n" +
                "<SubItemInf>0110|C1010211000012|01|CNY0.00|0|CNY400.00|2|</SubItemInf>\n" +
                "</SubItemList>\n" +
                "</BatchInf>\n" +
                "<BatchInf>\n" +
                "<BatchId>B201805240002</BatchId>\n" +
                "<BatchDCFlg>2</BatchDCFlg>\n" +
                "<BatchNetAmt>CNY400.00</BatchNetAmt>\n" +
                "<SubItemList>\n" +
                "<SubItemInf>0125|C1010211000012|00|CNY400.00|4|CNY0.00|0|</SubItemInf>\n" +
                "<SubItemInf>0110|C1010211000012|00|CNY0.00|0|CNY800.00|2|</SubItemInf>\n" +
                "</SubItemList>\n" +
                "</BatchInf>\n" +
                "<BatchInf>\n" +
                "<BatchId>B201805240003</BatchId>\n" +
                "<BatchDCFlg>1</BatchDCFlg>\n" +
                "<BatchNetAmt>CNY0.00</BatchNetAmt>\n" +
                "<SubItemList>\n" +
                "<SubItemInf>0120|C1010211000012|00|CNY0.00|4|CNY0.00|0|</SubItemInf>\n" +
                "</SubItemList>\n" +
                "</BatchInf>\n" +
                "<BatchInf>\n" +
                "<BatchId>B201805240004</BatchId>\n" +
                "<BatchDCFlg>2</BatchDCFlg>\n" +
                "<BatchNetAmt>CNY1200.00</BatchNetAmt>\n" +
                "<SubItemList>\n" +
                "<SubItemInf>0112|C1010211000012|01|CNY0.00|0|CNY1200.00|2|</SubItemInf>\n" +
                "</SubItemList>\n" +
                "</BatchInf>\n" +
                "<BatchInf>\n" +
                "<BatchId>B201805240005</BatchId>\n" +
                "<BatchDCFlg>2</BatchDCFlg>\n" +
                "<BatchNetAmt>CNY400.00</BatchNetAmt>\n" +
                "<SubItemList>\n" +
                "<SubItemInf>0113|C1010211000012|00|CNY0.00|0|CNY400.00|4|</SubItemInf>\n" +
                "</SubItemList>\n" +
                "</BatchInf>\n" +
                "<BatchInf>\n" +
                "<BatchId>B201805240006</BatchId>\n" +
                "<BatchDCFlg>2</BatchDCFlg>\n" +
                "<BatchNetAmt>CNY400.00</BatchNetAmt>\n" +
                "<SubItemList>\n" +
                "<SubItemInf>0114|C1010211000012|00|CNY0.00|0|CNY400.00|4|</SubItemInf>\n" +
                "</SubItemList>\n" +
                "</BatchInf>\n" +
                "<BatchInf>\n" +
                "<BatchId>B201805240007</BatchId>\n" +
                "<BatchDCFlg>2</BatchDCFlg>\n" +
                "<BatchNetAmt>CNY200.00</BatchNetAmt>\n" +
                "<SubItemList>\n" +
                "<SubItemInf>0115|C1010211000012|01|CNY0.00|0|CNY200.00|2|</SubItemInf>\n" +
                "</SubItemList>\n" +
                "</BatchInf>\n" +
                "<BatchInf>\n" +
                "<BatchId>B201805240008</BatchId>\n" +
                "<BatchDCFlg>2</BatchDCFlg>\n" +
                "<BatchNetAmt>CNY600.00</BatchNetAmt>\n" +
                "<SubItemList>\n" +
                "<SubItemInf>0115|C1010211000012|01|CNY0.00|0|CNY600.00|2|</SubItemInf>\n" +
                "</SubItemList>\n" +
                "</BatchInf>\n" +
                "<BatchInf>\n" +
                "<BatchId>B201805240009</BatchId>\n" +
                "<BatchDCFlg>2</BatchDCFlg>\n" +
                "<BatchNetAmt>CNY400.00</BatchNetAmt>\n" +
                "<SubItemList>\n" +
                "<SubItemInf>0110|C1010511003703|00|CNY0.00|0|CNY400.00|2|</SubItemInf>\n" +
                "</SubItemList>\n" +
                "</BatchInf>\n" +
                "<BatchInf>\n" +
                "<BatchId>B201805240010</BatchId>\n" +
                "<BatchDCFlg>2</BatchDCFlg>\n" +
                "<BatchNetAmt>CNY1200.00</BatchNetAmt>\n" +
                "<SubItemList>\n" +
                "<SubItemInf>0111|C1010211000012|01|CNY0.00|0|CNY1200.00|4|</SubItemInf>\n" +
                "</SubItemList>\n" +
                "</BatchInf>\n" +
                "<BatchInf>\n" +
                "<BatchId>B201805240012</BatchId>\n" +
                "<BatchDCFlg>1</BatchDCFlg>\n" +
                "<BatchNetAmt>CNY1200.00</BatchNetAmt>\n" +
                "<SubItemList>\n" +
                "<SubItemInf>0116|C1010511003703|00|CNY1200.00|4|CNY0.00|0|</SubItemInf>\n" +
                "</SubItemList>\n" +
                "</BatchInf>\n" +
                "</BatchList>\n" +
                "</SttlInf>\n" +
                "</SttlList>\n" +
                "</Root>";
        final Map<String, String> map = ChinkXmlUtils.simpleXmlToMap(xml);
        log.info("{}", map);
    }

    @Test
    public void testSimpleXmlToMap() {}

    @Test
    public void simpleMapToXml() {}

    @Test
    public void beanToXml() {}

    @Test
    public void testBeanToXml() {}

    @Test
    public void xmlToBean() {}

    @Test
    public void testXmlToBean() {}
}