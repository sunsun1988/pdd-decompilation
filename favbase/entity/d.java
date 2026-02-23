package com.xunmeng.pinduoduo.favbase.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d {
    @SerializedName("opt_id")

    /* renamed from: a  reason: collision with root package name */
    public String f15060a;
    @SerializedName("opt_type")
    public String b;
    @SerializedName("opt_name")
    public String c;
    @SerializedName("tag_series")
    public String d;
    public transient boolean e;

    public static boolean g(d dVar) {
        return dVar != null && com.xunmeng.pinduoduo.aop_defensor.l.R("all", dVar.b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        return com.xunmeng.pinduoduo.basekit.util.q.a(this.f15060a, dVar.f15060a) && com.xunmeng.pinduoduo.basekit.util.q.a(this.b, dVar.b);
    }

    public int hashCode() {
        return com.xunmeng.pinduoduo.basekit.util.q.c(this.f15060a, this.b);
    }

    public static d f() {
        d dVar = new d();
        dVar.c = ImString.getStringForAop(NewBaseApplication.getContext(), R.string.app_favorite_all_fav_goods);
        dVar.b = "all";
        dVar.f15060a = "0";
        return dVar;
    }
}
