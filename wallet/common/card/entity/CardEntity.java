package com.xunmeng.pinduoduo.wallet.common.card.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.q;
import com.xunmeng.pinduoduo.wallet.common.bean.RichTextData;
import com.xunmeng.pinduoduo.wallet.common.util.j;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class CardEntity {
    @SerializedName("bank_code")
    public String bankCode;
    @SerializedName("bank_short")
    public String bankName;
    @SerializedName("bg_clr")
    public String bgClr;
    @SerializedName("button_title")
    public String buttonTitle;
    public transient int cardDistribution;
    @SerializedName("card_element_type")
    public String cardElementType;
    @SerializedName("card_id")
    public String cardId;
    @SerializedName("card_scene")
    public String cardScene;
    @SerializedName("card_type")
    public String cardType;
    @SerializedName("extend")
    public String extend;
    @SerializedName("icon_url")
    public String iconUrl;
    @SerializedName("main_title")
    public RichTextData mainTitle;
    public transient String securityCode;
    @SerializedName("sub_title")
    public RichTextData subTitle;
    @SerializedName("supplement_remind_msg")
    public String supplementRemindMsg;
    public transient String validity;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CardEntity cardEntity = (CardEntity) obj;
        return q.a(this.cardId, cardEntity.cardId) && q.a(this.cardType, cardEntity.cardType) && q.a(this.bankCode, cardEntity.bankCode);
    }

    public int hashCode() {
        return q.c(this.cardId, this.cardType, this.bankCode);
    }

    public static boolean needCreditInput(CardEntity cardEntity) {
        if (cardEntity != null && l.R("1", cardEntity.cardElementType)) {
            return true;
        }
        return false;
    }

    public String getCardTypeName() {
        return com.xunmeng.pinduoduo.wallet.common.a.a.b(com.xunmeng.pinduoduo.basekit.commonutil.b.a(this.cardType), com.xunmeng.pinduoduo.basekit.commonutil.b.a(this.cardScene));
    }

    public boolean isForeignCard() {
        return l.R("1", this.cardScene);
    }

    public String toString() {
        return "CardEntity{cardId='" + j.b(this.cardId, 4) + "', cardType='" + this.cardType + "', bankName='" + this.bankName + "', bankCode='" + this.bankCode + "'}";
    }
}
