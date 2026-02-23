package com.xunmeng.pinduoduo.goods.entity.comment;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class MerchantQa {
    @SerializedName("cat_cnt_text")
    private String catCntText;
    @SerializedName("question")
    private String question;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MerchantQa)) {
            return false;
        }
        MerchantQa merchantQa = (MerchantQa) obj;
        String str = this.question;
        if (str == null ? merchantQa.question != null : !l.R(str, merchantQa.question)) {
            return false;
        }
        String str2 = this.catCntText;
        String str3 = merchantQa.catCntText;
        if (str2 != null) {
            return l.R(str2, str3);
        }
        return str3 == null;
    }

    public int hashCode() {
        int i;
        String str = this.question;
        int i2 = 0;
        if (str != null) {
            i = l.i(str);
        } else {
            i = 0;
        }
        int i3 = i * 31;
        String str2 = this.catCntText;
        if (str2 != null) {
            i2 = l.i(str2);
        }
        return i3 + i2;
    }

    public String toString() {
        return "MerchantQaList{question='" + this.question + "', catCntText='" + this.catCntText + "'}";
    }

    public String getCatCntText() {
        return this.catCntText;
    }

    public String getQuestion() {
        return this.question;
    }
}
