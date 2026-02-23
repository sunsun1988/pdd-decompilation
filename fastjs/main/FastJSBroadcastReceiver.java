package com.xunmeng.pinduoduo.fastjs.main;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.fastjs.utils.p;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class FastJSBroadcastReceiver extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public static long f14918a;

    @Override // android.content.BroadcastReceiver
    public void onReceive(final Context context, Intent intent) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073pE\u0005\u0007%s", "0", intent.getAction());
        p.a("FastJSBroadcastReceiver#onReceive", new Runnable(this, context) { // from class: com.xunmeng.pinduoduo.fastjs.main.e

            /* renamed from: a  reason: collision with root package name */
            private final FastJSBroadcastReceiver f14925a;
            private final Context b;

            @Override // java.lang.Runnable
            public void run() {
                this.f14925a.c(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14925a = this;
                this.b = context;
            }
        });
    }

    private void d(Boolean bool) {
        String str;
        HashMap hashMap = new HashMap();
        if (com.xunmeng.pinduoduo.aop_defensor.p.g(bool)) {
            str = "1";
        } else {
            str = "0";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "need_send_broadcast", str);
        ITracker.PMMReport().customReport(new c.a().q(91354L).l(hashMap).o(null).p(null).v());
    }

    public static void b(Context context) {
        f14918a = SystemClock.elapsedRealtime();
        Intent intent = new Intent("com.xunmeng.pinduoduo.uno.WEBVIEW_KERNEL_INIT_COMPLETE");
        intent.setPackage(com.xunmeng.pinduoduo.aop_defensor.l.F(context));
        com.xunmeng.pinduoduo.sa.aop.a.a(context, intent, "com.xunmeng.pinduoduo.fastjs.main.FastJSBroadcastReceiver#a");
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073pU", "0");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(Context context) {
        boolean x = com.xunmeng.pinduoduo.arch.config.m.j().x("ab_send_broadcast_after_webview_kernel_init", false);
        d(Boolean.valueOf(x));
        boolean tryInit = FastJS.tryInit(context);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073pV\u0005\u0007%b", "0", Boolean.valueOf(tryInit));
        if (x && tryInit && com.xunmeng.pinduoduo.fastjs.utils.j.a() && !FastJS.isMecoCoreInitialized()) {
            FastJS.sendBroadcast = true;
        } else {
            b(context);
        }
    }
}
