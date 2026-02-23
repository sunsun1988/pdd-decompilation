package com.xunmeng.pinduoduo.sa.f;

import android.graphics.Typeface;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.vita.IFetcherListener;
import com.xunmeng.pinduoduo.arch.vita.k;
import com.xunmeng.pinduoduo.sa.f.b;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d implements a {
    private static final ConcurrentHashMap<String, WeakReference<b.c>> e = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, b.c> f = new ConcurrentHashMap<>();

    public b.c d(String str) {
        b.c cVar = new b.c();
        com.xunmeng.pinduoduo.arch.vita.fs.d.a x = k.a().x("com.xunmeng.pinduoduo.android.typefaces");
        if (x == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u0007wj", "0");
            return cVar;
        }
        try {
            File f = x.f(str);
            if (f != null && l.G(f)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u0007wm\u0005\u0007%s\u0005\u0007%s", "0", str, l.H(f));
                Typeface b = com.xunmeng.pinduoduo.sensitive_api.n.a.b(f, "com.xunmeng.pinduoduo.sa.typeface.b_10");
                if (b != Typeface.DEFAULT) {
                    cVar.f20064a = b;
                    cVar.b = l.H(f);
                    l.J(e, str, new WeakReference(cVar));
                    l.J(this.f, str, cVar);
                }
                return cVar;
            }
            Logger.logE(com.pushsdk.a.d, "\u0005\u0007wk\u0005\u0007%s", "0", str);
            return cVar;
        } finally {
            x.k();
        }
    }

    @Override // com.xunmeng.pinduoduo.sa.f.a
    public b.c a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (this.f.containsKey(str)) {
            return (b.c) l.g(this.f, str);
        }
        WeakReference weakReference = (WeakReference) l.g(e, str);
        if (weakReference == null) {
            return null;
        }
        return (b.c) weakReference.get();
    }

    @Override // com.xunmeng.pinduoduo.sa.f.a
    public void b(final String str, final b.InterfaceC0818b interfaceC0818b) {
        if (TextUtils.isEmpty(str)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u0007wc", "0");
            interfaceC0818b.a(null);
            return;
        }
        k.a().m(Collections.singletonList("com.xunmeng.pinduoduo.android.typefaces"), new IFetcherListener() { // from class: com.xunmeng.pinduoduo.sa.f.d.1
            @Override // com.xunmeng.pinduoduo.arch.vita.IFetcherListener
            public void d(String str2, IFetcherListener.UpdateResult updateResult, String str3) {
                if (updateResult == IFetcherListener.UpdateResult.FAIL) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u0007wg", "0");
                    interfaceC0818b.a(null);
                    return;
                }
                interfaceC0818b.a(d.this.d(str));
            }

            @Override // com.xunmeng.pinduoduo.arch.vita.IFetcherListener
            public void e(IFetcherListener.a aVar) {
                com.xunmeng.pinduoduo.arch.vita.c.a(this, aVar);
            }
        }, true);
    }

    @Override // com.xunmeng.pinduoduo.sa.f.a
    public b.c c(String str) {
        return d(str);
    }
}
