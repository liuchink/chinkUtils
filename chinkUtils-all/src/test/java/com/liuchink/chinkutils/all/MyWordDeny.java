package com.liuchink.chinkutils.all;

import com.github.houbb.sensitive.word.api.IWordDeny;
import com.google.common.collect.Lists;

import java.util.List;

/**
 * @author liuchink
 * @since 2024/01/08 15:57
 */
public class MyWordDeny implements IWordDeny {
    @Override
    public List<String> deny() {
        List<String> list = Lists.newArrayList();
        list.add("刘钢");
        return list;
    }
}
