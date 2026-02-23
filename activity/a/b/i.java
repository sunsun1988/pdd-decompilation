package com.xunmeng.pinduoduo.activity.a.b;

import android.app.Activity;
import android.content.Context;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.ErrorReportParams;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.LinkedHashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class i {
    private static int b;
    private static int c;
    private static Field d;

    private static void e() {
        b = 2;
        if (!a.m()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071MW", "0");
        } else {
            b = 1;
        }
    }

    private static void f() {
        c = 2;
        try {
            Class<?> cls = Class.forName("com.mediatek.boostfwk.identify.scroll.ScrollIdentify");
            if (a.n()) {
                ITracker.PMMReport().errorReport(new ErrorReportParams.a().o(62800).q(100037).p("found class").F());
            }
            Field declaredField = cls.getDeclaredField("mContext");
            d = declaredField;
            declaredField.setAccessible(true);
            if (Modifier.isStatic(d.getModifiers())) {
                if (a.n()) {
                    ITracker.PMMReport().errorReport(new ErrorReportParams.a().o(62801).q(100037).p("static field").F());
                }
                c = 1;
                Logger.logE(com.pushsdk.a.d, "\u0005\u00071Nf", "0");
                g(cls, true);
                return;
            }
            d = null;
            Logger.logE(com.pushsdk.a.d, "\u0005\u00071Ng", "0");
            g(cls, false);
        } catch (Exception e) {
            Logger.e("ScrollIdentifyLeakUtil", "find class ", e);
        }
    }

    public static void a(Context context) {
        if (b == 0) {
            e();
        }
        if (b == 2) {
            return;
        }
        if (c == 0) {
            f();
        }
        if (c == 2) {
            return;
        }
        try {
            Field field = d;
            if (field != null) {
                Object obj = field.get(null);
                if (obj == context) {
                    Logger.logE("ScrollIdentifyLeakUtil", "equal", "0");
                    field.set(null, null);
                } else if (a.q() && (obj instanceof Activity) && com.xunmeng.pinduoduo.util.a.d((Activity) obj)) {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00071Ns", "0");
                    field.set(null, null);
                } else {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00071Nt", "0");
                }
            } else {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00071Nu", "0");
            }
        } catch (Exception e) {
            Logger.e("ScrollIdentifyLeakUtil", "do fix", e);
        }
    }

    private static String h(Class cls) {
        try {
            Object obj = g.b(Class.class, "dexCache").get(cls);
            if (obj != null) {
                return (String) g.b(obj.getClass(), "location").get(obj);
            }
            return com.pushsdk.a.d;
        } catch (Throwable th) {
            Logger.e("ScrollIdentifyLeakUtil", th);
            return com.pushsdk.a.d;
        }
    }

    private static void g(Class<?> cls, boolean z) {
        if (!a.p()) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        l.I(linkedHashMap, "type", "leakCollect");
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        l.I(linkedHashMap2, "isStaticField", String.valueOf(z));
        l.I(linkedHashMap2, "clzLocation", h(cls));
        ITracker.PMMReport().customReport(new c.a().q(90723L).l(linkedHashMap).n(linkedHashMap2).v());
    }
}
