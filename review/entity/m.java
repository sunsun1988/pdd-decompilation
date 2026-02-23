package com.xunmeng.pinduoduo.review.entity;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class m {
    @SerializedName("theme_id")

    /* renamed from: a  reason: collision with root package name */
    public String f19787a;
    @SerializedName("theme_name")
    public String b;
    @SerializedName("link_url")
    public String c;
    @SerializedName("iconfont")
    public int d;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        m mVar = (m) obj;
        String str = this.f19787a;
        if (str == null ? mVar.f19787a != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str, mVar.f19787a)) {
            return false;
        }
        String str2 = this.b;
        if (str2 == null ? mVar.b != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str2, mVar.b)) {
            return false;
        }
        String str3 = this.c;
        String str4 = mVar.c;
        if (str3 != null) {
            return com.xunmeng.pinduoduo.aop_defensor.l.R(str3, str4);
        }
        return str4 == null;
    }

    public int hashCode() {
        int i;
        int i2;
        String str = this.f19787a;
        int i3 = 0;
        if (str != null) {
            i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
        } else {
            i = 0;
        }
        int i4 = i * 31;
        String str2 = this.b;
        if (str2 != null) {
            i2 = com.xunmeng.pinduoduo.aop_defensor.l.i(str2);
        } else {
            i2 = 0;
        }
        int i5 = (i4 + i2) * 31;
        String str3 = this.c;
        if (str3 != null) {
            i3 = com.xunmeng.pinduoduo.aop_defensor.l.i(str3);
        }
        return i5 + i3;
    }
}
