package com.liuchink.chinkutils.string;

import cn.hutool.core.text.CharSequenceUtil;
import com.google.common.collect.Maps;
import lombok.extern.slf4j.Slf4j;
import net.sourceforge.pinyin4j.PinyinHelper;
import net.sourceforge.pinyin4j.format.HanyuPinyinCaseType;
import net.sourceforge.pinyin4j.format.HanyuPinyinOutputFormat;
import net.sourceforge.pinyin4j.format.HanyuPinyinToneType;
import net.sourceforge.pinyin4j.format.exception.BadHanyuPinyinOutputFormatCombination;
import org.apache.commons.lang3.StringUtils;

import java.util.List;
import java.util.Map;

/**
 * 拼音工具包
 *
 * @author liuchink
 * @since 2019/4/17 11:37
 */
@Slf4j
public class ChinkPinYinUtils {
    private static final Map<String, List<String>> PINYIN_DICTIONARY = Maps.newHashMap();

    private ChinkPinYinUtils() {}

    /**
     * 获取汉字串拼音首字母，英文字符不变
     *
     * @param chinese chinese
     * @throws BadHanyuPinyinOutputFormatCombination BadHanyuPinyinOutputFormatCombination
     * @return java.lang.String
     * @author liuchink
     * @since 2019/4/24 15:10
     */
    public static String toPinyin(String chinese) throws BadHanyuPinyinOutputFormatCombination {
        return toPinyin(chinese, true);
    }

    /**
     * 获取汉字串拼音首字母，英文字符不变
     *
     * @param chinese chinese
     * @param onlyFirst onlyFirst
     * @throws BadHanyuPinyinOutputFormatCombination BadHanyuPinyinOutputFormatCombination
     * @return java.lang.String
     * @author liuchink
     * @since 2019/4/17 12:52
     */
    public static String toPinyin(String chinese, boolean onlyFirst) throws BadHanyuPinyinOutputFormatCombination {
        StringBuilder pinyin = new StringBuilder();
        StringBuilder firstPinYin = new StringBuilder();
        HanyuPinyinOutputFormat defaultFormat = new HanyuPinyinOutputFormat();
        defaultFormat.setCaseType(HanyuPinyinCaseType.LOWERCASE);
        defaultFormat.setToneType(HanyuPinyinToneType.WITHOUT_TONE);
        char[] arr = chinese.toCharArray();
        for (int i = 0; i < arr.length; i++) {
            char ch = arr[i];
            // 非ASCII码
            // 取得当前汉字的所有全拼
            if (ch > 128) {
                try {
                    String[] results = PinyinHelper.toHanyuPinyinStringArray(ch, defaultFormat);
                    // 非中文
                    if (results == null) {
                        return "";
                    } else {
                        int len = results.length;
                        // 不是多音字
                        if (len == 1) {
                            String py = results[0];
                            // 过滤 u:
                            if (py.contains("u:")) {
                                py = py.replace("u:", "v");
                            }
                            pinyin.append(CharSequenceUtil.upperFirst(py));
                            // 非多音字
                            // 有多个音，取第一个
                        } else if (results[0].substring(0, 1).equals(results[1].substring(0, 1))) {
                            pinyin.append(CharSequenceUtil.upperFirst(results[0]));
                            // 多音字
                        } else {
                            int length = chinese.length();
                            boolean flag = false;
                            String s;
                            List<String> keyList;
                            for (String result : results) {
                                String py = result;
                                // 过滤 u:
                                if (py.contains("u:")) {
                                    py = py.replace("u:", "v");
                                }
                                keyList = PINYIN_DICTIONARY.get(py);
                                // 后向匹配2个汉字 大西洋
                                if (i + 3 <= length) {
                                    s = chinese.substring(i, i + 3);
                                    if (keyList != null && (keyList.contains(s))) {
                                        pinyin.append(CharSequenceUtil.upperFirst(py));
                                        flag = true;
                                        break;
                                    }
                                }
                                // 后向匹配 1个汉字 大西
                                if (i + 2 <= length) {
                                    s = chinese.substring(i, i + 2);
                                    if (keyList != null && (keyList.contains(s))) {
                                        pinyin.append(CharSequenceUtil.upperFirst(py));
                                        flag = true;
                                        break;
                                    }
                                }
                                // 前向匹配2个汉字
                                if ((i - 2 >= 0) && (i + 1 <= length)) {
                                    // 龙固大
                                    s = chinese.substring(i - 2, i + 1);
                                    if (keyList != null && (keyList.contains(s))) {
                                        pinyin.append(CharSequenceUtil.upperFirst(py));
                                        flag = true;
                                        break;
                                    }
                                }
                                // 前向匹配1个汉字
                                if ((i - 1 >= 0) && (i + 1 <= length)) {
                                    // 固大
                                    s = chinese.substring(i - 1, i + 1);
                                    if (keyList != null && (keyList.contains(s))) {
                                        pinyin.append(CharSequenceUtil.upperFirst(py));
                                        flag = true;
                                        break;
                                    }
                                }
                                // 前向1个，后向1个
                                if ((i - 1 >= 0) && (i + 2 <= length)) {
                                    // 固大西
                                    s = chinese.substring(i - 1, i + 2);
                                    if (keyList != null && (keyList.contains(s))) {
                                        pinyin.append(CharSequenceUtil.upperFirst(py));
                                        flag = true;
                                        break;
                                    }
                                }
                            }
                            // 都没有找到，匹配默认的 读音 大
                            if (!flag) {
                                s = String.valueOf(ch);
                                for (String result : results) {
                                    String py = result;
                                    // 过滤 u:
                                    if (py.contains("u:")) {
                                        py = py.replace("u:", "v");
                                    }
                                    keyList = PINYIN_DICTIONARY.get(py);
                                    if (keyList != null && (keyList.contains(s))) {
                                        // 拼音首字母
                                        pinyin.append(CharSequenceUtil.upperFirst(py));
                                        break;
                                    }
                                }
                            }
                        }
                    }
                } catch (BadHanyuPinyinOutputFormatCombination e) {
                    log.error("异常信息：{}", e.getMessage(), e);
                    throw new BadHanyuPinyinOutputFormatCombination(e.getMessage());
                }
                if (onlyFirst && StringUtils.isNotBlank(pinyin.toString())) {
                    firstPinYin.append(pinyin.toString(), 0, 1);
                    pinyin.delete(0, pinyin.length());
                }
            } else {
                pinyin.append(arr[i]);
            }

        }
        if (onlyFirst) {
            return firstPinYin.toString();
        }
        return pinyin.toString();
    }

}
