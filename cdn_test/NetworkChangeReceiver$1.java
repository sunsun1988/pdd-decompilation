package com.xunmeng.pinduoduo.cdn_test;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class NetworkChangeReceiver$1 extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ g f8940a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public NetworkChangeReceiver$1(g gVar) {
        this.f8940a = gVar;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(final Context context, Intent intent) {
        if (context != null && com.xunmeng.pinduoduo.aop_defensor.l.R("android.net.conn.CONNECTIVITY_CHANGE", intent.getAction())) {
            ThreadPool.getInstance().getMainHandler(ThreadBiz.ACT).postDelayed("NetworkChangeReceiver#onReceive", new Runnable(this, context) { // from class: com.xunmeng.pinduoduo.cdn_test.h

                /* renamed from: a  reason: collision with root package name */
                private final NetworkChangeReceiver$1 f8948a;
                private final Context b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f8948a.b(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f8948a = this;
                    this.b = context;
                }
            }, 500L);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void b(Context context) {
        com.xunmeng.basiccomponent.connectivity.a.f.b();
        int i = this.f8940a.f8947a;
        this.f8940a.f8947a = com.xunmeng.basiccomponent.connectivity.a.f.f(context);
        Logger.logD("Pdd.NetworkChangeReceiver", "onNetwork changed:  type: " + this.f8940a.f8947a, "0");
        if (i != this.f8940a.f8947a) {
            this.f8940a.b.a(this.f8940a.f8947a);
        }
    }
}
