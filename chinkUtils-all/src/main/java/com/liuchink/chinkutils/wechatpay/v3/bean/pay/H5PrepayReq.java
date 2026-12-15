package com.liuchink.chinkutils.wechatpay.v3.bean.pay;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;

import java.util.List;

@Data
public class H5PrepayReq {
    @JSONField(name = "appid")
    public String appid;

    @JSONField(name = "mchid")
    public String mchid;

    @JSONField(name = "description")
    public String description;

    @JSONField(name = "out_trade_no")
    public String outTradeNo;

    @JSONField(name = "time_expire")
    public String timeExpire;

    @JSONField(name = "attach")
    public String attach;

    @JSONField(name = "notify_url")
    public String notifyUrl;

    @JSONField(name = "goods_tag")
    public String goodsTag;

    @JSONField(name = "support_fapiao")
    public Boolean supportFapiao;

    @JSONField(name = "amount")
    public CommonAmountInfo amount;

    @JSONField(name = "detail")
    public CouponInfo detail;

    @JSONField(name = "scene_info")
    public H5ReqSceneInfo sceneInfo;

    @JSONField(name = "settle_info")
    public SettleInfo settleInfo;

    public static class CommonAmountInfo {
        @JSONField(name = "total")
        public Long total;

        @JSONField(name = "currency")
        public String currency;
    }

    public static class CouponInfo {
        @JSONField(name = "cost_price")
        public Long costPrice;

        @JSONField(name = "invoice_id")
        public String invoiceId;

        @JSONField(name = "goods_detail")
        public List<GoodsDetail> goodsDetail;
    }

    public static class H5ReqSceneInfo {
        @JSONField(name = "payer_client_ip")
        public String payerClientIp;

        @JSONField(name = "device_id")
        public String deviceId;

        @JSONField(name = "store_info")
        public StoreInfo storeInfo;

        @JSONField(name = "h5_info")
        public H5Info h5Info;
    }

    public static class SettleInfo {
        @JSONField(name = "profit_sharing")
        public Boolean profitSharing;
    }

    public static class GoodsDetail {
        @JSONField(name = "merchant_goods_id")
        public String merchantGoodsId;

        @JSONField(name = "wechatpay_goods_id")
        public String wechatpayGoodsId;

        @JSONField(name = "goods_name")
        public String goodsName;

        @JSONField(name = "quantity")
        public Long quantity;

        @JSONField(name = "unit_price")
        public Long unitPrice;
    }

    public static class StoreInfo {
        @JSONField(name = "id")
        public String id;

        @JSONField(name = "name")
        public String name;

        @JSONField(name = "area_code")
        public String areaCode;

        @JSONField(name = "address")
        public String address;
    }

    public static class H5Info {
        @JSONField(name = "type")
        public String type;

        @JSONField(name = "app_name")
        public String appName;

        @JSONField(name = "app_url")
        public String appUrl;

        @JSONField(name = "bundle_id")
        public String bundleId;

        @JSONField(name = "package_name")
        public String packageName;
    }
}
