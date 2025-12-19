package com.liuchink.chinkutils.xml;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import com.thoughtworks.xstream.annotations.XStreamImplicit;
import lombok.Data;

import java.util.List;

// Root 根节点
@Data
@XStreamAlias("Root")
public class SettlementRoot {
    @XStreamAlias("SttlCntNb")
    private String sttlCntNb;

    @XStreamAlias("DebitCntAmt")
    private String debitCntAmt;

    @XStreamAlias("CreditCntAmt")
    private String creditCntAmt;

    @XStreamAlias("SttlList")
    private SttlList sttlList;

    // Getters and Setters (省略，实际使用时建议加上)
}

@Data
@XStreamAlias("SttlList")
class SttlList {
    @XStreamImplicit(itemFieldName = "SttlInf")
    private List<SttlInf> sttlInfList;

    // Getter/Setter
}

@Data
@XStreamAlias("SttlInf")
class SttlInf {
    @XStreamAlias("SttlReptFlg")
    private String sttlReptFlg;

    @XStreamAlias("SttlDCFlg")
    private String sttlDCFlg;

    @XStreamAlias("SttlAmt")
    private String sttlAmt;

    @XStreamAlias("BatchList")
    private BatchList batchList;

    // Getter/Setter
}

@Data
@XStreamAlias("BatchList")
class BatchList {
    @XStreamImplicit(itemFieldName = "BatchInf")
    private List<BatchInf> batchInfList;

    // Getter/Setter
}

@Data
@XStreamAlias("BatchInf")
class BatchInf {
    @XStreamAlias("BatchId")
    private String batchId;

    @XStreamAlias("BatchDCFlg")
    private String batchDCFlg;

    @XStreamAlias("BatchNetAmt")
    private String batchNetAmt;

    @XStreamAlias("SubItemList")
    private SubItemList subItemList;

    // Getter/Setter
}

@Data
@XStreamAlias("SubItemList")
class SubItemList {
    @XStreamImplicit(itemFieldName = "SubItemInf")
    private List<String> subItemInfList; // 保留原始字符串

    // Getter/Setter
}