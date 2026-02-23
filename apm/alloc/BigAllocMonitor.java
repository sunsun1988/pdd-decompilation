package com.xunmeng.pinduoduo.apm.alloc;

import com.xunmeng.pinduoduo.apm.alloc.a.a;
import com.xunmeng.pinduoduo.apm.alloc.a.b;
import com.xunmeng.pinduoduo.apm.common.utils.h;
import com.xunmeng.pinduoduo.shook.ShadowHook;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class BigAllocMonitor {
    private static BigAllocMonitor e = new BigAllocMonitor();
    private a f;
    private volatile boolean g = false;
    private volatile boolean h = false;

    private native void nativeSetThreshold(long j);

    private native boolean nativeStart();

    private native void nativeStop();

    public synchronized boolean b(final b bVar, long j) {
        if (this.g) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.BigAllocMonitor", "iBigAllocPluginCallback is null or has started, return!");
            return false;
        } else if (!com.xunmeng.pinduoduo.apm.g.a.a()) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.BigAllocMonitor", "XDL init failed! return!");
            return false;
        } else if (!bVar.b("BigAllocMonitor")) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.BigAllocMonitor", "BigAllocMonitor not ready, return!");
            return false;
        } else if (!bVar.b("shadowhook")) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.BigAllocMonitor", "shadowhook not ready, return!");
            return false;
        } else if (ShadowHook.e(new ShadowHook.b().a(new ShadowHook.c() { // from class: com.xunmeng.pinduoduo.apm.alloc.BigAllocMonitor.1
            @Override // com.xunmeng.pinduoduo.shook.ShadowHook.c
            public void c(String str) {
                bVar.a(str);
            }
        }).b(ShadowHook.Mode.UNIQUE).c()) != 0) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.BigAllocMonitor", "shadowHook init failed! return!");
            return false;
        } else if (!bVar.a("BigAllocMonitor")) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.BigAllocMonitor", "BigAllocMonitor load failed! return!");
            return false;
        } else {
            nativeSetThreshold(j);
            boolean nativeStart = nativeStart();
            this.g = true;
            com.xunmeng.pinduoduo.apm.common.b.a("Papm.BigAllocMonitor", "BigAllocMonitor start");
            return nativeStart;
        }
    }

    public synchronized void d() {
        if (this.h) {
            com.xunmeng.pinduoduo.apm.common.b.a("Papm.BigAllocMonitor", "has stopped, return!");
            return;
        }
        nativeStop();
        this.h = true;
    }

    public static void bigAllocCallback(int i) {
        h.a("bigAllocCallback: " + i);
        a aVar = e.f;
        if (aVar != null) {
            aVar.a(i);
        }
    }

    public static BigAllocMonitor a() {
        return e;
    }

    public void c(a aVar) {
        this.f = aVar;
    }
}
