package com.xunmeng.pinduoduo.comment.model;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class h {
    @SerializedName("success")

    /* renamed from: a  reason: collision with root package name */
    public boolean f13666a;
    @SerializedName(Consts.ERRPR_CODE)
    public int b;
    @SerializedName("result")
    public c c;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {
        @SerializedName("materials")

        /* renamed from: a  reason: collision with root package name */
        public List<b> f13667a;
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class b {
        @SerializedName("id")

        /* renamed from: a  reason: collision with root package name */
        public String f13668a;
        @SerializedName("tab_id")
        public String b;
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class c {
        @SerializedName("effect_list")

        /* renamed from: a  reason: collision with root package name */
        public List<a> f13669a;
    }

    public b d() {
        c cVar = this.c;
        if (cVar == null || cVar.f13669a == null || this.c.f13669a.isEmpty() || l.y(this.c.f13669a, 0) == null) {
            return null;
        }
        a aVar = (a) l.y(this.c.f13669a, 0);
        if (aVar.f13667a != null && !aVar.f13667a.isEmpty()) {
            return (b) l.y(aVar.f13667a, 0);
        }
        return null;
    }

    public b e() {
        c cVar = this.c;
        if (cVar != null && cVar.f13669a != null && !this.c.f13669a.isEmpty() && l.u(this.c.f13669a) >= 2 && l.y(this.c.f13669a, 1) != null) {
            a aVar = (a) l.y(this.c.f13669a, 1);
            if (aVar.f13667a != null && !aVar.f13667a.isEmpty()) {
                return (b) l.y(aVar.f13667a, 0);
            }
        }
        return null;
    }
}
