package com.xunmeng.pinduoduo.arch.config.internal.b;

import android.app.Application;
import android.app.PddActivityThread;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Parcelable;
import com.xunmeng.pinduoduo.arch.config.e.b;
import com.xunmeng.pinduoduo.arch.config.internal.e;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class h_0 {

    /* renamed from: a  reason: collision with root package name */
    public final String f8197a;
    private final e e;
    private final Application f;

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public interface a_0 extends Parcelable, com.xunmeng.pinduoduo.arch.foundation.a.a<e> {
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    class b_0 extends BroadcastReceiver {
        b_0() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null) {
                try {
                    a_0 a_0Var = (a_0) intent.getParcelableExtra("extra:event_consumer");
                    if (a_0Var != null) {
                        h_0.this.d(a_0Var);
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    public void c(a_0 a_0Var) {
        b.b(new Intent().setAction(this.f8197a).setPackage(PddActivityThread.currentPackageName()).putExtra("extra:event_consumer", a_0Var));
    }

    public void d(a_0 a_0Var) {
        a_0Var.a(this.e);
    }

    public h_0(e eVar, Application application) {
        this.e = eVar;
        this.f = application;
        this.f8197a = application.getPackageName() + ".remote_config";
        b();
    }

    void b() {
        ThreadPool.getInstance().computeTask(ThreadBiz.BS, "RemoteConfig#registerReceiver", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.config.internal.b.h_0.1
            @Override // java.lang.Runnable
            public void run() {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction(h_0.this.f8197a);
                b.a(new b_0(), intentFilter);
            }
        });
    }
}
