package com.xunmeng.pinduoduo.wallet.pay.internal.data;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import com.xunmeng.pinduoduo.wallet.common.card.entity.CardTypeStatus;
import java.io.Serializable;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class InstallmentBank implements Serializable {
    @SerializedName("bank_code")
    public String bankCode;
    @SerializedName("bank_short")
    public String bankShort;
    @SerializedName("card_type_list")
    public List<CardTypeStatus> cardTypeStatus;
    @SerializedName("display_msg")
    public String displayMsg;
    @SerializedName(PayChannel.IconContentVO.TYPE_ICON)
    public String icon;
    @SerializedName("max_free_installment_msg")
    public String maxFreeInstallmentMsg;
    @SerializedName("promotion_msg_list")
    public List<String> promotionMsgList;
    @SerializedName("support_one_key_bind")
    public boolean supportFastBind;
    @SerializedName("support_flag")
    private String supportFlag;

    public boolean isSupported() {
        return l.R("1", this.supportFlag);
    }

    public String toString() {
        return "InstallmentBank{bankCode='" + this.bankCode + "', bankShort='" + this.bankShort + "', supportFlag='" + this.supportFlag + "'}";
    }
}
