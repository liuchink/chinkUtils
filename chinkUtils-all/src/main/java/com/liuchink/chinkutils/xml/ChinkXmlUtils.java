package com.liuchink.chinkutils.xml;


import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.core.util.QuickWriter;
import com.thoughtworks.xstream.io.HierarchicalStreamWriter;
import com.thoughtworks.xstream.io.naming.NoNameCoder;
import com.thoughtworks.xstream.io.xml.DomDriver;
import com.thoughtworks.xstream.io.xml.PrettyPrintWriter;
import com.thoughtworks.xstream.io.xml.XppDriver;
import com.thoughtworks.xstream.mapper.MapperWrapper;
import com.thoughtworks.xstream.security.AnyTypePermission;
import org.apache.commons.lang3.StringUtils;
import org.dom4j.Document;
import org.dom4j.DocumentException;
import org.dom4j.Element;
import org.dom4j.io.SAXReader;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import javax.xml.XMLConstants;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.TreeMap;

/**
 * xml工具类
 *
 * @author liuchink
 * @since 2019/7/11 15:36
 */
public class ChinkXmlUtils {
    private ChinkXmlUtils() {

    }

    /**
     * Xml转Map
     *
     * @param xml xml
     * @return 转换后的map
     * @throws ParserConfigurationException ParserConfigurationException
     * @throws IOException IOException
     * @throws SAXException SAXException
     */

    public static Map<String, String> simpleXmlToMap(String xml)
            throws ParserConfigurationException, IOException, SAXException {
        Map<String, String> data = new TreeMap<>();
        DocumentBuilderFactory documentBuilderFactory = DocumentBuilderFactory.newInstance();
        documentBuilderFactory.setFeature("http://xml.org/sax/features/external-general-entities", false);
        documentBuilderFactory.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
        documentBuilderFactory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
        documentBuilderFactory.setFeature(XMLConstants.FEATURE_SECURE_PROCESSING, true);
        DocumentBuilder documentBuilder = documentBuilderFactory.newDocumentBuilder();
        InputStream stream = new ByteArrayInputStream(xml.getBytes(StandardCharsets.UTF_8));
        org.w3c.dom.Document doc = documentBuilder.parse(stream);
        doc.getDocumentElement().normalize();
        NodeList nodeList = doc.getDocumentElement().getChildNodes();
        for (int idx = 0; idx < nodeList.getLength(); ++idx) {
            Node node = nodeList.item(idx);
            if (node.getNodeType() == Node.ELEMENT_NODE) {
                org.w3c.dom.Element element = (org.w3c.dom.Element)node;
                data.put(element.getNodeName(), element.getTextContent());
            }
        }
        stream.close();
        return data;
    }

    /**
     * Xml转Map
     *
     * @param xml xml
     * @return 转换后的map
     * @throws DocumentException DocumentException
     * @throws IOException IOException
     */

    public static Map<String, String> simpleXmlToMap(InputStream xml) throws IOException, DocumentException, SAXException {
        Map<String, String> params = new TreeMap<>();
        SAXReader reader = new SAXReader();
        // XXE 防护：禁用外部实体与 DTD 声明
        reader.setFeature("http://xml.org/sax/features/external-general-entities", false);
        reader.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
        reader.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
        reader.setFeature(XMLConstants.FEATURE_SECURE_PROCESSING, true);
        Document doc = reader.read(xml);
        Element root = doc.getRootElement();
        // dom4j 2.x 的 elements() 返回 List<Element>，遍历无 unchecked 警告
        for (Element e : root.elements()) {
            params.put(e.getName(), e.getTextTrim());
        }
        return params;
    }

    /**
     * Map转换Xml
     *
     * @param map map
     * @return java.lang.String
     */

    public static String simpleMapToXml(Map<String, String> map) {
        StringBuilder builder = new StringBuilder();
        builder.append("<?xml version='1.0' encoding='UTF-8'?>");
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (StringUtils.isNotBlank(entry.getValue())) {
                builder.append("<").append(entry.getKey()).append(">").append("<![CDATA[").append(entry.getValue())
                        .append("]]>").append("</").append(entry.getKey()).append(">");
            }
        }
        builder.append("</xml>");
        return builder.toString();
    }

    /**
     * 对象转xml
     *
     * @param toXmlBean toXmlBean
     * @param father father
     * @return java.lang.String
     */
    public static String beanToXml(String father, Object toXmlBean) {
        XStream xStream = new XStream(new XppDriver(new NoNameCoder()) {
            @Override
            public HierarchicalStreamWriter createWriter(Writer out) {
                return new PrettyPrintWriter(out) {
                    @Override
                    public String encodeNode(String name) {
                        return name;
                    }

                    @Override
                    protected void writeText(QuickWriter writer, String text) {
                        writer.write("<![CDATA[");
                        writer.write(text);
                        writer.write("]]>");
                    }
                };
            }
        });
        // xStream.processAnnotations(new Class[] { toXmlBean.getClass() });
        xStream.autodetectAnnotations(true);
        if (StringUtils.isNotBlank(father)) {
            xStream.alias(father, toXmlBean.getClass());
        }
        return xStream.toXML(toXmlBean);
    }

    /**
     * 对象转xml
     *
     * @param toXmlBean toXmlBean
     * @return java.lang.String
     */
    public static String beanToXml(Object toXmlBean) {
        return beanToXml("xml", toXmlBean);
    }

    /**
     * 对象转xml
     *
     * @param xml xml
     * @param <T> clazz
     * @return T
     */
    public static <T> T xmlToBean(String xml, Class<T> clazz) {
        return xmlToBean("xml", xml, clazz);
    }

    /**
     * 对象转xml
     *
     * @param xml xml
     * @param <T> clazz
     * @return T
     */
    public static <T> T xmlToBean(String father, String xml, Class<T> clazz) {
        XStream xStream = new XStream(new DomDriver("UTF-8")) {
            /**
             * 忽略xml中多余字段
             */
            @Override
            protected MapperWrapper wrapMapper(MapperWrapper next) {
                return new MapperWrapper(next) {
                    @Override
                    public boolean shouldSerializeMember(Class definedIn, String fieldName) {
                        if (definedIn == Object.class) {
                            return false;
                        }
                        return super.shouldSerializeMember(definedIn, fieldName);
                    }
                };
            }
        };

        // 设置默认的安全校验
        // XStream.setupDefaultSecurity(xStream);
        // 使用本地的类加载器
        xStream.setClassLoader(ChinkXmlUtils.class.getClassLoader());
        // 允许所有的类进行转换
        xStream.addPermission(AnyTypePermission.ANY);
        xStream.processAnnotations(clazz);
        xStream.alias(father, clazz);
        Object object = xStream.fromXML(xml);
        return clazz.cast(object);
    }
}