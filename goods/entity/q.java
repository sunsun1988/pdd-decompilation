package com.xunmeng.pinduoduo.goods.entity;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class q {
    @SerializedName(BaseFragment.EXTRA_KEY_PUSH_URL)

    /* renamed from: a  reason: collision with root package name */
    public String f15826a;
    @SerializedName("gif_url")
    public String b;
    @SerializedName("click_url")
    public String c;
    @SerializedName("width")
    public int d;
    @SerializedName("height")
    public int e;
    @SerializedName("click_notice")
    public String f;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        if (this.d != qVar.d || this.e != qVar.e) {
            return false;
        }
        String str = this.f15826a;
        if (str == null ? qVar.f15826a != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str, qVar.f15826a)) {
            return false;
        }
        String str2 = this.c;
        if (str2 == null ? qVar.c != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str2, qVar.c)) {
            return false;
        }
        String str3 = this.f;
        String str4 = qVar.f;
        if (str3 != null) {
            return com.xunmeng.pinduoduo.aop_defensor.l.R(str3, str4);
        }
        return str4 == null;
    }

    public static boolean g(q qVar) {
        if (qVar != null && !TextUtils.isEmpty(qVar.f15826a) && qVar.e > 0 && qVar.d > 0) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2;
        String str = this.f15826a;
        int i3 = 0;
        if (str != null) {
            i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
        } else {
            i = 0;
        }
        int i4 = i * 31;
        String str2 = this.c;
        if (str2 != null) {
            i2 = com.xunmeng.pinduoduo.aop_defensor.l.i(str2);
        } else {
            i2 = 0;
        }
        int i5 = (((((i4 + i2) * 31) + this.d) * 31) + this.e) * 31;
        String str3 = this.f;
        if (str3 != null) {
            i3 = com.xunmeng.pinduoduo.aop_defensor.l.i(str3);
        }
        return i5 + i3;
    }
}
