package com.xunmeng.pinduoduo.c_pnet;

import com.xunmeng.basiccomponent.pnet.jni.struct.IDnsResolver;
import com.xunmeng.basiccomponent.pnet.jni.struct.StDnsResult;
import com.xunmeng.core.log.Logger;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class f {
    private static volatile f d;
    private static Class<? extends IDnsResolver> e;

    /* renamed from: a  reason: collision with root package name */
    public IDnsResolver f8902a = new IDnsResolver() { // from class: com.xunmeng.pinduoduo.c_pnet.f.1
        @Override // com.xunmeng.basiccomponent.pnet.jni.struct.IDnsResolver
        public StDnsResult GetHostByName(String str, int i, int i2, HashMap<String, Object> hashMap, int i3) {
            return null;
        }

        @Override // com.xunmeng.basiccomponent.pnet.jni.struct.IDnsResolver
        public void Cancel(int i) {
        }
    };
    private ConcurrentHashMap<String, IDnsResolver> f = new ConcurrentHashMap<>();

    public static f b() {
        if (d == null) {
            synchronized (f.class) {
                if (d == null) {
                    d = new f();
                }
            }
        }
        return d;
    }

    private IDnsResolver g(PnetClientBizType pnetClientBizType) {
        Class<? extends IDnsResolver> cls;
        try {
            if (pnetClientBizType.value().equals(PnetClientBizType.PIC.value()) && (cls = e) != null) {
                IDnsResolver newInstance = cls.newInstance();
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072OP\u0005\u0007%s", "0", e.getName());
                return newInstance;
            }
        } catch (Throwable th) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072OQ\u0005\u0007%s\u0005\u0007%s", "0", pnetClientBizType.value(), com.xunmeng.pinduoduo.aop_defensor.l.r(th));
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072OR\u0005\u0007%s", "0", pnetClientBizType.value());
        return this.f8902a;
    }

    private static void h() {
        e = com.xunmeng.basiccomponent.glide.init.a.b.a.class;
    }

    public IDnsResolver c(PnetClientBizType pnetClientBizType) {
        IDnsResolver iDnsResolver = (IDnsResolver) com.xunmeng.pinduoduo.aop_defensor.l.g(this.f, pnetClientBizType.value());
        if (iDnsResolver != null) {
            return iDnsResolver;
        }
        IDnsResolver g = g(pnetClientBizType);
        com.xunmeng.pinduoduo.aop_defensor.l.J(this.f, pnetClientBizType.value(), g);
        return g;
    }

    private f() {
        i();
    }

    static {
        h();
    }

    private void i() {
    }
}
