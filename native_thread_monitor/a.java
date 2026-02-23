package com.xunmeng.pinduoduo.native_thread_monitor;

import android.content.Context;
import android.util.Pair;
import com.bytedance.android.bytehook.ByteHook;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.apm.f.a;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a implements com.xunmeng.pinduoduo.threadhelper.b {
    private static final AtomicBoolean h = new AtomicBoolean(false);

    @Override // com.xunmeng.pinduoduo.threadhelper.b
    public void a(final Context context) {
        if (h.getAndSet(true)) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000746i", "0");
        if (ByteHook.c() != 0) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000746j", "0");
        } else if (!com.xunmeng.pinduoduo.apm.f.a.a(new a.InterfaceC0367a() { // from class: com.xunmeng.pinduoduo.native_thread_monitor.a.1
            @Override // com.xunmeng.pinduoduo.apm.f.a.InterfaceC0367a
            public boolean a(String str) {
                return b.a(context, str);
            }
        })) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000746k", "0");
        } else {
            PThreadMonitor.a(context);
        }
    }

    @Override // com.xunmeng.pinduoduo.threadhelper.b
    public List<Pair<Long, String>> b(int i) {
        return PThreadMonitor.b(i);
    }

    @Override // com.xunmeng.pinduoduo.threadhelper.b
    public List<String> c(int i) {
        return PThreadMonitor.c(i);
    }

    @Override // com.xunmeng.pinduoduo.threadhelper.b
    public String d(int i) {
        return PThreadMonitor.d(i);
    }

    @Override // com.xunmeng.pinduoduo.threadhelper.b
    public List<String> e(int i) {
        return PThreadMonitor.e(i);
    }

    @Override // com.xunmeng.pinduoduo.threadhelper.b
    public void g() {
        PThreadMonitor.g();
    }

    @Override // com.xunmeng.pinduoduo.threadhelper.b
    public void f(int i) {
        PThreadMonitor.f(i);
    }
}
