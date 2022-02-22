package com.liuchink.chinkutils.system;

import org.junit.Test;

import static org.junit.Assert.*;

/**
 * @author liugang
 * @since 2022/2/22 17:12
 */
public class ChinkSystemTypeUtilsTest {

    @Test
    public void isLinux() {
        System.out.println(ChinkSystemTypeUtils.isLinux());
    }

    @Test
    public void isMac() {
    }

    @Test
    public void isMacX() {
    }

    @Test
    public void isWindows() {
        System.out.println(ChinkSystemTypeUtils.isWindows());
    }

    @Test
    public void isOs2() {
    }

    @Test
    public void isSolaris() {
    }

    @Test
    public void isSunOs() {
    }

    @Test
    public void isMpeiX() {
    }

    @Test
    public void isHpUx() {
    }

    @Test
    public void isAix() {
    }

    @Test
    public void isOs390() {
    }

    @Test
    public void isFreeBsd() {
    }

    @Test
    public void isIrix() {
    }

    @Test
    public void isDigitalUnix() {
    }

    @Test
    public void isNetWare() {
    }

    @Test
    public void isOsf1() {
    }

    @Test
    public void isOpenVms() {
    }

    @Test
    public void getOsName() {
        System.out.println(ChinkSystemTypeUtils.getOsName());
    }
}