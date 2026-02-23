package com.xunmeng.pinduoduo.net_logger.b;

import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    private static Class<? extends a> d;

    /* renamed from: a  reason: collision with root package name */
    public a f18323a;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void a();

        com.xunmeng.pinduoduo.net_logger.b.a b();
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.net_logger.b.b$b  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    private static final class C0751b {

        /* renamed from: a  reason: collision with root package name */
        public static final b f18324a = new b();
    }

    public com.xunmeng.pinduoduo.net_logger.b.a c() {
        a aVar = this.f18323a;
        if (aVar != null) {
            return aVar.b();
        }
        return null;
    }

    private b() {
        if (this.f18323a == null) {
            try {
                Class<? extends a> cls = d;
                if (cls != null) {
                    a newInstance = cls.newInstance();
                    this.f18323a = newInstance;
                    if (newInstance != null) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074bV", "0");
                    } else {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074cr", "0");
                    }
                } else {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074d0", "0");
                }
                return;
            } catch (Exception e) {
                Logger.logI("NetLog.ATM", e.toString(), "0");
                return;
            }
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074dv", "0");
    }

    public static b b() {
        return C0751b.f18324a;
    }
}
