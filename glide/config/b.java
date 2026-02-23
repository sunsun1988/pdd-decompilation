package com.xunmeng.pinduoduo.glide.config;

import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    private static volatile b f;
    private com.xunmeng.pinduoduo.glide.config.b.a g;

    static b a() {
        if (f == null) {
            f = new b();
        }
        return f;
    }

    private static com.xunmeng.pinduoduo.glide.config.b.a i() {
        Class<? extends com.xunmeng.pinduoduo.glide.config.b.a> cls = com.xunmeng.pinduoduo.glide.e.d.c;
        if (cls != null) {
            try {
                return cls.newInstance();
            } catch (Exception e) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073xb\u0005\u0007%s\u0005\u0007%s", "0", cls.toString(), e.toString());
                return null;
            }
        }
        return null;
    }

    public static String b() {
        return h().e().a();
    }

    public static String c() {
        return h().e().b();
    }

    public static String d() {
        return h().e().c();
    }

    public static String e() {
        return h().e().d();
    }

    private static com.xunmeng.pinduoduo.glide.config.b.a h() {
        com.xunmeng.pinduoduo.glide.config.b.a aVar = a().g;
        if (aVar == null) {
            aVar = i();
            a().g = aVar;
        }
        if (aVar == null) {
            return new com.xunmeng.pinduoduo.glide.config.b.b();
        }
        return aVar;
    }

    private b() {
    }
}
