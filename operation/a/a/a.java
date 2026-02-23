package com.xunmeng.pinduoduo.operation.a.a;

import android.os.Handler;
import android.os.SystemClock;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class a implements Runnable {
    private Handler i;
    private int j;
    private volatile int k = 0;

    /* renamed from: a  reason: collision with root package name */
    final Object f18619a = new Object();

    public boolean e() {
        synchronized (this.f18619a) {
            if (this.k == 2) {
                return false;
            }
            d(2);
            Handler handler = this.i;
            if (handler != null) {
                handler.removeCallbacksAndMessages(this);
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void f() {
        synchronized (this.f18619a) {
            if (this.k != 1) {
                return;
            }
            run();
            Handler handler = this.i;
            if (handler != null) {
                handler.post(new Runnable(this) { // from class: com.xunmeng.pinduoduo.operation.a.a.b

                    /* renamed from: a  reason: collision with root package name */
                    private final a f18620a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f18620a.h();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f18620a = this;
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h() {
        this.i.postAtTime(new Runnable(this) { // from class: com.xunmeng.pinduoduo.operation.a.a.c

            /* renamed from: a  reason: collision with root package name */
            private final a f18621a;

            @Override // java.lang.Runnable
            public void run() {
                this.f18621a.f();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f18621a = this;
            }
        }, this, this.j + SystemClock.uptimeMillis());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(Handler handler) {
        this.i = handler;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(int i) {
        this.j = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(int i) {
        this.k = i;
    }

    public int g() {
        return this.k;
    }
}
