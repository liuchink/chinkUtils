package com.liuchink.chinkutils.wechat.ai.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import com.liuchink.chinkutils.wechat.common.bean.WeChatCommonResp;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author liuchink
 * @since 2026/8/27 8:33
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class WeChatDrivingOcrResp extends WeChatCommonResp {

    @JSONField(name = "plate_num")
    private String plateNum; // 车牌号码

    @JSONField(name = "vehicle_type")
    private String vehicleType; // 车辆类型

    @JSONField(name = "owner")
    private String owner; // 所有人

    @JSONField(name = "addr")
    private String addr; // 住址

    @JSONField(name = "use_character")
    private String useCharacter; // 使用性质

    @JSONField(name = "model")
    private String model; // 品牌型号

    @JSONField(name = "vin")
    private String vin; // 车辆识别代号

    @JSONField(name = "engine_num")
    private String engineNum; // 发动机号码

    @JSONField(name = "register_date")
    private String registerDate; // 注册日期

    @JSONField(name = "issue_date")
    private String issueDate; // 发证日期

    @JSONField(name = "plate_num_b")
    private String plateNumB; // 车牌号码（背面）

    @JSONField(name = "record")
    private String record; // 号牌

    @JSONField(name = "passengers_num")
    private String passengersNum; // 核定载人数

    @JSONField(name = "total_quality")
    private String totalQuality; // 总质量

    @JSONField(name = "prepare_quality")
    private String prepareQuality; // 整备质量

    @JSONField(name = "overall_size")
    private String overallSize; // 外廓尺寸

    @JSONField(name = "card_position_front")
    private WeChatDrivingOcrCardPosition cardPositionFront; // 卡片正面位置

    @JSONField(name = "card_position_back")
    private WeChatDrivingOcrCardPosition cardPositionBack; // 卡片反面位置

    @JSONField(name = "img_size")
    private WeChatOcrImgSize imgSize; // 图片大小
}