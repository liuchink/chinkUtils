package com.liuchink.chinkutils.all;

import cn.hutool.core.codec.Base64;
import cn.hutool.core.img.ImgUtil;
import cn.hutool.core.thread.ThreadUtil;
import cn.hutool.core.util.CharsetUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.RandomUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.Mode;
import cn.hutool.crypto.Padding;
import cn.hutool.crypto.SecureUtil;
import cn.hutool.crypto.SmUtil;
import cn.hutool.crypto.asymmetric.KeyType;
import cn.hutool.crypto.asymmetric.RSA;
import cn.hutool.crypto.symmetric.AES;
import cn.hutool.crypto.symmetric.SymmetricAlgorithm;
import cn.hutool.crypto.symmetric.SymmetricCrypto;
import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.beust.jcommander.internal.Sets;
import com.github.houbb.sensitive.word.bs.SensitiveWordBs;
import com.google.common.collect.Maps;
import com.liuchink.chinkutils.date.ChinkDateFormatUtils;
import com.liuchink.chinkutils.date.ChinkDateOperationUtils;
import com.liuchink.chinkutils.date.ChinkDateValueUtils;
import com.liuchink.chinkutils.json.ChinkFastJson2Utils;
import com.liuchink.chinkutils.net.ChinkOkHttpV2Utils;
import com.liuchink.chinkutils.net.bean.HttpResponse;
import com.liuchink.chinkutils.random.ChinkIdGenerateUtils;
import com.liuchink.chinkutils.string.ChinkHashUtils;
import com.wechat.pay.java.core.util.PemUtil;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;

import java.io.File;
import java.io.IOException;
import java.net.UnknownHostException;
import java.nio.charset.StandardCharsets;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.util.*;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.Collectors;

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

    @Test
    public void test2() {
        for (int i = 110100; i < 999999; i = i + 10) {
            log.info("{}->{}", i, i % 17);
        }
    }

    @Test
    public void test3() {
        String s = "120115000000";
        String s1 = s;
        System.out.println(Math.abs(s.hashCode()));
        System.out.println(Math.abs(s1.hashCode()));
    }

    @Test
    public void test4() throws InterruptedException {
        ExecutorService executorService = Executors.newCachedThreadPool();
        CountDownLatch countDownLatch = new CountDownLatch(100);
        for (int i = 0; i < 100; i++) {
            ThreadUtil.safeSleep(100);
            executorService.execute(() -> log.info("{}", "xxxxxxxx"));
            countDownLatch.countDown();
        }
        countDownLatch.await();
        System.out.println("end");
    }

    @Test
    public void test5() {
        ImgUtil.read(new File("D:\\1735173389858897920.png"));
    }

    @Test
    public void test6() throws InterruptedException {
        for (int i = 0; i < 10; i++) {
            ThreadUtil.safeSleep(1000);
            System.out
                .println(IdUtil.getSnowflake(RandomUtil.randomInt(31, 1024), RandomUtil.randomInt(0, 31)).nextId());
        }
    }

    @Test
    public void test7() throws InterruptedException {
        SensitiveWordBs wordBs = SensitiveWordBs.newInstance().wordDeny(new MyWordDeny()).init();
        String text = "刘钢五星红旗迎风飘扬，画像屹立在天安门前。";
        List<String> wordList = wordBs.findAll(text);
        System.out.println("返回所有敏感词====>>>>" + wordList);
    }

    @Test
    public void test8() throws InterruptedException, IOException, NoSuchAlgorithmException, KeyManagementException {
        String url = "http://127.0.0.1:44000/chinkframe-server-aggregation/aggregation/sms/checkSmsValidateCode";
        Map<String, String> paraMap = Maps.newHashMap();
        paraMap.put("phone", "18646006388");
        paraMap.put("code", "1234");
        ChinkOkHttpV2Utils chinkOkHttpV2Utils = new ChinkOkHttpV2Utils();
        final HttpResponse httpResponse =
            chinkOkHttpV2Utils.doHttpPost(url, ChinkFastJson2Utils.toJsonString(paraMap), false);
        log.info("{}", httpResponse);
    }

    @Test
    public void test9() {
        final String s = ChinkIdGenerateUtils.generateFfCode(115135068049113088L);
        System.out.println("----------------" + s);
    }

    @Test
    public void test10() {
        System.out.println(ChinkHashUtils.getCrc("你好你好你好你好你好你好你好你好你好你好你好你好你好你好".getBytes(StandardCharsets.UTF_8)));
    }

    @Test
    public void test11() {
        String str = "d7iv+xAFDqQ5lQ0N0NqOKg==";
        SymmetricCrypto symmetricCrypto =
            new SymmetricCrypto(SymmetricAlgorithm.AES, "e69e81e4b990e9b8".getBytes(StandardCharsets.UTF_8));
        System.out.println(symmetricCrypto.decryptStr(str));;
    }

    @Test
    public void test12() {
        String data1 = "2024-05-29 11:04:45";
        String data2 =
            ChinkDateValueUtils.getNowDateTime().toString(ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS);
        log.info("{}", ChinkDateOperationUtils.isBefore(data1, data2));
    }

    @Test
    public void test13() {
        String data1 = "2024";
        log.info("{}", ChinkDateValueUtils.getDayOfYearMaxVaule(data1, ChinkDateFormatUtils.DATEFORMAT_YYYY));
    }

    @Test
    public void test14() {
        final PrivateKey privateKey = PemUtil.loadPrivateKeyFromPath("c:\\apiclient_key.pem");
        final PublicKey publicKey = PemUtil.loadPublicKeyFromPath("c:\\apiclient_cert.pem");
        RSA rsa = new RSA("RSA");
        rsa.setPublicKey(publicKey);
        rsa.setPrivateKey(privateKey);
        String a = "wxdce7996323956160\\n";
        String b = "1723691310813\\n";
        String c = "ff6ow9e1smvq3hg5qotr5m9q896i6nb7\\n";
        String d = "wx15110833050799e86af8a2989edddf0001\\n";
        String e = a + b + c + d;
        System.out.println(e);
        final String s = rsa.encryptBase64(e, KeyType.PrivateKey);
        System.out.println(s);
    }

    @Test
    public void test15() {
        String data1 = "M_123456";
        String s1 = StrUtil.removePrefix(data1, "N_");
        s1 = StrUtil.removePrefix(s1, "M_");
        log.info("{}", s1);
    }

    @Test
    public void test16() {
        String data1 = "2025-03-01";
        log.info("{}", ChinkDateValueUtils.getStartTimeOfDay(data1, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD));
    }

    @Test
    public void test17() {
        int r20 = 0;
        int r60 = 0;
        int r80 = 0;
        boolean isMatch = true;
        for (int i = 0; i < 1000; i++) {

            int random = RandomUtil.randomInt(0, 100, true, true);
            if (random >= 0 && random < 5) {
                r20++;
                isMatch = false;
            }
            if (random >= 5 && random < 85) {
                r60++;
                isMatch = false;
            }
            if (random >= 85 && random <= 100) {
                r80++;
                isMatch = false;
            }
            if (isMatch) {

                log.info("没有匹配到{}", random);
            }
        }
        log.info("{}", r20);
        log.info("{}", r60);
        log.info("{}", r80);
    }

    @Test
    public void test18() {
        String str =
            "{\"attached\":null,\"result\":{\"datacube\":[{\"addTime\":\"2025-05-15 10:49:58\",\"alipayAppOpenid\":null,\"area\":null,\"areaId\":null,\"balance\":0.00,\"city\":null,\"cityId\":null,\"distributorId\":null,\"distributorUsername\":null,\"growth\":0,\"historyIntegration\":0,\"icon\":null,\"id\":\"843774757996666881\",\"identity\":1,\"integration\":0,\"lastLoginTime\":\"2025-05-29 15:48:10\",\"listMemberTag\":[],\"memberGroup\":{\"addTime\":null,\"id\":\"843734247865098256\",\"name\":\"会员分组1\",\"updateTime\":null},\"memberGroupId\":\"843734247865098256\",\"memberLevel\":{\"addTime\":null,\"backgroundPic\":null,\"discount\":null,\"experienceValue\":null,\"icon\":null,\"id\":null,\"level\":null,\"name\":null,\"showState\":null,\"updateTime\":null},\"memberLevelId\":null,\"nickname\":\"佳人\",\"promotionId\":null,\"promotionUsername\":null,\"province\":null,\"provinceId\":null,\"sex\":null,\"showState\":1,\"sourceType\":1,\"username\":\"18249057331\",\"wechatAppOpenid\":null,\"wechatMiniOpenid\":\"oWzMb7aRUslDDHULH6aDHI9GN_74\"},{\"addTime\":\"2025-05-15 10:49:58\",\"alipayAppOpenid\":null,\"area\":null,\"areaId\":null,\"balance\":0.00,\"city\":null,\"cityId\":null,\"distributorId\":null,\"distributorUsername\":null,\"growth\":0,\"historyIntegration\":0,\"icon\":null,\"id\":\"843774757996666880\",\"identity\":1,\"integration\":0,\"lastLoginTime\":\"2025-05-22 10:26:54\",\"listMemberTag\":[{\"addTime\":null,\"id\":\"843734247865098260\",\"memberTagType\":{\"addTime\":null,\"id\":\"843734247865098258\",\"name\":\"标签分类1\",\"updateTime\":null},\"name\":\"标签1\",\"tagTypeId\":\"843734247865098258\",\"updateTime\":null},{\"addTime\":null,\"id\":\"843734247865098262\",\"memberTagType\":{\"addTime\":null,\"id\":\"843734247865098258\",\"name\":\"标签分类1\",\"updateTime\":null},\"name\":\"标签2\",\"tagTypeId\":\"843734247865098258\",\"updateTime\":null}],\"memberGroup\":{\"addTime\":null,\"id\":\"843734247865098256\",\"name\":\"会员分组1\",\"updateTime\":null},\"memberGroupId\":\"843734247865098256\",\"memberLevel\":{\"addTime\":null,\"backgroundPic\":null,\"discount\":null,\"experienceValue\":null,\"icon\":null,\"id\":null,\"level\":null,\"name\":null,\"showState\":null,\"updateTime\":null},\"memberLevelId\":null,\"nickname\":null,\"promotionId\":null,\"promotionUsername\":null,\"province\":null,\"provinceId\":null,\"sex\":null,\"showState\":1,\"sourceType\":1,\"username\":\"18646006388\",\"wechatAppOpenid\":null,\"wechatMiniOpenid\":\"oWzMb7aRUslDDHULH6aDHI9GN_75\"}],\"total\":2},\"status\":{\"code\":\"200\",\"message\":\"请求成功\",\"requestId\":null,\"success\":true,\"timestamp\":\"2025-06-03 15:21:13\"}}";
        final JSONObject parse = JSONObject.parseObject(str);
        final JSONObject result = JSONObject.parseObject(parse.getString("result"));
        final JSONArray data = JSON.parseArray(parse.getString("data"));
        for (int i = 0; i < data.size(); i++) {
            final JSONObject datavalue = data.getJSONObject(i);
            final String addTime = datavalue.getString("id");
            log.info("{}", addTime);
        }
    }

    @Test
    public void test19() {
        // String str = "2025-06-06T10:22:34+08:00";
        String str = "2025-06-06 10:22:34";
        log.info("{}",
            ChinkDateFormatUtils.toDateTime(str, ChinkDateFormatUtils.DATEFORMAT_YYYY_MM_DD_HH_MM_SS).toDate());
    }

    @Test
    public void test20() {
        Set<Integer> set = Sets.newHashSet();
        do {
            set.add(RandomUtil.randomInt(1, 10, true, true));
            log.info("set:{}", set);
        } while (set.size() < 3);

    }

    @Test
    public void test21() {
        for (int i = 0; i < 100; i++) {
            log.info("{}", RandomUtil.randomLong(1000000000, 9999999999L, true, true));
        }
    }

    @Test
    public void test22() {
        List<Integer> numbers = Arrays.asList(3, 2, 2, 3, 7, 3, 5);
        final List<Integer> collect = numbers.stream().map(num -> {
            int i = num + 1;
            i = i + 100;
            return i;
        }).collect(Collectors.toList());
        log.info("{}", collect);
    }

    @Test
    public void test23() throws NoSuchAlgorithmException, IOException, KeyManagementException {
        String url =
            "http://10.64.9.17:48097/farmland-quality/file/2025/11/03/微信图片_20251103102643_27_280_20251103102903A001.jpg";
        ChinkOkHttpV2Utils chinkOkHttpV2Utils = new ChinkOkHttpV2Utils();
        final HttpResponse httpResponse = chinkOkHttpV2Utils.doHttpGet(url, true);
        log.info("xxxxx:{}", Base64.encode(httpResponse.getResult().getBodyByte()));
    }

    @Test
    public void test24() throws UnknownHostException, NoSuchAlgorithmException, KeyManagementException {
        ChinkOkHttpV2Utils chinkOkHttpV2Utils = new ChinkOkHttpV2Utils();
        log.info("chinkOkHttpV2Utils:{}", chinkOkHttpV2Utils);
        log.info("chinkOkHttpV2Utils:{}", chinkOkHttpV2Utils.getOkHttpClient());
        log.info("chinkOkHttpV2Utils:{}", chinkOkHttpV2Utils.getNewOkHttpClient());
        ChinkOkHttpV2Utils chinkOkHttpV2Utils1 = new ChinkOkHttpV2Utils();
        log.info("chinkOkHttpV2Utils1:{}", chinkOkHttpV2Utils1);
        log.info("chinkOkHttpV2Utils1:{}", chinkOkHttpV2Utils.getOkHttpClient());
        log.info("chinkOkHttpV2Utils1:{}", chinkOkHttpV2Utils.getNewOkHttpClient());
    }

    @Test
    public void test25() {
        final String s = SmUtil.sm4("1234567890123456".getBytes(StandardCharsets.UTF_8)).encryptHex("BDkfBwbtnCSPcWmj");
        log.info("s:{}", s);
        log.info("s:{}", "1234567890123456".getBytes(StandardCharsets.UTF_8));
    }

    @Test
    public void test26() {
        final String s = SmUtil.sm4("FV3mpVuAXXxhKPxA".getBytes(StandardCharsets.UTF_8))
            .decryptStr("770EF0B9B7745CAEEBBE300CB8766FEE");
        log.info("s:{}", s);
    }

    @Test
    public void test27() {
        RSA rsa = new RSA(); // 生成新的密钥对

        PublicKey pubKey = rsa.getPublicKey();
        PrivateKey priKey = rsa.getPrivateKey();
    }

    @Test
    public void test28() {
        String publicKey = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAqYpY5aUxXRLySClHp8/R\n"
            + "vzdqq6Qj6oGLoX385WGfEOluEvrHn0aeLJsGHGjPBP6xNOMuHWvARmduRml+qU/r\n"
            + "jLYA4eSLXxMv4wy5rbX8+BJ1AB4PqG01eaQVccWXGdGy4mlbG0fC71+1JVzzj2i3\n"
            + "X8Pu3/yVYrw8mZMRsSZyj7cPAvVTFnwnnhba6RTTVYnvNODn3cSkuJ8OKCV/RrOk\n"
            + "ru/QoG6h7drJ0KA6O6W1XumxHt1343M4xEl85rBtfUflBSC4gNTP7S/gp6obJNig\n"
            + "7/ELah9AsPRzNaIxs2OfQxADlS4g3v3HyrxQP2jtsp7txTDMme716bGjJo+dogMV\n" + "dQIDAQAB";
        String privateKey = "MIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQCpiljlpTFdEvJI\n"
            + "KUenz9G/N2qrpCPqgYuhffzlYZ8Q6W4S+sefRp4smwYcaM8E/rE04y4da8BGZ25G\n"
            + "aX6pT+uMtgDh5ItfEy/jDLmttfz4EnUAHg+obTV5pBVxxZcZ0bLiaVsbR8LvX7Ul\n"
            + "XPOPaLdfw+7f/JVivDyZkxGxJnKPtw8C9VMWfCeeFtrpFNNVie804OfdxKS4nw4o\n"
            + "JX9Gs6Su79CgbqHt2snQoDo7pbVe6bEe3XfjczjESXzmsG19R+UFILiA1M/tL+Cn\n"
            + "qhsk2KDv8QtqH0Cw9HM1ojGzY59DEAOVLiDe/cfKvFA/aO2ynu3FMMyZ7vXpsaMm\n"
            + "j52iAxV1AgMBAAECggEAITNoiUA6VIG7VIpQ7/nwl0Og7g/swKWx1GQ5vCnL3qH3\n"
            + "3luh7/0CSLXrEnEr6Ux/I15Bz50kQCVNIRjTpxBxjlKuBY6eBHZbcFkzm2MCMQpc\n"
            + "QzOf2VnZmQKa+Ha7SmEYaOI85zC8aegSL0juoWzeTDCwfMiX8IfwThrQ4iInWSEs\n"
            + "Y1B6BQchJX2F/ke+MSbb1qQc0y7Od9S6eIiHPHDPmh6JvHenZlBXwfYVmMOIJ8wf\n"
            + "69JJNvbPIvKdE1UqY2nEGZrAPtBTQbCP5WeJSK1z6JRX5lSmNfuhoAdHTR4NteUs\n"
            + "W57AhnhLwD4z19x1AvgebFPZCZ+6IEZLpM2WdHuQwQKBgQDceQ53R7Nrb+0nVMuj\n"
            + "DYdwD6BEwyNlSqlzBQLd9BmLk3onVJBos41Bjj6XP4ynqN3AwLyBOodfKQhdUSSj\n"
            + "/kmpncyLNiRtgPza9MEjJlVULh8apTIpgF14es+KgfzmQyW37d7TsSzH233SwaK/\n"
            + "Q6/SBt5PUxKbgw59V+Ijn32YjQKBgQDE3DnPxQbtKGegl/Yeq5B1s1sjLYwH9s/c\n"
            + "OBl/wKD1gNPaoA5/e1XUK+yYrNiGzYnj14/jXbh26dnB6f80wnNpGEghxWRD50ao\n"
            + "jAZRJzCq6AiV9PzMS8z2v0XhY/W56xKpyaLqnchWnRA2Hp7yuTG0ITbQyRl5zCjB\n"
            + "If3gvE66iQKBgQDGEIsKZYOuNTMcbnUy2mieJ6uXmqclzFlGV24n768zUR4gTzwc\n"
            + "k5GHHz7jqde2l2IAVCYFAouy1a4KB2efXEbY9kZXmiBHr+V43wDTjxCBO5391gKm\n"
            + "fgd6wPnKONT2F8S+5BeWnkjYkzsKJ6MJqMk/KaR2Ju9Efgx6VoV180Zl0QKBgAFG\n"
            + "0FUpmO7myS1Abwcp46jvvdKPlA3lKtnpvziV3jVZXYZYbV+kRB05H7KpxEmzgYZp\n"
            + "unQmAnE6+P+J7e7AqBDxaF5XslvCXzHunofeMjGZiZy3VwBYKX8cJG7ewBQxkxBo\n"
            + "z1aoKUlugVFoh21ZiBn78SgPdcvVaBpAhy3y6qvJAoGAZxu1R1k4UeehPSg3Ofct\n"
            + "s57kHjbHGm0q5qTsrfdm4U7D0B/zeunJBDexArlg2ZN7Q0/YdJaAAjAnXuOgPwGh\n"
            + "t73lBOQSIUWARAnRdX9CAVbd+eESZSZCegwyr+Yvfe+6fRoOvKUDg0iPKiE30fHc\n" + "FjYWdUrMZ93hBPGPmQBkmTE=";
        RSA rsa = SecureUtil.rsa(privateKey, publicKey);

        String data = "test";
        String encrypted = rsa.encryptBase64(data, KeyType.PublicKey);
        String decrypted = rsa.decryptStr(
            "MVxE7K7qwMBScQEZpvwrZvgVBHGmUVecHAgzsWLXx91jCO2rORRjy5Ntr5kFv02i67VQZM5XmCHdKO8yR2qwroP0UdVZ3g+GTu24tAXXdZLrBvQBaUzChP0dTxG2gb7PLSz+wuvE+UJvlkiDNpHUJJh7DumE9jds/QbWWedfbaejHC8JJTlQonMt7NExD59j80yf4f//ewomd8V2Vkv+KOwZX0/ZFSXy3lCODh9u4DPNiUm0hk1awFPR017kZICqNlx31OLp7raSanQTAYdgNBJ4a0nCe/1K49UkliuGkVPs6Dp6s+YnRIZ/L/kfAoKho805L5dr2vRBRmk6G+QXLA==",
            KeyType.PrivateKey);

        System.out.println("encryptBase64: " + encrypted);
        System.out.println("Decrypted: " + decrypted);
    }

    @Test
    public void test29() {
        String str1 = StrUtil.fillBefore("1", '0', 3);
        log.info("str1:{}", str1);
        String str2 = StrUtil.fillBefore("10", '0', 3);
        log.info("str2:{}", str2);
        String str3 = StrUtil.fillBefore("100", '0', 3);
        log.info("str3:{}", str3);
        String str4 = StrUtil.fillBefore("1000", '0', 3);
        log.info("str4:{}", str4);
    }

    @Test
    public void test30() {
        int str1 = StrUtil.lastIndexOf("820_ChtlxmhszYyASvU-AAOSZipyOPI713.jpg", ".",
            "820_ChtlxmhszYyASvU-AAOSZipyOPI713.jpg".length(), true);
        log.info("str1:{}", str1);
    }

    @Test
    public void test31() {
        final String encrypt =
            SmUtil.sm4("hljlt!*$@$*!2026".getBytes(StandardCharsets.UTF_8)).encryptHex("2054032728888238082");
        log.info("{}", encrypt);
    }

    @Test
    public void test32() {
        final RSA rsa = SecureUtil.rsa();
        final String publicKeyBase64 = "-----BEGIN PUBLIC KEY-----\n"
            + rsa.getPublicKeyBase64().replaceAll("(.{64})", "$1\n") + "\n-----END PUBLIC KEY-----";
        final String privateKeyBase64 = "-----BEGIN PRIVATE KEY-----\n"
            + rsa.getPrivateKeyBase64().replaceAll("(.{64})", "$1\n") + "\n-----END PRIVATE KEY-----";
        log.info("{}", publicKeyBase64);
        log.info("{}", privateKeyBase64);
    }

    @Test
    public void test33() {
        // 自定义16位密钥（AES128）、16位向量
        String keyStr = "1234567890123456";
        String ivStr = "6543210987654321";

        // 创建AES，指定密钥和IV
        AES aes = new AES(Mode.CBC, Padding.PKCS5Padding, keyStr.getBytes(CharsetUtil.CHARSET_UTF_8),
            ivStr.getBytes(CharsetUtil.CHARSET_UTF_8));

        String text = "hutool aes cbc 加密测试";
        // 加密
        String encrypt = aes.encryptBase64(text);
        System.out.println("加密：" + encrypt);
        // 解密
        String origin = aes.decryptStr(encrypt);
        System.out.println("解密：" + origin);
    }
}
