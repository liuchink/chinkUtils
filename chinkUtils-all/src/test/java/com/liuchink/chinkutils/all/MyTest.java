package com.liuchink.chinkutils.all;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SignatureException;
import java.security.spec.InvalidKeySpecException;
import java.util.*;

import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

import cn.hutool.core.lang.Snowflake;
import cn.hutool.core.text.StrFormatter;
import cn.hutool.core.util.RandomUtil;
import cn.hutool.core.util.StrUtil;
import com.liuchink.chinkutils.random.ChinkIdGenerateUtils;
import org.junit.Test;

import com.alibaba.fastjson2.JSON;
import com.google.common.base.Preconditions;
import com.google.common.collect.Lists;
import com.liuchink.chinkutils.date.ChinkDateFormatUtils;
import com.liuchink.chinkutils.date.ChinkDateOperationUtils;
import com.liuchink.chinkutils.date.ChinkDateValueUtils;
import com.liuchink.chinkutils.security.ChinkRsaUtils;

import cn.hutool.core.codec.Base64;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.chinese.SolarTerms;
import cn.hutool.core.text.CharSequenceUtil;
import cn.hutool.core.util.DesensitizedUtil;
import cn.hutool.crypto.Mode;
import cn.hutool.crypto.Padding;
import cn.hutool.crypto.SecureUtil;
import cn.hutool.crypto.symmetric.AES;
import cn.hutool.crypto.symmetric.SM4;
import cn.hutool.crypto.symmetric.SymmetricAlgorithm;
import cn.hutool.crypto.symmetric.SymmetricCrypto;
import lombok.extern.slf4j.Slf4j;
import net.coobird.thumbnailator.Thumbnails;

/**
 * @author liugang
 * @since 2022/2/15 13:27
 */
@Slf4j
public class MyTest {
    @Test
    public void test1() {
        MyClass myClass = null;
        MyClass xx = Preconditions.checkNotNull(myClass, "空了");
        System.out.println(xx.getName());
    }

    @Test
    public void test2() {
        String phone = "18646006388";
        System.out.println(CharSequenceUtil.subPre(phone, 7));
    }

    @Test
    public void test3() {
        System.out.println(str2HexStr("3040"));
    }

    @Test
    public void test4() {
        String s = "NP01";
        System.out.println(s.contains("N"));
        System.out.println(s.contains("np"));
    }

    @Test
    public void test5() {
        MyTestFace myTestFace = new MyTestFace() {
            @Override
            public void add(int x, int y) {
                System.out.println(x + y);
            }
        };
        MyTestFace myTestFace1 = (x, y) -> System.out.println(x + y);
        myTestFace1.add(10, 20);
    }

    @Test
    public void test6() {
        List<MyClass> list1 = Lists.newArrayList();
        List<MyClass> list2 = Lists.newArrayList();
        MyClass myClass1 = new MyClass();
        myClass1.setName("你");
        list1.add(myClass1);
        MyClass myClass2 = new MyClass();
        myClass1.setName("我");
        list1.add(myClass2);
        MyClass myClass3 = new MyClass();
        myClass1.setName("你");
        list2.add(myClass3);
        MyClass myClass4 = new MyClass();
        myClass1.setName("他");
        list2.add(myClass4);
        Collection<MyClass> intersection = CollUtil.intersection(list1, list2);
        log.info("intersection:{}", intersection);
    }

    @Test
    public void test7() {
        String phone = "18646006388";
        String card = "";
        System.out.println(DesensitizedUtil.mobilePhone(phone));
        System.out.println(DesensitizedUtil.idCardNum(card, 6, 4));
    }

    @Test
    public void test10() throws NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException,
        InvalidKeySpecException, BadPaddingException, IOException, InvalidKeyException, SignatureException {
        String pubKey = "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQDDUukKAgIqNLxJLyPzN1QyDQLI"
            + "1qSpBohnttb4Uey48IVAic6WNP4WLml0OxzxqgJvFXpS3jzzlRHREguIkK0y89Fy"
            + "oe2Y0LiHUq1fQgifoDgqGJZy78G3f64DXSDHM6tVcEaqJ1S9NeizI64qrYopmG1N" + "iXNTTAp2/e1hZs/lrwIDAQAB";
        String priKey = "MIICdwIBADANBgkqhkiG9w0BAQEFAASCAmEwggJdAgEAAoGBAMNS6QoCAio0vEkv"
            + "I/M3VDINAsjWpKkGiGe21vhR7LjwhUCJzpY0/hYuaXQ7HPGqAm8VelLePPOVEdES"
            + "C4iQrTLz0XKh7ZjQuIdSrV9CCJ+gOCoYlnLvwbd/rgNdIMczq1VwRqonVL016LMj"
            + "riqtiimYbU2Jc1NMCnb97WFmz+WvAgMBAAECgYEAiy4KJnp15nM7c36mxEk5sox4"
            + "3nmsTVD9Y8HyfnGKF+IzYWCRF5FdOJsLw6nXnxBAubz5NBFuJzeiwXJ1S3OkJbrC"
            + "BrspnUKhysTlUNS/MtYpBdwrbDGAO+ec3dEvDVCn4/1Gw/o46R4At9KcCzFYdX2x"
            + "s+xC715L5JPdtGvHeTECQQDjn5Q7dssiUtrPwJvkcqLNSoeJv/858gtRO9Ox4te1"
            + "V14FTSwDq8GH6kFIbJkD+Nog5y+nN4VObn34IWWST9iZAkEA26yEud0ypVRs8eDd"
            + "CBQsMPMKQLltwduuZZ9ufGTqKUIskzliEQRG75YBFg+2SPCWRqVkpmTPuL/eeDVV"
            + "ZuU1hwJBANqf0R30EVMcRXG5S4H14QxQgzH5KMidA+W4ErIOcKSKD5ID9zxnYXCL"
            + "vLw1IhrAj7F+mzR+jRkx4ufKG+aVrjECQFf7GI14Ujh1P80ASoZZzfks3gZePd9O"
            + "pOJ+oDmiEUbFAiVU7jnyhJagdX7ofBFqikVxKIacCbXs4qUydynm0zECQADgkytz"
            + "pYtXjFvuKiViR67ek4wWPlbhbdebe22yEZ9Ik48ZUdjf83w1+gs0iBY/jx9LqJnB" + "kB7eeTJlwQVcgkY=";
        String str =
            "{\"phone\":\"18646006388\",\"name\":\"刘钢\",\"loginPwd\":\"123\",\"province\":\"黑龙江\",\"city\":\"哈尔滨\",\"area\":\"南岗区\",\"validCode\":\"2864\",\"mechanismsId\":\"110101\",\"type\":2}";

        String enSecurity =
            Base64.encode(ChinkRsaUtils.encryptByPublicKey(str.getBytes(StandardCharsets.UTF_8), pubKey));
        log.info("enSecurity:{}", enSecurity);
        String sign = ChinkRsaUtils.sign(enSecurity.getBytes(StandardCharsets.UTF_8), priKey);
        log.info("sign:{}", sign);
        String unSecurity = new String(ChinkRsaUtils.decryptByPrivateKey(Base64.decode(enSecurity), priKey));
        log.info("unSecurity:{}", unSecurity);
        boolean verify = ChinkRsaUtils.verify(enSecurity.getBytes(StandardCharsets.UTF_8), pubKey, sign);
        log.info("verify:{}", verify);

    }

    @Test
    public void test11() throws NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException,
        InvalidKeySpecException, BadPaddingException, IOException, InvalidKeyException, SignatureException {
        String pubKey = "MIGeMA0GCSqGSIb3DQEBAQUAA4GMADCBiAKBgHCm8gp3cyZrkpUVZwHb7qnCbq/v"
            + "nFmZbOSMwCwDw8bT2g4c458zU0Yh5rOEkw2L82V3j7C7H78in54ouVHNGAzE6Wh3"
            + "rVJAAy/ir+nbpHhDSBuJToJ+MuqAadqQ5iv9mq1nOpS8k0XEOvY2iIGjuxI9/Z1y" + "f+GQ3/xYZ12x+k13AgMBAAE=";
        String str =
            "{\"phone\":\"18646006388\",\"name\":\"刘钢\",\"loginPwd\":\"123\",\"province\":\"黑龙江\",\"city\":\"哈尔滨\",\"area\":\"南岗区\",\"validCode\":\"2864\",\"mechanismsId\":\"110101\",\"type\":2}";

        String enSecurity =
            Base64.encode(ChinkRsaUtils.encryptByPublicKey(str.getBytes(StandardCharsets.UTF_8), pubKey));
        log.info("enSecurity:{}", enSecurity);

    }

    @Test
    public void test12() throws NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException,
        InvalidKeySpecException, BadPaddingException, IOException, InvalidKeyException, SignatureException {
        String priKey = "MIICdwIBADANBgkqhkiG9w0BAQEFAASCAmEwggJdAgEAAoGBAMNS6QoCAio0vEkv"
            + "I/M3VDINAsjWpKkGiGe21vhR7LjwhUCJzpY0/hYuaXQ7HPGqAm8VelLePPOVEdES"
            + "C4iQrTLz0XKh7ZjQuIdSrV9CCJ+gOCoYlnLvwbd/rgNdIMczq1VwRqonVL016LMj"
            + "riqtiimYbU2Jc1NMCnb97WFmz+WvAgMBAAECgYEAiy4KJnp15nM7c36mxEk5sox4"
            + "3nmsTVD9Y8HyfnGKF+IzYWCRF5FdOJsLw6nXnxBAubz5NBFuJzeiwXJ1S3OkJbrC"
            + "BrspnUKhysTlUNS/MtYpBdwrbDGAO+ec3dEvDVCn4/1Gw/o46R4At9KcCzFYdX2x"
            + "s+xC715L5JPdtGvHeTECQQDjn5Q7dssiUtrPwJvkcqLNSoeJv/858gtRO9Ox4te1"
            + "V14FTSwDq8GH6kFIbJkD+Nog5y+nN4VObn34IWWST9iZAkEA26yEud0ypVRs8eDd"
            + "CBQsMPMKQLltwduuZZ9ufGTqKUIskzliEQRG75YBFg+2SPCWRqVkpmTPuL/eeDVV"
            + "ZuU1hwJBANqf0R30EVMcRXG5S4H14QxQgzH5KMidA+W4ErIOcKSKD5ID9zxnYXCL"
            + "vLw1IhrAj7F+mzR+jRkx4ufKG+aVrjECQFf7GI14Ujh1P80ASoZZzfks3gZePd9O"
            + "pOJ+oDmiEUbFAiVU7jnyhJagdX7ofBFqikVxKIacCbXs4qUydynm0zECQADgkytz"
            + "pYtXjFvuKiViR67ek4wWPlbhbdebe22yEZ9Ik48ZUdjf83w1+gs0iBY/jx9LqJnB" + "kB7eeTJlwQVcgkY=";
        String str =
            "qdXtJXoVvuxrF7abaRAPbALCLqc07kaXce1fs3gFkjip0fZ5LTJ0JdNpkPEPcc4eDIpuPNYefkJWu+ogssm1mDCFGXO1vXATP2c4H0LIaBKO0Wnc9qem5MbOcbW5kgyDwSQQhgUd0dFEh4Q8TLxEaTgDH3+aW7lmyoxC1xcUlhJoi01HdlMRVJ7bFQ8bjR4v4TvUv9FmmdrISIFE08NUuHXi1aQxRYl/Oczz16JiY+R9uOkXGEl9JbzmsVzHPID+gxiLeF8aTMq8D3y7Fdu4j2MMTvKiJvzLFfDE+I/f++oxAOUMOxE69VQic+tqyFwMH73Yx98rGInhM1PR4eZn2g==";

        String unSecurity = new String(ChinkRsaUtils.decryptByPrivateKey(Base64.decode(str), priKey));
        log.info("unSecurity:{}", unSecurity);

    }

    @Test
    public void test13() {
        System.out.println(0.5 * 60 * 60 * 1000L);
    }

    @Test
    public void test14() {
        AES aes = SecureUtil.aes("1234567812345678".getBytes());
        String s = aes.encryptBase64("8f0d31638cea4e2cb45c415c88d0895d24c8fae7acc24fce930ce735302001054n1iwzeqn0");
        System.out.println(s);
        System.out.println(aes.decryptStr(
            "V9m8NrSAvAtJl6LsjT3y3TLsGbOijxzwgUJNjAM1WEfJ0vXaW/04ldDNoBoWgEeTxK3PnUuz4tbRV3cLvUlTmZFCR5G2MaApKWKNRINLJZA=1"));
    }

    @Test
    public void test15() {
        String startTime = "2022-11-04 15:44:34";
        String endTime = "2022-11-04 15:44:45";
        int i = ChinkDateOperationUtils.betweenSecond(startTime, endTime);
        System.out.println(i);
    }

    @Test
    public void test16() {
        String str = "The IMPU or PUSI already associate with the specified shared iFC.";
        System.out.println(str.contains("The IMPU or PUSI"));
    }

    @Test
    public void test17() {
        String str = "The IMPU or PUSI does not exist or the user is not associated with the specified shared iFC.";
        System.out.println(str.contains("The IMPU or PUSI"));
    }

    @Test
    public void test18() {
        Date day = ChinkDateFormatUtils.stringToDate("2023-12-31 00:00:00").toDate();
        for (int i = 1; i <= 365; i++) {
            day = ChinkDateOperationUtils.addDays(day, 1);
            System.out.println(ChinkDateFormatUtils.formatDate(day, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD));
            System.out.println("节气：" + SolarTerms.getTerm(day));
        }
    }

    @Test
    public void test19() {
        Date startDay = ChinkDateValueUtils.getEndTimeOfDay(ChinkDateValueUtils.getStartDayOfYear());
        Date endDay = ChinkDateValueUtils.getEndDayOfYear();
        while (ChinkDateOperationUtils.isBefore(startDay, endDay)) {
            System.out.println(ChinkDateFormatUtils.formatDate(startDay, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD));
            startDay = ChinkDateOperationUtils.addDays(startDay, 1);
        }
        System.out.println(ChinkDateFormatUtils.formatDate(startDay, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD));
    }

    @Test
    public void test20() {
        String startDay = "2023-12-31";
        String endDay = "2023-12-31";
        System.out
            .println(ChinkDateOperationUtils.isBefore(endDay, startDay, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD));
    }

    @Test
    public void test21() {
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

    @Test
    public void test22() {
        List<TestClass> list = Lists.newArrayList();
        TestClass testClass1 = new TestClass();
        testClass1.setAge(6);
        TestClass testClass2 = new TestClass();
        testClass2.setAge(2);
        TestClass testClass3 = new TestClass();
        testClass3.setAge(11);
        list.add(testClass1);
        list.add(testClass2);
        list.add(testClass3);
        // Collections.sort(list);
        list.sort(Comparator.comparingInt(TestClass::getAge).reversed());
        log.info("{}", list);
    }

    @Test
    public void test23() {

        TreeMap<String, Integer> treeMap = new TreeMap<>(new Comparator<String>() {
            @Override
            public int compare(String o1, String o2) {
                return o1.compareTo(o2);
            }
        });
        treeMap.put("1", 18);
        treeMap.put("3", 25);
        treeMap.put("2", 22);
        // 这里将map.entrySet()转换成list
        List<Map.Entry<String, Integer>> list = new ArrayList<Map.Entry<String, Integer>>(treeMap.entrySet());
        // 然后通过比较器来实现排序
        Collections.sort(list, new Comparator<Map.Entry<String, Integer>>() {
            // 升序排序
            public int compare(Map.Entry<String, Integer> o1, Map.Entry<String, Integer> o2) {
                return o1.getValue().compareTo(o2.getValue());
            }

        });
        System.out.println(JSON.toJSONString(treeMap));
    }

    @Test
    public void test24() {
        byte[] key = "1234123412341234".getBytes();
        String content = "18646006388";
        SymmetricCrypto aes = new SymmetricCrypto(SymmetricAlgorithm.AES, key);
        System.out.println(aes.encryptBase64(content));
        System.out.println(aes.encryptHex(content));
    }

    @Test
    public void test25() {
        SymmetricCrypto sm4 = new SM4(Mode.ECB, Padding.PKCS5Padding, "12341234123412341234123412341234".getBytes());
        final String str = sm4.encryptBase64("18646006388");
        System.out.println(str);
    }

    @Test
    public void test26() throws IOException {
        String result = "D:\\迅雷下载\\";
        OutputStream outputStream = Files.newOutputStream(Paths.get(result + "1-150105131H1V1-new.jpg"));
        // 将 ys.jpg 图片以 200x300 的尺寸保存到 ys_200x300.jpg缩略图中
        Thumbnails.of(result + "1-150105131H1V1.jpg").scale(0.5f).outputQuality(0.25f).outputFormat("jpg")
            .toOutputStream(outputStream);

    }

    @Test
    public void test27() throws IOException {

        log.info("[{}-{}]-{}", "businessSys", "layer", StrUtil.format("日志内容:内容1{}，内容2{}，内容N{}", "1", "2", "N"));

    }

    @Test
    public void test28() throws IOException {

        for (int i = 0; i < 10; i++) {
            int workerId = RandomUtil.randomInt(1, 31);
            int dataCenterId = RandomUtil.randomInt(1, 31);
            Snowflake snowflake = new Snowflake(workerId, dataCenterId);
            System.out.println(snowflake.nextId());
        }

    }

    @Test
    public void test29() throws IOException {

        for (int i = 0; i < 10; i++) {
            System.out.println(ChinkIdGenerateUtils.genVerifySaleCode());
        }

    }

    public static String str2HexStr(String str) {
        char[] chars = "0123456789ABCDEF".toCharArray();
        StringBuilder sb = new StringBuilder("");
        byte[] bs = str.getBytes();
        int bit;
        for (int i = 0; i < bs.length; i++) {
            bit = (bs[i] & 0x0f0) >> 4;
            sb.append(chars[bit]);
            bit = bs[i] & 0x0f;
            sb.append(chars[bit]);
            // sb.append(' ');
        }
        return sb.toString().trim();
    }

}
