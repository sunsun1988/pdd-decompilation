package com.xunmeng.pinduoduo.wallet.pay.internal.data;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.wallet.common.card.CardInfo;
import java.io.Serializable;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class PayTypeData extends CardInfo implements Serializable {
    @SerializedName("balance")
    public String balance;
    @SerializedName("combine_info")
    public PayCombineInfo combineInfo;
    @SerializedName("display_main_title")
    public String displayMainTitle;
    @SerializedName("display_title")
    public String displayTitle;
    @SerializedName("foreign_cvv_popup_dto")
    public ForeignCvvPopupDto foreignCvvPopupDto;
    @SerializedName("ignore_cvv")
    public int ignoreCvv;
    public boolean notShowSelectedIcon;
    @SerializedName("promotion_map")
    public PayPromotionMap payPromotionMap;
    @SerializedName("pay_type")
    public int payType;
    @SerializedName("promotion")
    public String promotion;
    @SerializedName("promotion_info_list")
    public List<PayPromotionInfo> promotionInfoList;
    @SerializedName("selected")
    public int selected;

    @Override // com.xunmeng.pinduoduo.wallet.common.card.CardInfo
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        PayTypeData payTypeData = (PayTypeData) obj;
        int i = this.payType;
        if (i != payTypeData.payType) {
            return false;
        }
        if (i == 1) {
            String str = this.bindId;
            String str2 = payTypeData.bindId;
            if (str != null) {
                return l.R(str, str2);
            }
            return str2 == null;
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.card.CardInfo
    public String toString() {
        return "PayTypeData{payType=" + this.payType + ", selected=" + this.selected + ", promotion='" + this.promotion + "', balance='" + this.balance + "', notShowSelectedIcon=" + this.notShowSelectedIcon + '}';
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.card.CardInfo
    public int hashCode() {
        return (super.hashCode() * 31) + this.payType;
    }
}
