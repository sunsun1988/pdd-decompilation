package com.xunmeng.pinduoduo.arch.foundation.internal;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.xunmeng.pinduoduo.arch.foundation.a;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class u implements Application.ActivityLifecycleCallbacks {
    private int c = 0;
    private final List<a.InterfaceC0459a> d;
    private com.xunmeng.pinduoduo.arch.foundation.e e;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        int i = this.c + 1;
        this.c = i;
        if (i == 1) {
            if (this.e == null) {
                this.e = com.xunmeng.pinduoduo.arch.foundation.c.c().g();
            }
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.d);
            while (V.hasNext()) {
                final a.InterfaceC0459a interfaceC0459a = (a.InterfaceC0459a) V.next();
                if (interfaceC0459a != null) {
                    this.e.c().post(new Runnable(interfaceC0459a) { // from class: com.xunmeng.pinduoduo.arch.foundation.internal.v

                        /* renamed from: a  reason: collision with root package name */
                        private final a.InterfaceC0459a f8325a;

                        @Override // java.lang.Runnable
                        public void run() {
                            this.f8325a.a(true);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f8325a = interfaceC0459a;
                        }
                    });
                }
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        int i = this.c - 1;
        this.c = i;
        if (i == 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.d);
            while (V.hasNext()) {
                a.InterfaceC0459a interfaceC0459a = (a.InterfaceC0459a) V.next();
                if (interfaceC0459a != null) {
                    interfaceC0459a.a(false);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public u(List<a.InterfaceC0459a> list) {
        this.d = list;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int a() {
        return this.c;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
    }
}
