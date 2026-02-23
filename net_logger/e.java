package com.xunmeng.pinduoduo.net_logger;

import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e {
    private static Class<? extends a> g;
    private static a h;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void c(com.xunmeng.pinduoduo.net_logger.b bVar);

        void d(com.xunmeng.pinduoduo.net_logger.a aVar);

        boolean e();

        String f();

        int g();
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    private static final class b {

        /* renamed from: a  reason: collision with root package name */
        public static final e f18333a = new e(null);
    }

    private static void i() {
        g = com.xunmeng.pinduoduo.o.a.class;
    }

    public boolean b() {
        a aVar = h;
        if (aVar != null) {
            return aVar.e();
        }
        return false;
    }

    public String c() {
        a aVar = h;
        if (aVar == null) {
            return null;
        }
        return aVar.f();
    }

    public void d(com.xunmeng.pinduoduo.net_logger.b bVar) {
        a aVar = h;
        if (aVar != null) {
            aVar.c(bVar);
        }
    }

    public void e(com.xunmeng.pinduoduo.net_logger.a aVar) {
        a aVar2 = h;
        if (aVar2 != null) {
            aVar2.d(aVar);
        }
    }

    public int f() {
        a aVar = h;
        if (aVar != null) {
            return aVar.g();
        }
        return 0;
    }

    private e() {
        if (h == null) {
            try {
                Class<? extends a> cls = g;
                if (cls != null) {
                    a newInstance = cls.newInstance();
                    h = newInstance;
                    if (newInstance != null) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074br", "0");
                    } else {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074bs", "0");
                    }
                } else {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074bt", "0");
                }
            } catch (Exception e) {
                Logger.logI("NetLog.StatusManager", e.toString(), "0");
            }
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074bS", "0");
        }
        j();
    }

    /* synthetic */ e(AnonymousClass1 anonymousClass1) {
        this();
        j();
    }

    static {
        i();
    }

    public static e a() {
        return b.f18333a;
    }

    private void j() {
    }
}
