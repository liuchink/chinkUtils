package com.liuchink.chinkutils.json;

import cn.hutool.core.util.ArrayUtil;
import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONFactory;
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

    /** 日期格式（不含毫秒） */
    private static final String DATE_PATTERN = "yyyy-MM-dd HH:mm:ss";

    private static final JSONWriter.Feature[] DEFAULT_FEATURES =
        {JSONWriter.Feature.WriteNullBooleanAsFalse, JSONWriter.Feature.WriteNullStringAsEmpty,
            JSONWriter.Feature.WriteNullListAsEmpty, JSONWriter.Feature.WriteMapNullValue,
            JSONWriter.Feature.WriteLongAsString, JSONWriter.Feature.WriteNullNumberAsZero};

    /**
     * json转字符串
     *
     * @param obj obj
     * @return java.lang.String 字符串
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static String toJsonString(Object obj, JSONWriter.Feature... features) {
        return JSON.toJSONString(obj, DATE_PATTERN, ArrayUtil.addAll(DEFAULT_FEATURES, features));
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
        return JSON.toJSONString(obj, DATE_PATTERN, DEFAULT_FEATURES);
    }

    /**
     * json转字符串 (无默认配置)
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
     * json转字符串 (带过滤器)
     *
     * @param obj obj
     * @param filter filter
     * @param features features
     * @return java.lang.String 字符串
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static String toJsonStringByFilter(Object obj, Filter filter, JSONWriter.Feature... features) {
        JSONWriter.Context context = JSONFactory.createWriteContext();
        context.setDateFormat(DATE_PATTERN);
        context.config(ArrayUtil.addAll(DEFAULT_FEATURES, features));
        context.configFilter(filter);
        try (JSONWriter writer = JSONWriter.of(context)) {
            writer.writeAny(obj);
            return writer.toString();
        }
    }

    /**
     * json转字符串 (带过滤器)
     *
     * @param obj obj
     * @param filter filter
     * @return java.lang.String 字符串
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static String toJsonStringByFilter(Object obj, Filter filter) {
        JSONWriter.Context context = JSONFactory.createWriteContext();
        context.setDateFormat(DATE_PATTERN);
        context.config(DEFAULT_FEATURES);
        context.configFilter(filter);
        try (JSONWriter writer = JSONWriter.of(context)) {
            writer.writeAny(obj);
            return writer.toString();
        }
    }

    /**
     * json转字符串 (带过滤器，无默认配置)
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