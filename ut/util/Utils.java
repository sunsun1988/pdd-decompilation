package com.xunmeng.pinduoduo.ut.util;

import android.app.Activity;
import android.content.Context;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class Utils {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f25182a = null;
    public static boolean b = false;
    private static boolean j = true;

    public static String c() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f25182a, true, 23936);
        if (c.f1422a) {
            return (String) c.b;
        }
        return com.xunmeng.pinduoduo.basekit.f.a.a().b();
    }

    public static boolean d() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f25182a, true, 23937);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.basekit.f.a.a().c();
    }

    public static void e(String str) {
        if (com.android.efix.d.c(new Object[]{str}, null, f25182a, true, 23938).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap(1);
        l.I(hashMap, "key_event", str);
        f(hashMap);
    }

    public static boolean g(Activity activity, boolean z) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{activity, new Byte(z ? (byte) 1 : (byte) 0)}, null, f25182a, true, 23939);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (j) {
            j = false;
            if (!z && com.xunmeng.pinduoduo.e.e.a("ab_ut_recreate_5580", true, true) && com.xunmeng.pinduoduo.sensitive_api.e.b.d()) {
                Logger.logI("UT.Utils", "need recreate ut! activity: " + activity.getClass().getName(), "0");
                b = true;
                return true;
            }
        }
        return z;
    }

    public static void h() {
        j = false;
    }

    public static String i(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, f25182a, true, 23940);
        if (c.f1422a) {
            return (String) c.b;
        }
        byte[] b2 = com.xunmeng.pinduoduo.basekit.commonutil.a.b(str);
        if (b2 == null) {
            return com.pushsdk.a.d;
        }
        return new String(b2);
    }

    public static synchronized boolean hitSpng(Context context) {
        synchronized (Utils.class) {
        }
        return false;
    }

    public static void f(Map<String, String> map) {
    }
}
