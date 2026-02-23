package com.xunmeng.pinduoduo.sku.n;

import android.text.TextUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class u {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f20978a = null;
    public static int b = 10001;
    public static int c = 10002;
    public static int d = 10003;
    public static int e = 10004;
    public static int f = 10005;
    public static int g = 10006;
    public static int h = 10007;
    public static int i = 10008;
    public static int j = 10009;
    public static int k = 10010;
    public static int l = 10011;
    public static int m = 90000;
    public static int n = 90001;
    public static int o = 90004;
    public static int p = 90005;
    public static int q = 90006;
    public static int r = 800001;
    public static int s = 800002;
    public static int t = 800003;
    public static int u = 800004;
    public static int v = 800005;

    public static void A(int i2, int i3, String str, String str2, Map<String, String> map) {
        int i4 = 0;
        if (com.android.efix.d.c(new Object[]{new Integer(i2), new Integer(i3), str, str2, map}, null, f20978a, true, 12204).f1422a || !com.xunmeng.pinduoduo.sku_service.util.a.s()) {
            return;
        }
        HashMap hashMap = new HashMap(6);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "msg", str);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "checkout_type", i2 + com.pushsdk.a.d);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "checkout_code", i3 + com.pushsdk.a.d);
        if (map != null) {
            i4 = com.xunmeng.pinduoduo.aop_defensor.l.M(map) * 2;
        }
        HashMap hashMap2 = new HashMap(i4 + 2);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "msg_details", str2);
        if (map != null) {
            hashMap2.putAll(map);
        }
        ITracker.PMMReport().customReport(new c.a().q(91553L).l(hashMap).n(hashMap2).v());
    }

    public static void B(int i2, boolean z, long j2) {
        String str;
        if (com.android.efix.d.c(new Object[]{new Integer(i2), new Byte(z ? (byte) 1 : (byte) 0), new Long(j2)}, null, f20978a, true, 12208).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap(4);
        com.xunmeng.core.track.api.b b2 = ITracker.error().e(com.xunmeng.pinduoduo.basekit.commonutil.b.a("30025")).d(e).c(NewBaseApplication.getContext()).f("render init cost time").b(true);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "init_times", String.valueOf(i2));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "cost_time", String.valueOf(j2));
        if (z) {
            str = "1";
        } else {
            str = "0";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "enable_timeout", str);
        b2.g(hashMap);
        b2.l();
    }

    public static void C(HttpError httpError, boolean z) {
        int i2;
        String str;
        String str2;
        if (com.android.efix.d.c(new Object[]{httpError, new Byte(z ? (byte) 1 : (byte) 0)}, null, f20978a, true, 12209).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap(4);
        if (httpError != null) {
            i2 = httpError.getError_code();
        } else {
            i2 = -1;
        }
        if (httpError != null) {
            str = httpError.getError_msg();
        } else {
            str = com.pushsdk.a.d;
        }
        com.xunmeng.core.track.api.b b2 = ITracker.error().e(com.xunmeng.pinduoduo.basekit.commonutil.b.a("30025")).d(g).c(NewBaseApplication.getContext()).f("morgan refresh failed").b(true);
        if (!TextUtils.isEmpty(str)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "http_error_msg", str);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "http_error_code", String.valueOf(i2));
            if (z) {
                str2 = "true";
            } else {
                str2 = "false";
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "is_degrade", str2);
            b2.g(hashMap);
        }
        b2.l();
    }

    public static void D(Map<String, String> map) {
        if (com.android.efix.d.c(new Object[]{map}, null, f20978a, true, 12212).f1422a) {
            return;
        }
        com.xunmeng.core.track.api.b b2 = ITracker.error().e(com.xunmeng.pinduoduo.basekit.commonutil.b.a("30025")).d(m).c(NewBaseApplication.getContext()).f("image size error").b(true);
        if (map != null) {
            b2.g(map);
        }
        b2.l();
    }

    public static void E() {
        if (com.android.efix.d.c(new Object[0], null, f20978a, true, 12215).f1422a) {
            return;
        }
        ITracker.error().e(com.xunmeng.pinduoduo.basekit.commonutil.b.a("30025")).d(n).c(NewBaseApplication.getContext()).f("not PayBiz to Pay").b(true).l();
    }

    public static void F(String str, int i2, String str2) {
        if (com.android.efix.d.c(new Object[]{str, new Integer(i2), str2}, null, f20978a, true, 12217).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap(4);
        com.xunmeng.core.track.api.b b2 = ITracker.error().e(com.xunmeng.pinduoduo.basekit.commonutil.b.a("30025")).d(j).c(NewBaseApplication.getContext()).f("lego error").b(true);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "name", str);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, Consts.ERRPR_CODE, String.valueOf(i2));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, Consts.ERROR_MSG, str2);
        b2.g(hashMap);
        b2.l();
    }

    public static void G(JsonElement jsonElement) {
        String str = null;
        if (com.android.efix.d.c(new Object[]{jsonElement}, null, f20978a, true, 12223).f1422a) {
            return;
        }
        try {
            str = ((JsonObject) jsonElement).getAsJsonPrimitive("create_order_token").getAsString();
        } catch (Exception e2) {
            Logger.e("SkuReportUtils", e2);
        }
        HashMap hashMap = new HashMap(4);
        com.xunmeng.core.track.api.b b2 = ITracker.error().e(com.xunmeng.pinduoduo.basekit.commonutil.b.a("30025")).d(o).c(NewBaseApplication.getContext()).f("duoduoPayError").b(true);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "create_order_taken", str);
        b2.g(hashMap);
        b2.l();
    }

    public static void H(JsonElement jsonElement) {
        String str = null;
        if (com.android.efix.d.c(new Object[]{jsonElement}, null, f20978a, true, 12225).f1422a) {
            return;
        }
        try {
            str = ((JsonObject) jsonElement).getAsJsonPrimitive("create_order_token").getAsString();
        } catch (Exception e2) {
            Logger.e("SkuReportUtils", e2);
        }
        HashMap hashMap = new HashMap(4);
        com.xunmeng.core.track.api.b b2 = ITracker.error().e(com.xunmeng.pinduoduo.basekit.commonutil.b.a("30025")).d(p).c(NewBaseApplication.getContext()).f("UnKnowPromotionError").b(true);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "create_order_taken", str);
        b2.g(hashMap);
        b2.l();
    }

    public static void I(int i2) {
        if (com.android.efix.d.c(new Object[]{new Integer(i2)}, null, f20978a, true, 12228).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap(4);
        com.xunmeng.core.track.api.b b2 = ITracker.error().e(com.xunmeng.pinduoduo.basekit.commonutil.b.a("30025")).d(k).c(NewBaseApplication.getContext()).f("create order morgan loading").b(true);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "front_action", String.valueOf(i2));
        b2.g(hashMap);
        b2.l();
    }

    public static void J(long j2, String str) {
        if (com.android.efix.d.c(new Object[]{new Long(j2), str}, null, f20978a, true, 12230).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap(4);
        com.xunmeng.core.track.api.b b2 = ITracker.error().e(com.xunmeng.pinduoduo.basekit.commonutil.b.a("30025")).d(k).c(NewBaseApplication.getContext()).f("create order morgan result").b(true);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "result", str);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "diff", String.valueOf(j2));
        b2.g(hashMap);
        b2.l();
    }

    public static void K(String str) {
        if (com.android.efix.d.c(new Object[]{str}, null, f20978a, true, 12235).f1422a) {
            return;
        }
        if (!com.xunmeng.pinduoduo.sku.a.a.j()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074W0", "0");
            return;
        }
        Logger.logE("SkuReportUtils", str, "0");
        HashMap hashMap = new HashMap(4);
        com.xunmeng.core.track.api.b b2 = ITracker.error().e(com.xunmeng.pinduoduo.basekit.commonutil.b.a("30025")).d(q).c(NewBaseApplication.getContext()).f("runtime error").b(true);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "error_info", str);
        b2.g(hashMap);
        b2.l();
    }

    public static void L(String str, String str2) {
        if (com.android.efix.d.c(new Object[]{str, str2}, null, f20978a, true, 12237).f1422a) {
            return;
        }
        if (!com.xunmeng.pinduoduo.sku.a.a.j()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074W0", "0");
            return;
        }
        HashMap hashMap = new HashMap(4);
        com.xunmeng.core.track.api.b b2 = ITracker.error().e(com.xunmeng.pinduoduo.basekit.commonutil.b.a("30025")).d(90007).c(NewBaseApplication.getContext()).f("preloadRequestNotEqual").b(true);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "params", str);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "pre_params", str2);
        b2.g(hashMap);
        b2.l();
    }

    private static int M(int i2) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{new Integer(i2)}, null, f20978a, true, 12199);
        if (c2.f1422a) {
            return ((Integer) c2.b).intValue();
        }
        if (com.xunmeng.pinduoduo.sku_service.util.a.h()) {
            if (JSONFormatUtils.fromJson2List(com.xunmeng.pinduoduo.sku.a.c.e(), Integer.TYPE).contains(Integer.valueOf(i2))) {
                return r;
            }
            return s;
        }
        return b;
    }

    public static void w(HttpError httpError, String str, String str2) {
        int i2;
        if (com.android.efix.d.c(new Object[]{httpError, str, str2}, null, f20978a, true, 12195).f1422a) {
            return;
        }
        int i3 = -1;
        if (httpError != null) {
            i2 = httpError.getError_code();
        } else {
            i2 = -1;
        }
        A(1, i2, str, str2, null);
        HashMap hashMap = new HashMap(4);
        if (httpError != null) {
            i3 = httpError.getError_code();
        }
        com.xunmeng.core.track.api.b b2 = ITracker.error().e(com.xunmeng.pinduoduo.basekit.commonutil.b.a("30025")).d(M(i3)).c(NewBaseApplication.getContext()).k("checkout_code", String.valueOf(i3)).f(str).b(true);
        if (!TextUtils.isEmpty(str2)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "msg_details", str2);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "sku_checkout_code", String.valueOf(i3));
            b2.g(hashMap);
        }
        b2.l();
    }

    public static void x(int i2, String str, boolean z, Map<String, String> map) {
        String str2;
        if (com.android.efix.d.c(new Object[]{new Integer(i2), str, new Byte(z ? (byte) 1 : (byte) 0), map}, null, f20978a, true, 12200).f1422a) {
            return;
        }
        A(2, i2, str, com.pushsdk.a.d, map);
        HashMap hashMap = new HashMap(4);
        com.xunmeng.core.track.api.b b2 = ITracker.error().e(com.xunmeng.pinduoduo.basekit.commonutil.b.a("30025")).d(c).c(NewBaseApplication.getContext()).f("failureCheckout").b(true);
        if (!TextUtils.isEmpty(str)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "msg_details", str);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "sku_checkout_code", String.valueOf(i2));
            if (z) {
                str2 = "1";
            } else {
                str2 = "0";
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "order_created", str2);
            if (map != null) {
                hashMap.putAll(map);
            }
            b2.g(hashMap);
        }
        b2.l();
    }

    public static void y(int i2, String str) {
        if (com.android.efix.d.c(new Object[]{new Integer(i2), str}, null, f20978a, true, 12202).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap(4);
        com.xunmeng.core.track.api.b b2 = ITracker.error().e(com.xunmeng.pinduoduo.basekit.commonutil.b.a("30025")).d(d).c(NewBaseApplication.getContext()).f("render init failed").b(true);
        if (!TextUtils.isEmpty(str)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "msg_details", str);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "sku_checkout_code", String.valueOf(i2));
            b2.g(hashMap);
        }
        b2.l();
    }

    public static void z(int i2, String str) {
        if (com.android.efix.d.c(new Object[]{new Integer(i2), str}, null, f20978a, true, 12203).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap(4);
        com.xunmeng.core.track.api.b b2 = ITracker.error().e(com.xunmeng.pinduoduo.basekit.commonutil.b.a("30025")).d(h).c(NewBaseApplication.getContext()).f("pin group render init failed").b(true);
        if (!TextUtils.isEmpty(str)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "msg_details", str);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "sku_checkout_code", String.valueOf(i2));
            b2.g(hashMap);
        }
        b2.l();
    }
}
