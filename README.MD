# ChinkUtils

是根据工作经验总结的使用频率较高的java工具类项目，包括：日期组件、JSON组件、地图组件、网络组件等，都是日常开发中经常用到的小的工具了，目的就是减少重复造轮子或一些第三方插件的二次封装，作为开发中的小助手。

# 版本控制

**SNAPSHOT**：开发版，极其不稳定，很可能随时变化，不定期的更新，不建议使用到生产项目中<br>
**RELEASE**：理论稳定版（个人项目，没那么专业的测试）

# Maven安装

在项目的pom.xml的dependencies中加入以下内容:

#### 预览版
https://central.sonatype.com/repository/maven-snapshots/com/github/liuchink/chinkutils/chinkUtils-all/maven-metadata.xml
```xml

<dependency>
    <groupId>com.github.liuchink.chinkutils</groupId>
    <artifactId>chinkUtils-all</artifactId>
    <version>x.x.x-SNAPSHOT</version>
</dependency>
```

#### 稳定版

```xml

<dependency>
    <groupId>com.github.liuchink.chinkutils</groupId>
    <artifactId>chinkUtils-all</artifactId>
    <version>x.x.x.RELEASE</version>
</dependency>
```

# 功能模块

```
chinkUtils
├── chinkUtils-all -- 所有工具包整合模块（虚拟）
├── chinkUtils-baidu -- 百度模块
|    ├── chinkBaiDuMapGeocoding3 -- 地理编码
|    ├── chinkBaiDuMapPlaceSearch2 -- 地点检索
|    ├── chinkBaiDuMapPlaceSuggestion2 -- 地点输入提示
|    ├── chinkBaiDuMapWeather -- 天气
├── chinkUtils-date -- 日期模块
|    ├── chinkDateFormatUtils -- 日期格式化
|    ├── chinkDateOperationUtils -- 日期操作（添加、减少等）
|    ├── chinkDateValueUtils -- 日期值（获取年份、月份等）
├── chinkUtils-json -- json模块
|    ├── ChinkFastJsonUtils -- json
|    ├── ChinkFastJson2Utils -- json
├── chinkUtils-map -- 地图模块
|    ├── chinkGisUtils -- 经纬度计算距离
├── chinkUtils-mobile -- 手机号码模块
|    ├── chinkMobileHomeUtils -- 手机号码归属、校验等
├── chinkUtils-net -- 网络模块
|    ├── chinkOkHttpUtils -- 网络请求
|    ├── chinkUrlUtils -- url处理
├── chinkUtils-random -- 随机数模块
|    ├── chinkIdGenerateUtils -- 随机数工具（订单编号，串码编号等）
├── chinkUtils-string -- 字符串模块
|    ├── chinkPinYinUtils -- 拼音工具
|    ├── chinkStringUtils -- 字符串工具
├── chinkUtils-tencent -- 腾讯模块
|    ├── chinkTencentMapUtils -- 腾讯地图
├── chinkUtils-wechat -- 微信模块
|    ├── chinkWeChatCouponUtils -- 微信卡券
|    ├── chinkWeChatMemberUtils -- 微信会员卡
|    ├── chinkWeChatCustomerServiceUtils -- 微信客服
|    ├── chinkWeChatEventParseUtils -- 微信事件解析
|    ├── chinkWeChatFansInfoUtils -- 微信粉丝信息
|    ├── chinkWeChatTagUtils -- 微信粉丝标签
|    ├── chinkWeChatMassSendUtils -- 微信消息群发
|    ├── chinkWeChatMaterialUtils -- 微信素材
|    ├── chinkWeChatMenuUtils -- 微信自定义菜单
|    ├── chinkWeChatPassivityUtils -- 微信被动消息回复
|    ├── chinkWeChatJsApiCloseOrderUtils -- 微信公众号支付（订单关闭）
|    ├── chinkWeChatJsApiOrderQueryUtils -- 微信公众号支付（支付查询）
|    ├── chinkWeChatJsApiApplyRefundUtils -- 微信公众号支付（退款申请）
|    ├── chinkWeChatJsApiRefundQueryUtils -- 微信公众号支付（退款查询）
|    ├── chinkWeChatJsApiUnifiedorderUtils -- 微信公众号支付（统一下单）
|    ├── chinkWeChatQrUtils -- 微信二维码
|    ├── chinkWeChatAccessTokenUtils -- 微信安全（accessToken）
|    ├── chinkWeChatFindRedPackUtils -- 微信安全（微信回调地址token验证）
|    ├── chinkWeChatSingnatureUtils -- 微信安全（签名信息）
|    ├── chinkWeChatImageTextStatisticsUtils -- 微信图文分析数据
|    ├── chinkWeChatInterFaceStatisticsUtils -- 微信接口分析数据接口
|    ├── chinkWeChatMessageStatisticsUtils -- 微信消息分析数据接口
|    ├── chinkWeChatUserStatisticsUtils -- 微信用户分析数据接口
|    ├── chinkWeChatTemplateUtils -- 微信模板消息
├── chinkUtils-wechat-mini -- 微信小程序模块
|    ├── chinkWeChatMiniLoginUtils -- 微信小程序登录凭证
|    ├── chinkWeChatMiniCodeUtils -- 微信小程序二维码
|    ├── chinkWeChatMiniContentSecurityUtils -- 微信小程序安全（内容检查）
|    ├── chinkWeChatMiniDecodeUtils -- 微信小程序安全（内容解密）
├── chinkUtils-xml -- xml模块
|    ├── chinkXmlUtils -- xml工具
├──────────────────────────────────────────────────────────────────
```

# 更新日志

https://gitee.com/liuchink/chinkUtils/blob/master/CHANGELOG.MD

# 鸣谢

Hutool（https://www.hutool.cn/）<br>
Joda-Time（https://www.joda.org/）<br>
fastjson（https://github.com/alibaba/fastjson/wiki）<br>
