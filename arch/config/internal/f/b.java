package com.xunmeng.pinduoduo.arch.config.internal.f;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.config.exception.ErrorCode;
import com.xunmeng.pinduoduo.arch.config.i;
import com.xunmeng.pinduoduo.arch.config.internal.UpdateManager;
import com.xunmeng.pinduoduo.arch.config.internal.ab.ABWorker;
import com.xunmeng.pinduoduo.arch.config.internal.abexp.ABExpWorker;
import com.xunmeng.pinduoduo.arch.config.internal.b.h_0;
import com.xunmeng.pinduoduo.arch.config.internal.util.d;
import com.xunmeng.pinduoduo.arch.config.internal.util.m;
import com.xunmeng.pinduoduo.arch.foundation.a.e;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b extends a {
    public UpdateManager.LocalProperty[] r;
    public UpdateManager.LocalProperty[] s;
    public ABExpWorker t;
    public e<UpdateManager> u;
    private ABWorker v;

    private e<UpdateManager> w() {
        return com.xunmeng.pinduoduo.arch.foundation.b.a.b(new e<UpdateManager>() { // from class: com.xunmeng.pinduoduo.arch.config.internal.f.b.1
            @Override // com.xunmeng.pinduoduo.arch.foundation.a.e
            /* renamed from: b */
            public UpdateManager get() {
                ArrayList arrayList = new ArrayList(1);
                UpdateManager.a aVar = new UpdateManager.a(UpdateManager.ResourceType.MONICA) { // from class: com.xunmeng.pinduoduo.arch.config.internal.f.b.1.1
                    @Override // com.xunmeng.pinduoduo.arch.config.internal.UpdateManager.a
                    public void d(UpdateManager.LocalProperty localProperty, String str, String str2) {
                        Logger.logI("PinRC.MainTrigger", "UpdateManager onPropertyChanged trigger updateABExpManual :  " + localProperty.val + " newVal: " + str, "0");
                        if (localProperty == UpdateManager.LocalProperty.UID) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00072nC", "0");
                            b.this.t.l(str);
                            return;
                        }
                        b.this.p(null, null, str2);
                    }
                };
                aVar.f8163a = new HashSet();
                aVar.f8163a.addAll(Arrays.asList(b.this.r));
                aVar.b = new HashSet();
                aVar.b.addAll(Arrays.asList(b.this.s));
                arrayList.add(aVar);
                return new UpdateManager(b.this, arrayList);
            }
        });
    }

    public b(h_0 h_0Var) {
        super(h_0Var);
        this.r = new UpdateManager.LocalProperty[]{UpdateManager.LocalProperty.APP_VERSION, UpdateManager.LocalProperty.ROM_VERSION, UpdateManager.LocalProperty.MONICA_VERSION, UpdateManager.LocalProperty.UID, UpdateManager.LocalProperty.CITY, UpdateManager.LocalProperty.CHANNEL, UpdateManager.LocalProperty.PDD_ID};
        this.s = new UpdateManager.LocalProperty[]{UpdateManager.LocalProperty.UID, UpdateManager.LocalProperty.CITY};
        long currentTimeMillis = System.currentTimeMillis();
        if (com.xunmeng.pinduoduo.arch.config.e.a.v() || com.xunmeng.pinduoduo.arch.config.e.a.w()) {
            this.v = new ABWorker(this);
            this.u = w();
            this.t = new ABExpWorker(this, this.u);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072nD", "0");
            this.u.get().a();
        }
        if (com.xunmeng.pinduoduo.arch.config.e.a.v()) {
            new m().b();
            d.c("main_trigger", System.currentTimeMillis() - currentTimeMillis);
        }
    }

    private boolean x(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        boolean c = com.xunmeng.pinduoduo.arch.foundation.c.c().h().c();
        char charAt = str.charAt(2);
        if (c) {
            if (charAt != '1') {
                return false;
            }
            return true;
        } else if (charAt != '0') {
            return false;
        } else {
            return true;
        }
    }

    @Override // com.xunmeng.pinduoduo.arch.config.internal.c
    public void a(final String str) {
        String str2 = null;
        String f = com.xunmeng.pinduoduo.arch.config.internal.d.b().f("cur_uid", null);
        if (!TextUtils.isEmpty(f)) {
            str2 = f;
        }
        com.xunmeng.pinduoduo.arch.config.internal.d.b().e("cur_uid", str);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072oe\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str, str2, com.xunmeng.pinduoduo.arch.config.internal.d.b().f("cur_uid", "null"));
        if (!com.xunmeng.pinduoduo.arch.foundation.b.e.c(str, str2) && com.xunmeng.pinduoduo.arch.config.e.a.v()) {
            this.v.h(str, str2);
            ThreadPool.getInstance().computeTask(ThreadBiz.BS, "RemoteConfig#onLoggingChanged", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.config.internal.f.b.2
                @Override // java.lang.Runnable
                public void run() {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072o2", "0");
                    if (com.xunmeng.pinduoduo.arch.config.m.d().w()) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072o3\u0005\u0007%s", "0", str);
                        b.this.t.l(str);
                        return;
                    }
                    b.this.u.get().f(str);
                }
            });
        }
    }

    @Override // com.xunmeng.pinduoduo.arch.config.internal.c
    public void b(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072ou", "0");
            i.c(ErrorCode.UpdateExceptionError.code, "pddConfig is empty");
        } else if (!com.xunmeng.pinduoduo.arch.config.e.a.G()) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072oL", "0");
            i.c(ErrorCode.UpdateExceptionError.code, "can not update in other process");
        } else {
            m.f();
            String[] k = l.k(str, ",");
            if (k.length < 3) {
                Logger.logD("PinRC.MainTrigger", "Unexpected receiving version: " + str, "0");
                HashMap hashMap = new HashMap();
                l.I(hashMap, "PDD-CONFIG", str);
                i.e(ErrorCode.UpdateExceptionError.code, "unexpected pddConfig", hashMap);
            } else if (!x(str)) {
                Logger.logD(com.pushsdk.a.d, "\u0005\u00072oY\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(com.xunmeng.pinduoduo.arch.foundation.c.c().h().c()), str);
                HashMap hashMap2 = new HashMap();
                l.I(hashMap2, "PDD-CONFIG", str);
                i.e(ErrorCode.UpdateExceptionError.code, "verifyEnv pddConfig failed", hashMap2);
            } else {
                Logger.logD(com.pushsdk.a.d, "\u0005\u00072pm\u0005\u0007%s", "0", str);
                this.v.g(com.xunmeng.pinduoduo.arch.config.internal.i.c(k[2]), z);
                String str2 = k[1];
                com.xunmeng.pinduoduo.arch.config.internal.a.a().c(str2, z);
                d.i(com.xunmeng.pinduoduo.arch.config.d.a.a().e().cv, str2, false);
                if (k.length < 4) {
                    return;
                }
                long c = com.xunmeng.pinduoduo.arch.config.internal.i.c(k[3]);
                long d = e().d("key_monica_version", 0L);
                this.t.k(c);
                d.j(d, c, true);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.arch.config.internal.f.a
    public void o() {
        if (com.xunmeng.pinduoduo.arch.config.e.a.G()) {
            this.v.f(false, "other");
        }
    }

    @Override // com.xunmeng.pinduoduo.arch.config.internal.f.a
    public void p(List<String> list, Long l, String str) {
        if (com.xunmeng.pinduoduo.arch.config.e.a.G()) {
            this.t.j(list, l, str);
        }
    }

    @Override // com.xunmeng.pinduoduo.arch.config.internal.f.a
    public void q(String str) {
        if (com.xunmeng.pinduoduo.arch.config.e.a.G()) {
            com.xunmeng.pinduoduo.arch.config.internal.a.a().b(str);
        }
    }
}
