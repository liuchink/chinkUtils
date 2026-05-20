package com.liuchink.chinkutils.json;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.filter.Filter;

import lombok.extern.slf4j.Slf4j;

/**
 * JSON工具类
 *
 * @author liugang
 * @since 2020/10/27 16:08
 */
@Slf4j
public class ChinkFastJson2Utils {

    private ChinkFastJson2Utils() {}

    /**
     * json转字符串
     *
     * @param obj obj
     * @return java.lang.String 字符串
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static String toJsonString(Object obj, JSONWriter.Feature... features) {
        return JSON.toJSONString(obj, features);
    }

    /**
     * json转字符串
     *
     * @param obj obj
     * @return java.lang.String 字符串
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static String toJsonString(Object obj) {
        return JSON.toJSONString(obj, JSONWriter.Feature.WriteNullBooleanAsFalse,
            JSONWriter.Feature.WriteNullStringAsEmpty, JSONWriter.Feature.WriteNullListAsEmpty,
            JSONWriter.Feature.WriteMapNullValue, JSONWriter.Feature.WriteLongAsString,
            JSONWriter.Feature.WriteNullNumberAsZero);
    }

    /**
     * json转字符串
     *
     * @param obj obj
     * @return java.lang.String 字符串
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static String toJsonStringByNoNull(Object obj) {
        return JSON.toJSONString(obj);
    }

    /**
     * json转字符串
     *
     * @param obj obj
     * @param filter filter
     * @param features features
     * @return java.lang.String 字符串
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static String toJsonStringByFilter(Object obj, Filter filter, JSONWriter.Feature... features) {
        return JSON.toJSONString(obj, filter, features);
    }

    /**
     * json转字符串
     *
     * @param obj obj
     * @param filter filter
     * @return java.lang.String 字符串
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static String toJsonStringByFilter(Object obj, Filter filter) {
        return JSON.toJSONString(obj, filter, JSONWriter.Feature.WriteNullBooleanAsFalse,
            JSONWriter.Feature.WriteNullStringAsEmpty, JSONWriter.Feature.WriteNullListAsEmpty,
            JSONWriter.Feature.WriteMapNullValue, JSONWriter.Feature.WriteLongAsString,
            JSONWriter.Feature.WriteNullNumberAsZero);
    }

    /**
     * json转字符串
     *
     * @param obj obj
     * @param filter filter
     * @return java.lang.String 字符串
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static String toJsonStringByFilterByNoNull(Object obj, Filter filter) {
        return JSON.toJSONString(obj, filter);
    }
}
