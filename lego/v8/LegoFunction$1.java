package com.xunmeng.pinduoduo.lego.v8;

import android.arch.lifecycle.DefaultLifecycleObserver;
import android.arch.lifecycle.LifecycleOwner;
import com.tencent.mars.xlog.PLog;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
class LegoFunction$1 implements DefaultLifecycleObserver {
    final /* synthetic */ b this$0;
    final /* synthetic */ LifecycleOwner val$lifecycleOwner;

    /* JADX INFO: Access modifiers changed from: package-private */
    public LegoFunction$1(b bVar, LifecycleOwner lifecycleOwner) {
        this.this$0 = bVar;
        this.val$lifecycleOwner = lifecycleOwner;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$onDestroy$0$LegoFunction$1() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073MY", "0");
        if (this.this$0.f16765a != null) {
            this.this$0.f16765a.bT();
            this.this$0.f16765a = null;
        }
    }

    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
    public void onDestroy(LifecycleOwner lifecycleOwner) {
        this.val$lifecycleOwner.getLifecycle().b(this.this$0.b);
        if (this.this$0.f16765a == null || !this.this$0.f16765a.db()) {
            return;
        }
        long bc = this.this$0.f16765a.bc();
        PLog.logI("LegoV8.Func", "schedule release lego function on page destroy, timeout " + bc, "0");
        com.xunmeng.pinduoduo.lego.a.h("LegoFunction.registerLifeCycleObserver", new Runnable(this) { // from class: com.xunmeng.pinduoduo.lego.v8.a

            /* renamed from: a  reason: collision with root package name */
            private final LegoFunction$1 f16764a;

            @Override // java.lang.Runnable
            public void run() {
                this.f16764a.lambda$onDestroy$0$LegoFunction$1();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16764a = this;
            }
        }, bc);
    }

    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
    public void onCreate(LifecycleOwner lifecycleOwner) {
        android.arch.lifecycle.c.a(this, lifecycleOwner);
    }

    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
    public void onPause(LifecycleOwner lifecycleOwner) {
        android.arch.lifecycle.c.d(this, lifecycleOwner);
    }

    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
    public void onResume(LifecycleOwner lifecycleOwner) {
        android.arch.lifecycle.c.c(this, lifecycleOwner);
    }

    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
    public void onStart(LifecycleOwner lifecycleOwner) {
        android.arch.lifecycle.c.b(this, lifecycleOwner);
    }

    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
    public void onStop(LifecycleOwner lifecycleOwner) {
        android.arch.lifecycle.c.e(this, lifecycleOwner);
    }
}
