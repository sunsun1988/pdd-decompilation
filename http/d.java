package com.xunmeng.pinduoduo.http;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.net_logger.a.a;
import okhttp3.af;
import okhttp3.ah;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class d {
    private static c c;
    private static Class<? extends c> d;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final d f16388a = new d(null);
    }

    /* JADX WARN: Finally extract failed */
    private d() {
        c cVar;
        try {
            if (c == null) {
                try {
                    Class<? extends c> cls = d;
                    if (cls != null) {
                        c newInstance = cls.newInstance();
                        c = newInstance;
                        if (newInstance != null) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00073H6", "0");
                        } else {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00073Ht", "0");
                        }
                    } else {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Hu", "0");
                    }
                } catch (Exception e) {
                    Logger.logI("OkNetLogHolder", e.toString(), "0");
                    if (c == null) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Hv", "0");
                        cVar = new c() { // from class: com.xunmeng.pinduoduo.http.d.1
                            @Override // com.xunmeng.pinduoduo.http.c
                            public void a(long j, af afVar, ah ahVar) {
                            }
                        };
                    }
                }
                if (c == null) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073Hv", "0");
                    cVar = new c() { // from class: com.xunmeng.pinduoduo.http.d.1
                        @Override // com.xunmeng.pinduoduo.http.c
                        public void a(long j, af afVar, ah ahVar) {
                        }
                    };
                    c = cVar;
                }
            } else {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073Ij", "0");
            }
            f();
        } catch (Throwable th) {
            if (c == null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073Hv", "0");
                c = new c() { // from class: com.xunmeng.pinduoduo.http.d.1
                    @Override // com.xunmeng.pinduoduo.http.c
                    public void a(long j, af afVar, ah ahVar) {
                    }
                };
            }
            throw th;
        }
    }

    private static void e() {
        d = a.C0750a.class;
    }

    /* synthetic */ d(AnonymousClass1 anonymousClass1) {
        this();
        f();
    }

    static {
        e();
    }

    public static d a() {
        return a.f16388a;
    }

    private void f() {
    }

    public c b() {
        return c;
    }
}
