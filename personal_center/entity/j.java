package com.xunmeng.pinduoduo.personal_center.entity;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class j {
    @SerializedName("fav_bubble")

    /* renamed from: a  reason: collision with root package name */
    public List<e> f19190a;
    @SerializedName("banner")
    public List<d> b;
    @SerializedName("top_bar")
    public List<com.xunmeng.pinduoduo.personal_center.couponBar.b> c;
    @SerializedName("top_card_dy")
    public List<d> d;

    public com.xunmeng.pinduoduo.personal_center.couponBar.b e(String str) {
        List<com.xunmeng.pinduoduo.personal_center.couponBar.b> list = this.c;
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.c);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.personal_center.couponBar.b bVar = (com.xunmeng.pinduoduo.personal_center.couponBar.b) V.next();
                if (bVar != null && TextUtils.equals(str, bVar.f19164a)) {
                    return bVar;
                }
            }
            return null;
        }
        return null;
    }
}
