package com.xunmeng.pinduoduo.personal_center.entity;

import android.content.res.Configuration;
import android.text.TextUtils;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class g {
    private static Boolean n;
    @SerializedName("third_personal_icons_v2")

    /* renamed from: a  reason: collision with root package name */
    public List<IconConfig> f19183a;
    @SerializedName("second_personal_icons_row1")
    public List<IconConfig> b;
    @SerializedName("second_personal_icons_row2")
    public List<IconConfig> c;
    @SerializedName("module_list_map_v2")
    public c d;
    @SerializedName("intro_v2")
    public IntroInfo e;
    public transient boolean f;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {
        @SerializedName("price_after_coupon")

        /* renamed from: a  reason: collision with root package name */
        public com.xunmeng.pinduoduo.personal_center.entity.c f19184a;
        @SerializedName("goods_img")
        public com.xunmeng.pinduoduo.personal_center.entity.c b;
        @SerializedName("link_url")
        public String c;
        @SerializedName("track_info")
        public JsonObject d;

        public String e() {
            com.xunmeng.pinduoduo.personal_center.entity.c cVar = this.b;
            if (cVar != null) {
                return cVar.e;
            }
            return null;
        }

        public String f() {
            com.xunmeng.pinduoduo.personal_center.entity.c cVar = this.f19184a;
            if (cVar != null) {
                return cVar.b;
            }
            return null;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class b {
        @SerializedName("goods_list")

        /* renamed from: a  reason: collision with root package name */
        public List<a> f19185a;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class c {
        @SerializedName("goods_pic")

        /* renamed from: a  reason: collision with root package name */
        public List<d> f19186a;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class d {
        @SerializedName("module_name")

        /* renamed from: a  reason: collision with root package name */
        public String f19187a;
        @SerializedName("target_app_name")
        public String b;
        @SerializedName("content_data")
        public b c;
    }

    private boolean o() {
        if (n == null) {
            boolean z = true;
            if (!AbTest.isTrue("ab_personal_small_dp_no_4_2_6960", true)) {
                n = false;
                return p.g(false);
            }
            Configuration configuration = (Configuration) com.xunmeng.pinduoduo.arch.foundation.b.f.c(NewBaseApplication.getContext()).h(h.f19188a).h(i.f19189a).j(null);
            if (configuration != null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074m5\u0005\u0007%s", "0", Integer.valueOf(configuration.screenWidthDp));
                if (configuration.screenWidthDp >= 360) {
                    z = false;
                }
                n = Boolean.valueOf(z);
            } else {
                n = false;
            }
        }
        return p.g(n);
    }

    public List<a> g(String str) {
        c cVar = this.d;
        if (cVar != null && cVar.f19186a != null && com.xunmeng.pinduoduo.aop_defensor.l.u(this.d.f19186a) > 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.d.f19186a);
            while (V.hasNext()) {
                d dVar = (d) V.next();
                if (TextUtils.equals(str, dVar.b) && dVar.c != null) {
                    return dVar.c.f19185a;
                }
            }
            return null;
        }
        return null;
    }

    public List<a> h() {
        List<IconConfig> list = this.c;
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) == 2) {
            ArrayList arrayList = new ArrayList();
            List<a> g = g(((IconConfig) com.xunmeng.pinduoduo.aop_defensor.l.y(this.c, 0)).name);
            List<a> g2 = g(((IconConfig) com.xunmeng.pinduoduo.aop_defensor.l.y(this.c, 1)).name);
            if (g != null && com.xunmeng.pinduoduo.aop_defensor.l.u(g) == 2 && g2 != null && com.xunmeng.pinduoduo.aop_defensor.l.u(g2) == 2) {
                arrayList.addAll(g);
                arrayList.addAll(g2);
            }
            return arrayList;
        }
        return null;
    }

    public boolean i() {
        List<IconConfig> list = this.f19183a;
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) >= 5) {
            return true;
        }
        return false;
    }

    public boolean j() {
        List<IconConfig> list = this.b;
        if (list == null || this.c == null) {
            return false;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) == 3 && com.xunmeng.pinduoduo.aop_defensor.l.u(this.c) == 3) {
            return true;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.b) != 4 || com.xunmeng.pinduoduo.aop_defensor.l.u(this.c) != 2 || o()) {
            return false;
        }
        return true;
    }

    public boolean k() {
        List<IconConfig> list = this.b;
        if (list == null || this.c == null || com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 3 || com.xunmeng.pinduoduo.aop_defensor.l.u(this.c) != 3) {
            return false;
        }
        return true;
    }

    public boolean l() {
        List<IconConfig> list = this.b;
        if (list == null || this.c == null || com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 4 || com.xunmeng.pinduoduo.aop_defensor.l.u(this.c) != 2 || o()) {
            return false;
        }
        return true;
    }

    public List<IconConfig> m() {
        ArrayList arrayList = new ArrayList();
        List<IconConfig> list = this.b;
        if (list != null && this.c != null) {
            arrayList.addAll(list);
            arrayList.addAll(this.c);
        }
        return arrayList;
    }
}
