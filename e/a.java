package com.xunmeng.pinduoduo.e;

import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f14372a;
    private static Class<b> c;
    private static volatile b d;

    public static synchronized b b() {
        synchronized (a.class) {
            try {
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
            if (d != null) {
                return d;
            }
            Class<b> cls = c;
            if (cls != null) {
                d = cls.newInstance();
            }
            if (d == null) {
                d = new C0614a();
            }
            return d;
        }
    }

    private static void e() {
        c = com.xunmeng.pinduoduo.g.b.class;
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.e.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static class C0614a implements b {
        @Override // com.xunmeng.pinduoduo.e.b
        public boolean a() {
            return false;
        }
    }

    static {
        e();
    }
}
