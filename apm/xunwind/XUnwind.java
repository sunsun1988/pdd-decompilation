package com.xunmeng.pinduoduo.apm.xunwind;

import com.android.efix.d;
import com.android.efix.e;
import com.xunmeng.pinduoduo.dynamic_so.aa;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class XUnwind {
    private static final int allThreads = -2;
    private static final int currentProcess = -1;
    private static final int currentThread = -1;
    public static com.android.efix.a efixTag;
    private static boolean initialized;

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public interface a {
        void d(String str) throws Throwable;
    }

    private static String get(int i, int i2, String str) {
        e c = d.c(new Object[]{new Integer(i), new Integer(i2), str}, null, efixTag, true, 3320);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (!initialized) {
            return null;
        }
        return nativeGet(i, i2, str);
    }

    public static String getLocalThread(int i) {
        e c = d.c(new Object[]{new Integer(i)}, null, efixTag, true, 3325);
        if (c.f1422a) {
            return (String) c.b;
        }
        return get(-1, i, null);
    }

    public static String getLocalThread(int i, String str) {
        e c = d.c(new Object[]{new Integer(i), str}, null, efixTag, true, 3322);
        if (c.f1422a) {
            return (String) c.b;
        }
        return get(-1, i, str);
    }

    private static native void nativeDump(int i, int i2, int i3, String str);

    private static native String nativeGet(int i, int i2, String str);

    private static native void nativeLog(int i, int i2, String str, int i3, String str2);

    public static synchronized void init(a aVar) throws Throwable {
        synchronized (XUnwind.class) {
            if (d.c(new Object[]{aVar}, null, efixTag, true, 3315).f1422a) {
                return;
            }
            if (initialized) {
                return;
            }
            if (aVar == null) {
                aa.a("xunwind");
            } else {
                aVar.d("xunwind");
            }
            initialized = true;
        }
    }
}
