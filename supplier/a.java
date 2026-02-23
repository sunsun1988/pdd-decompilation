package com.xunmeng.pinduoduo.supplier;

import android.content.Context;
import android.os.Process;
import android.os.SystemClock;
import com.android.efix.e;
import com.xunmeng.pinduoduo.oaid.proxy.BaseApplication;
import com.xunmeng.pinduoduo.oaid.proxy.DeprecatedAb;
import com.xunmeng.pinduoduo.oaid.proxy.Logger;
import com.xunmeng.pinduoduo.oaid.proxy.MMKVCompat;
import com.xunmeng.pinduoduo.oaid.proxy.RuntimeInfo;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f22727a;
    private String f;
    private b g;
    private int h;
    private long i;
    private Context j;
    private AtomicBoolean k;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.supplier.a$a  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    public static class C0893a {

        /* renamed from: a  reason: collision with root package name */
        public static final a f22729a = new a();
    }

    public void c(Context context) {
        if (com.android.efix.d.c(new Object[]{context}, this, f22727a, false, 15469).f1422a) {
            return;
        }
        if (this.j == null) {
            this.j = context;
        }
        if (RuntimeInfo.instance().isTitanProcess() && !DeprecatedAb.instance().isFlowControl("ab_ut_titain_init_oaid_5920", true)) {
            Logger.i(this.f, "not hit ab, do not init for titan");
        } else if (this.k.compareAndSet(false, true) && this.g != null) {
            Logger.i(this.f, "init supplier");
            this.g.b(context);
        }
    }

    public String d() {
        e c = com.android.efix.d.c(new Object[0], this, f22727a, false, 15470);
        if (c.f1422a) {
            return (String) c.b;
        }
        Logger.i(this.f, "get oaid");
        if (Process.myPid() == this.h) {
            b bVar = this.g;
            if (bVar == null) {
                return null;
            }
            return bVar.d();
        }
        return MMKVCompat.module("identifier", true).getString("OAID");
    }

    public String e() {
        e c = com.android.efix.d.c(new Object[0], this, f22727a, false, 15471);
        if (c.f1422a) {
            return (String) c.b;
        }
        Logger.i(this.f, "get oaid sync");
        if (Process.myPid() == this.h) {
            if (this.g == null) {
                return null;
            }
            if (this.k.compareAndSet(false, true)) {
                Logger.i(this.f, "init supplier");
                Context context = this.j;
                if (context != null) {
                    this.g.b(context);
                } else {
                    Logger.i(this.f, "context is null");
                    return com.pushsdk.a.d;
                }
            }
            String d = this.g.d();
            if (d == null) {
                if (SystemClock.elapsedRealtime() - this.i <= 5000) {
                    for (long j = 5000; j > 0; j -= 500) {
                        if (this.g.h()) {
                            break;
                        }
                        Thread.sleep(500L);
                        String d2 = this.g.d();
                        if (d2 != null) {
                            return d2;
                        }
                    }
                    return this.g.d();
                }
                return d;
            }
            return d;
        }
        return MMKVCompat.module("identifier", true).getString("OAID");
    }

    private a() {
        this.f = "Identifier";
        this.k = new AtomicBoolean(false);
        Logger.i(this.f, "new identifier");
        this.i = SystemClock.elapsedRealtime();
        this.h = Process.myPid();
        this.g = d.b();
        this.j = BaseApplication.getContext();
    }

    public static a b() {
        return C0893a.f22729a;
    }
}
