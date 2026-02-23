package com.xunmeng.pinduoduo.util;

import android.content.Context;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class ImString {
    private static boolean IM_STRING_ENABLE = true;
    private static volatile ag sProxy;

    public static synchronized String get(int i) {
        String string;
        synchronized (ImString.class) {
            string = getString(i);
        }
        return string;
    }

    private static ag getProxy() {
        if (sProxy == null) {
            synchronized (ImString.class) {
                if (sProxy == null) {
                    sProxy = new u();
                }
            }
        }
        return sProxy;
    }

    public static synchronized String getString(int i) {
        String d;
        synchronized (ImString.class) {
            d = getProxy().d(i);
        }
        return d;
    }

    public static synchronized String getString(String str) {
        String f;
        synchronized (ImString.class) {
            f = getProxy().f(str);
        }
        return f;
    }

    public static synchronized void init() {
        synchronized (ImString.class) {
            getProxy().b();
        }
    }

    public static synchronized void initDynamic(String str) throws Exception {
        synchronized (ImString.class) {
            getProxy().c(str);
        }
    }

    public static void attach(Context context) {
        getProxy().a(context);
    }

    public static String format(int i, Object... objArr) {
        return getString(i, objArr);
    }

    public static String getString(int i, Object... objArr) {
        return getProxy().e(i, objArr);
    }

    public static String getStringForAop(Object obj, int i) {
        return getString(i);
    }

    public static String getStringForAop(Object obj, int i, Object... objArr) {
        return getString(i, objArr);
    }

    public static boolean isImStringEnable() {
        return IM_STRING_ENABLE;
    }

    public static void setImStringEnable(boolean z) {
        IM_STRING_ENABLE = z;
    }
}
