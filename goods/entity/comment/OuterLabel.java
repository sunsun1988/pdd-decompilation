package com.xunmeng.pinduoduo.goods.entity.comment;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class OuterLabel {
    @SerializedName("name")
    private String name;
    @SerializedName("positive_id")
    private String positiveId;
    @SerializedName(PayChannel.IconContentVO.TYPE_TEXT)
    private String text;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OuterLabel)) {
            return false;
        }
        OuterLabel outerLabel = (OuterLabel) obj;
        String str = this.name;
        if (str == null ? outerLabel.name != null : !l.R(str, outerLabel.name)) {
            return false;
        }
        String str2 = this.text;
        String str3 = outerLabel.text;
        if (str2 != null) {
            return l.R(str2, str3);
        }
        return str3 == null;
    }

    public int hashCode() {
        int i;
        String str = this.name;
        int i2 = 0;
        if (str != null) {
            i = l.i(str);
        } else {
            i = 0;
        }
        int i3 = i * 31;
        String str2 = this.text;
        if (str2 != null) {
            i2 = l.i(str2);
        }
        return i3 + i2;
    }

    public String toString() {
        return "OutLabel{name='" + this.name + "', text='" + this.text + "'}";
    }

    public String getName() {
        return this.name;
    }

    public String getPositiveId() {
        return this.positiveId;
    }

    public String getText() {
        return this.text;
    }
}
