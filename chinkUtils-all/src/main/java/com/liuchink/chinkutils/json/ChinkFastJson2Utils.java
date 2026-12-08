package com.liuchink.chinkutils.json;

import cn.hutool.core.util.ArrayUtil;
import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONFactory;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.filter.Filter;

/**
 * JSON 工具类
 *
 * @author liuchink
 */
public class ChinkFastJson2Utils {
    private ChinkFastJson2Utils() {}

    private static final String DATE_FORMAT = "yyyy-MM-dd HH:mm:ss";

    private static final JSONWriter.Feature[] DEFAULT_FEATURES =
        {JSONWriter.Feature.WriteNullBooleanAsFalse, JSONWriter.Feature.WriteNullStringAsEmpty,
            JSONWriter.Feature.WriteNullListAsEmpty, JSONWriter.Feature.WriteMapNullValue,
            JSONWriter.Feature.WriteLongAsString, JSONWriter.Feature.WriteNullNumberAsZero};

    private static final JSONWriter.Feature[] EMPTY_FEATURES = new JSONWriter.Feature[0];

    public static String toJsonString(Object obj) {
        return JSON.toJSONString(obj, DATE_FORMAT, DEFAULT_FEATURES);
    }

    public static String toJsonString(Object obj, boolean append, JSONWriter.Feature... features) {
        return JSON.toJSONString(obj, DATE_FORMAT, resolveFeatures(append, features));
    }

    public static String toJsonString(Object obj, String dateFormat, boolean append, JSONWriter.Feature... features) {
        return JSON.toJSONString(obj, dateFormat, resolveFeatures(append, features));
    }

    public static String toJsonStringByNoNull(Object obj) {
        return JSON.toJSONString(obj, DATE_FORMAT, EMPTY_FEATURES);
    }

    public static String toJsonStringByNoNull(Object obj, String dateFormat) {
        return JSON.toJSONString(obj, dateFormat, EMPTY_FEATURES);
    }

    public static String toJsonStringByFilter(Object obj, Filter filter) {
        return toJsonStringByFilter(obj, DATE_FORMAT, filter, true, EMPTY_FEATURES);
    }

    public static String toJsonStringByFilter(Object obj, Filter filter, boolean append,
        JSONWriter.Feature... features) {
        return toJsonStringByFilter(obj, DATE_FORMAT, filter, append, features);
    }

    public static String toJsonStringByFilter(Object obj, String dateFormat, Filter filter, boolean append,
        JSONWriter.Feature... features) {
        JSONWriter.Context context = JSONFactory.createWriteContext();
        context.setDateFormat(dateFormat);
        context.config(resolveFeatures(append, features));
        context.configFilter(filter);
        try (JSONWriter writer = JSONWriter.of(context)) {
            writer.writeAny(obj);
            return writer.toString();
        }
    }

    public static String toJsonStringByFilterByNoNull(Object obj, Filter filter) {
        return toJsonStringByFilterByNoNull(obj, DATE_FORMAT, filter);
    }

    public static String toJsonStringByFilterByNoNull(Object obj, String dateFormat, Filter filter) {
        JSONWriter.Context context = JSONFactory.createWriteContext();
        context.setDateFormat(dateFormat);
        context.configFilter(filter);
        try (JSONWriter writer = JSONWriter.of(context)) {
            writer.writeAny(obj);
            return writer.toString();
        }
    }

    private static JSONWriter.Feature[] resolveFeatures(boolean append, JSONWriter.Feature[] features) {
        return append ? mergeFeatures(features) : sanitize(features);
    }

    private static JSONWriter.Feature[] mergeFeatures(JSONWriter.Feature[] features) {
        JSONWriter.Feature[] cleaned = sanitize(features);
        if (cleaned.length == 0) {
            return DEFAULT_FEATURES;
        }
        return ArrayUtil.addAll(DEFAULT_FEATURES, cleaned);
    }

    private static JSONWriter.Feature[] sanitize(JSONWriter.Feature[] features) {
        if (features == null || features.length == 0) {
            return EMPTY_FEATURES;
        }
        int nullCount = 0;
        for (JSONWriter.Feature feature : features) {
            if (feature == null) {
                nullCount++;
            }
        }
        if (nullCount == 0) {
            return features;
        }
        JSONWriter.Feature[] result = new JSONWriter.Feature[features.length - nullCount];
        int index = 0;
        for (JSONWriter.Feature feature : features) {
            if (feature != null) {
                result[index++] = feature;
            }
        }
        return result;
    }
}