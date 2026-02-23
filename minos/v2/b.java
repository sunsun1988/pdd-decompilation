package com.xunmeng.pinduoduo.minos.v2;

import com.xunmeng.core.log.Logger;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b {
    private static Class<? extends c> h;
    private static volatile c i;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        Map<String, String> a();
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.minos.v2.b$b  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public interface InterfaceC0737b {

        /* compiled from: Pdd */
        /* renamed from: com.xunmeng.pinduoduo.minos.v2.b$b$a */
        /* loaded from: classes5.dex */
        public interface a {
            void a(boolean z);
        }

        boolean a();

        void b(a aVar);

        void c(a aVar);
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface c {
        void a();

        InterfaceC0737b b();

        Map<String, Class<? extends com.xunmeng.pinduoduo.minos.v2.task.a>> c();

        d d();

        boolean e();

        void f(com.xunmeng.pinduoduo.minos.v2.a<Boolean> aVar);

        void g(String str, Map<String, String> map, Map<String, String> map2, Map<String, Float> map3, Map<String, Long> map4);

        a h();

        com.xunmeng.pinduoduo.minos.v2.d i();

        e m();

        g n();
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface d {
        void b(long j, Map<String, String> map, Map<String, String> map2, Map<String, Float> map3, Map<String, Long> map4);

        void c(int i, int i2, String str, String str2, Map<String, String> map);
    }

    public static c a() {
        if (i == null) {
            if (h == null) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u000740x", "0");
                return null;
            }
            synchronized (c.class) {
                if (i == null) {
                    try {
                        c newInstance = h.newInstance();
                        i = newInstance;
                        newInstance.a();
                    } catch (Exception e) {
                        Logger.e("Minos", "error when instance provider", e);
                        if (com.aimi.android.common.build.a.f883a) {
                            throw new RuntimeException(e);
                        }
                    }
                }
            }
        }
        return i;
    }

    private static void j() {
        h = com.xunmeng.pinduoduo.minos.a.class;
    }

    public static void b() {
        c a2 = a();
        if (a2 == null) {
            return;
        }
        a2.i().b();
    }

    public static void c(boolean z) {
        c a2 = a();
        if (a2 == null) {
            return;
        }
        a2.m().a(z);
    }

    public static int d(String str) {
        c a2 = a();
        if (a2 == null) {
            return -1;
        }
        return a2.n().b(str);
    }

    public static Float e(String str) {
        c a2 = a();
        if (a2 == null) {
            return null;
        }
        return a2.n().c(str);
    }

    public static LowEnd f(String str) {
        c a2 = a();
        if (a2 == null) {
            return LowEnd.Unknown;
        }
        return a2.n().a(str);
    }

    public static Map<String, String> g() {
        c a2 = a();
        if (a2 == null) {
            return new HashMap();
        }
        return a2.h().a();
    }

    static {
        j();
    }
}
