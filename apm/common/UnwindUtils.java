package com.xunmeng.pinduoduo.apm.common;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class UnwindUtils {
    static Callback callback;
    public static com.android.efix.a efixTag;

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public interface Callback {
        String getLocalThread(int i, String str);
    }

    public static String getLocalThread(int i, String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i), str}, null, efixTag, true, 20199);
        if (c.f1422a) {
            return (String) c.b;
        }
        Callback callback2 = callback;
        if (callback2 == null) {
            return null;
        }
        return callback2.getLocalThread(i, str);
    }

    public static boolean isReady() {
        if (callback != null) {
            return true;
        }
        return false;
    }

    public static void init(Callback callback2) {
        callback = callback2;
    }
}
