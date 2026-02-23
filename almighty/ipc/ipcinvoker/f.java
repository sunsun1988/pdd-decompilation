package com.xunmeng.pinduoduo.almighty.ipc.ipcinvoker;

import android.app.Application;
import android.content.Context;
import cc.suitalk.ipcinvoker.q;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class f implements cc.suitalk.ipcinvoker.b.f {
    public static com.android.efix.a c;

    @Override // cc.suitalk.ipcinvoker.b.f
    public Context a() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 20154);
        if (c2.f1422a) {
            return (Context) c2.b;
        }
        Context context = NewBaseApplication.getContext();
        if (context == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00071RV", "0");
            Application d = cc.suitalk.ipcinvoker.e.d();
            if (d == null) {
                if (!q.b()) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00071RW", "0");
                } else {
                    throw new IllegalStateException("IPCInvokeLogic.getApplicationContext() got null.");
                }
            }
            return d;
        }
        return context;
    }

    @Override // cc.suitalk.ipcinvoker.b.f
    public cc.suitalk.ipcinvoker.b.e b() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 20156);
        if (c2.f1422a) {
            return (cc.suitalk.ipcinvoker.b.e) c2.b;
        }
        cc.suitalk.ipcinvoker.tools.d.b("IPCInvoker.IPCInvokerInitPuppetImpl", "getInitDelegate", new Object[0]);
        return new a();
    }
}
