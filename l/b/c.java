package com.xunmeng.pinduoduo.l.b;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c implements d {
    private void b(com.xunmeng.pinduoduo.l.d.b bVar, Throwable th) {
        com.xunmeng.pinduoduo.l.c.c(th);
        if (!TextUtils.isEmpty(bVar.f)) {
            com.xunmeng.pinduoduo.l.c.e(bVar.f);
        }
        if (bVar.e) {
            com.xunmeng.pinduoduo.l.c.a(th);
        }
        if (bVar.g) {
            com.xunmeng.pinduoduo.l.c.f();
        }
        if (bVar.h != null && bVar.h.f16734a) {
            com.xunmeng.pinduoduo.l.c.g(bVar.h, bVar.e);
        }
    }

    @Override // com.xunmeng.pinduoduo.l.b.d
    public boolean a(Thread thread, Throwable th) {
        if (com.xunmeng.pinduoduo.l.e.a().c()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072Gs", "0");
            return false;
        }
        com.xunmeng.pinduoduo.l.d.b d = com.xunmeng.pinduoduo.l.e.a().d(th);
        if (d != null) {
            b(d, th);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072GX\u0005\u0007%s", "0", d);
            return true;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072H2", "0");
        return false;
    }
}
