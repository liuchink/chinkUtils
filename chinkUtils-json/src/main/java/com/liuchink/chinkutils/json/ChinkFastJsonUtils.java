package com.liuchink.chinkutils.json;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.serializer.SerializeFilter;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.liuchink.chinkutils.date.ChinkDateFormatUtils;

import lombok.extern.slf4j.Slf4j;

/**
 * JSON工具类
 *
 * @author liugang
 * @since 2020/10/27 16:08
 */
@Deprecated
@Slf4j
public class ChinkFastJsonUtils {

    private ChinkFastJsonUtils() {}

    /**
     * json转字符串
     *
     * @param obj obj
     * @return java.lang.String 字符串
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static String toJsonString(Object obj) {
        JSON.DEFFAULT_DATE_FORMAT = ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS;
        return JSON.toJSONString(obj, SerializerFeature.DisableCircularReferenceDetect,
            SerializerFeature.WriteDateUseDateFormat, SerializerFeature.WriteNullNumberAsZero,
            SerializerFeature.WriteNullListAsEmpty, SerializerFeature.WriteNullStringAsEmpty,
            SerializerFeature.WriteNullBooleanAsFalse, SerializerFeature.WriteMapNullValue,
            SerializerFeature.SortField);
    }

    /**
     * json转字符串
     *
     * @param obj obj
     * @param dateFormat dateFormat
     * @return java.lang.String 字符串
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static String toJsonString(Object obj, String dateFormat) {
        JSON.DEFFAULT_DATE_FORMAT = dateFormat;
        return JSON.toJSONString(obj, SerializerFeature.DisableCircularReferenceDetect,
            SerializerFeature.WriteDateUseDateFormat, SerializerFeature.WriteNullNumberAsZero,
            SerializerFeature.WriteNullListAsEmpty, SerializerFeature.WriteNullStringAsEmpty,
            SerializerFeature.WriteNullBooleanAsFalse, SerializerFeature.WriteMapNullValue,
            SerializerFeature.SortField);
    }

    /**
     * json转字符串
     *
     * @param obj obj
     * @param features features
     * @return java.lang.String 字符串
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static String toJsonString(Object obj, SerializerFeature... features) {
        JSON.DEFFAULT_DATE_FORMAT = ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS;
        return JSON.toJSONString(obj, features);
    }

    /**
     * json转字符串
     *
     * @param obj obj
     * @param dateFormat dateFormat
     * @param features features
     * @return java.lang.String 字符串
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static String toJsonString(Object obj, String dateFormat, SerializerFeature... features) {
        JSON.DEFFAULT_DATE_FORMAT = dateFormat;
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
    public static String toJsonStringByNoNull(Object obj) {
        JSON.DEFFAULT_DATE_FORMAT = ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS;
        return JSON.toJSONString(obj, SerializerFeature.DisableCircularReferenceDetect,
            SerializerFeature.WriteDateUseDateFormat);
    }

    /**
     * json转字符串
     *
     * @param obj obj
     * @param dateFormat dateFormat
     * @return java.lang.String 字符串
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static String toJsonStringByNoNull(Object obj, String dateFormat) {
        JSON.DEFFAULT_DATE_FORMAT = dateFormat;
        return JSON.toJSONString(obj, SerializerFeature.DisableCircularReferenceDetect,
            SerializerFeature.WriteDateUseDateFormat);
    }

    /**
     * json转字符串
     *
     * @param obj obj
     * @param features features
     * @return java.lang.String 字符串
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static String toJsonStringByNoNull(Object obj, SerializerFeature... features) {
        JSON.DEFFAULT_DATE_FORMAT = ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS;
        return JSON.toJSONString(obj, features);
    }

    /**
     * json转字符串
     *
     * @param obj obj
     * @param dateFormat dateFormat
     * @param features features
     * @return java.lang.String 字符串
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static String toJsonStringByNoNull(Object obj, String dateFormat, SerializerFeature... features) {
        JSON.DEFFAULT_DATE_FORMAT = dateFormat;
        return JSON.toJSONString(obj, features);
    }

    /**
     * json转字符串
     *
     * @param obj obj
     * @param serializeFilter serializeFilter
     * @return java.lang.String 字符串
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static String toJsonStringByFilter(Object obj, SerializeFilter serializeFilter) {
        JSON.DEFFAULT_DATE_FORMAT = ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS;
        return JSON.toJSONString(obj, serializeFilter, SerializerFeature.DisableCircularReferenceDetect,
            SerializerFeature.WriteDateUseDateFormat, SerializerFeature.WriteNullNumberAsZero,
            SerializerFeature.WriteNullListAsEmpty, SerializerFeature.WriteNullStringAsEmpty,
            SerializerFeature.WriteNullBooleanAsFalse, SerializerFeature.WriteMapNullValue,
            SerializerFeature.SortField);
    }

    /**
     * json转字符串
     *
     * @param obj obj
     * @param serializeFilter serializeFilter
     * @return java.lang.String 字符串
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static String toJsonStringByFilter(Object obj, SerializeFilter serializeFilter,
        SerializerFeature... features) {
        JSON.DEFFAULT_DATE_FORMAT = ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS;
        return JSON.toJSONString(obj, serializeFilter, features);
    }

    /**
     * json转字符串
     *
     * @param obj obj
     * @param dateFormat dateFormat
     * @param serializeFilter serializeFilter
     * @return java.lang.String 字符串
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static String toJsonStringByFilter(Object obj, String dateFormat, SerializeFilter serializeFilter,
        SerializerFeature... features) {
        JSON.DEFFAULT_DATE_FORMAT = dateFormat;
        return JSON.toJSONString(obj, serializeFilter, features);
    }

    /**
     * json转字符串
     *
     * @param obj obj
     * @param dateFormat dateFormat
     * @param serializeFilter serializeFilter
     * @return java.lang.String 字符串
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static String toJsonStringByFilter(Object obj, String dateFormat, SerializeFilter serializeFilter) {
        JSON.DEFFAULT_DATE_FORMAT = dateFormat;
        return JSON.toJSONString(obj, serializeFilter, SerializerFeature.DisableCircularReferenceDetect,
            SerializerFeature.WriteDateUseDateFormat, SerializerFeature.WriteNullNumberAsZero,
            SerializerFeature.WriteNullListAsEmpty, SerializerFeature.WriteNullStringAsEmpty,
            SerializerFeature.WriteNullBooleanAsFalse, SerializerFeature.WriteMapNullValue,
            SerializerFeature.SortField);
    }

    /**
     * json转字符串
     *
     * @param obj obj
     * @param serializeFilter serializeFilter
     * @return java.lang.String 字符串
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static String toJsonStringByFilterByNoNull(Object obj, SerializeFilter serializeFilter) {
        JSON.DEFFAULT_DATE_FORMAT = ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS;
        return JSON.toJSONString(obj, serializeFilter, SerializerFeature.DisableCircularReferenceDetect,
            SerializerFeature.WriteDateUseDateFormat);
    }

    /**
     * json转字符串
     *
     * @param obj obj
     * @param serializeFilter serializeFilter
     * @return java.lang.String 字符串
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static String toJsonStringByFilterByNoNull(Object obj, SerializeFilter serializeFilter,
        SerializerFeature... features) {
        JSON.DEFFAULT_DATE_FORMAT = ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS;
        return JSON.toJSONString(obj, serializeFilter, features);
    }

    /**
     * json转字符串
     *
     * @param obj obj
     * @param dateFormat dateFormat
     * @param serializeFilter serializeFilter
     * @return java.lang.String 字符串
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static String toJsonStringByFilterByNoNull(Object obj, String dateFormat, SerializeFilter serializeFilter,
        SerializerFeature... features) {
        JSON.DEFFAULT_DATE_FORMAT = dateFormat;
        return JSON.toJSONString(obj, serializeFilter, features);
    }

    /**
     * json转字符串
     *
     * @param obj obj
     * @param dateFormat dateFormat
     * @param serializeFilter serializeFilter
     * @return java.lang.String 字符串
     * @author liugang
     * @since 2020/10/27 16:08
     */
    public static String toJsonStringByFilterByNoNull(Object obj, String dateFormat, SerializeFilter serializeFilter) {
        JSON.DEFFAULT_DATE_FORMAT = dateFormat;
        return JSON.toJSONString(obj, serializeFilter, SerializerFeature.DisableCircularReferenceDetect,
            SerializerFeature.WriteDateUseDateFormat);
    }
}
