package com.xunmeng.pinduoduo.activity.a.a;

import android.app.Activity;
import android.text.TextUtils;
import android.view.Window;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c {
    private static boolean d;
    private static Field e;
    private static Field f;
    private static Field g;
    private static Field h;
    private static boolean i;
    private static Field j;
    private static Field k;

    public static b a() {
        if (d) {
            return null;
        }
        try {
            if (e == null) {
                e = com.xunmeng.pinduoduo.activity.a.b.g.a("com.mediatek.boostfwk.identify.scroll.ScrollIdentify", "mContext");
            }
        } catch (Throwable th) {
            Logger.e("LeakFixes.SICompat", "get context error", th);
            d = true;
        }
        if (Modifier.isStatic(e.getModifiers())) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071Mz", "0");
            return new b(null, e);
        }
        if (f == null) {
            f = com.xunmeng.pinduoduo.activity.a.b.g.a("com.mediatek.boostfwk.identify.scroll.ScrollIdentify", "sInstance");
        }
        Object obj = f.get(null);
        if (obj != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071N4", "0");
            return new b(obj, e);
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071NJ", "0");
        return null;
    }

    public static b b() {
        if (i) {
            return null;
        }
        try {
            if (g == null) {
                g = com.xunmeng.pinduoduo.activity.a.b.g.a("com.mediatek.boostfwk.identify.scroll.ScrollIdentify", "scrollerLock");
            }
            Object obj = g.get(null);
            if (obj != null && TextUtils.equals(obj.getClass().getName(), "android.widget.OverScroller$SplineOverScroller")) {
                if (h == null) {
                    h = com.xunmeng.pinduoduo.activity.a.b.g.a("android.widget.OverScroller$SplineOverScroller", "mContext");
                }
                return new b(obj, h);
            }
        } catch (Throwable th) {
            Logger.e("LeakFixes.SICompat", th);
            i = true;
        }
        return null;
    }

    public static void c(b bVar) {
        if (!RomOsUtil.c() || !com.xunmeng.pinduoduo.activity.a.b.a.u() || bVar == null) {
            return;
        }
        try {
            Object a2 = bVar.a();
            if (a2 != null && TextUtils.equals("com.android.internal.policy.DecorContext", a2.getClass().getName())) {
                if (j == null) {
                    j = com.xunmeng.pinduoduo.activity.a.b.g.b(a2.getClass(), "mPhoneWindow");
                }
                Object obj = j.get(a2);
                if (obj != null) {
                    if (k == null) {
                        k = com.xunmeng.pinduoduo.activity.a.b.g.b(Window.class, "mContext");
                    }
                    Object obj2 = k.get(obj);
                    if ((obj2 instanceof Activity) && com.xunmeng.pinduoduo.util.a.d((Activity) obj2)) {
                        bVar.b();
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00071Oq", "0");
                    }
                }
            }
        } catch (Throwable th) {
            Logger.e("LeakFixes.SICompat", th);
        }
    }
}
