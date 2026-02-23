package com.xunmeng.pinduoduo.lego.v8.c;

import android.os.MessageQueue;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.lego.v8.utils.k;
import org.json.JSONArray;
import xmg.mobilebase.lego.c_m2.VMState;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    int f16773a;
    int b;
    public com.xunmeng.pinduoduo.lego.v8.c.a<VMState> c;
    public volatile boolean d;
    private Runnable j;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final c f16776a = new c();
    }

    public Runnable g() {
        this.d = true;
        if (this.j == null) {
            this.j = new Runnable() { // from class: com.xunmeng.pinduoduo.lego.v8.c.c.1
                @Override // java.lang.Runnable
                public void run() {
                    if (c.this.c != null) {
                        int e = c.this.c.e();
                        for (int i = 0; i < e; i++) {
                            c.this.c.a(new VMState());
                        }
                        c.this.d = false;
                    }
                    PLog.logD(com.pushsdk.a.d, "\u0005\u00073N4", "0");
                }
            };
        }
        return this.j;
    }

    private void k(boolean z) {
        com.xunmeng.pinduoduo.lego.v8.c.a<VMState> aVar;
        if (!this.d && (aVar = this.c) != null && aVar.d()) {
            l(z, g());
        }
    }

    private void l(boolean z, final Runnable runnable) {
        if (z) {
            com.xunmeng.pinduoduo.lego.a.e(new MessageQueue.IdleHandler() { // from class: com.xunmeng.pinduoduo.lego.v8.c.c.2
                @Override // android.os.MessageQueue.IdleHandler
                public boolean queueIdle() {
                    c.this.h(runnable);
                    return false;
                }
            });
        } else {
            h(runnable);
        }
    }

    public void e(String str) {
        try {
            if (!"-1".equals(str)) {
                JSONArray jSONArray = new JSONArray(str);
                this.f16773a = jSONArray.optInt(0, this.f16773a);
                this.b = jSONArray.optInt(1, this.b);
            }
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
        this.c = new com.xunmeng.pinduoduo.lego.v8.c.a<>(this.f16773a, this.b);
    }

    private c() {
        this.f16773a = 8;
        this.b = 3;
    }

    public VMState i(com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        VMState vMState;
        long a2 = k.a();
        com.xunmeng.pinduoduo.lego.v8.c.a<VMState> aVar = this.c;
        if (aVar != null) {
            vMState = aVar.b();
        } else {
            vMState = null;
        }
        cVar.f = k.a() - a2;
        if (vMState != null) {
            vMState.initWithContext(cVar);
            long a3 = k.a();
            k(true);
            cVar.g = k.a() - a3;
            return vMState;
        }
        return new VMState(cVar);
    }

    public void h(Runnable runnable) {
        com.xunmeng.pinduoduo.lego.a.d(runnable);
    }

    public static c f() {
        return a.f16776a;
    }
}
