package com.liuchink.chinkutils.all;

import com.alibaba.fastjson2.JSON;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

/**
 * @author liugang
 * @since 2022/2/15 13:27
 */
@Slf4j
public class MyTest {
    @Test
    public void test1() {
        List<Menu> menuList = new ArrayList<Menu>();
        /* 插入一些数据 */
        menuList.add(new Menu("GN001D000", "0", "系统管理", "/admin", "Y"));
        menuList.add(new Menu("GN001D100", "GN001D000", "权限管理", "/admin", "Y"));
        menuList.add(new Menu("GN001D110", "GN001D100", "密码修改", "/admin", "Y"));
        menuList.add(new Menu("GN001D120", "GN001D100", "新加用户", "/admin", "Y"));
        menuList.add(new Menu("GN001D200", "GN001D000", "系统监控", "/admin", "Y"));
        menuList.add(new Menu("GN001D210", "GN001D200", "在线用户", "/admin", "Y"));

        // 让我们创建树
        MenuTree menuTree = new MenuTree(menuList);
        menuList = menuTree.builTree();
        // 转为json看看效果
        String jsonOutput = JSON.toJSONString(menuList);
        System.out.println(jsonOutput);
    }

}
