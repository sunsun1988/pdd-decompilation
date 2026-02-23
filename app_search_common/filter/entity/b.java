package com.xunmeng.pinduoduo.app_search_common.filter.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.basekit.util.q;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    @SerializedName("id")

    /* renamed from: a  reason: collision with root package name */
    public String f7795a;
    @Deprecated
    public transient boolean b;
    @SerializedName(PayChannel.IconContentVO.TYPE_TEXT)
    public PromotionTextEntity c;
    @SerializedName("is_selected")
    public boolean d;
    @SerializedName("value")
    public String e;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.b == bVar.b && this.d == bVar.d && q.a(this.f7795a, bVar.f7795a) && q.a(this.c, bVar.c) && q.a(this.e, bVar.e);
    }

    public int hashCode() {
        return q.c(this.f7795a, Boolean.valueOf(this.b), this.c, Boolean.valueOf(this.d), this.e);
    }

    public String f() {
        String str = this.f7795a;
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }
}
