package com.xunmeng.pinduoduo.home.base.f;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    Runnable f16349a;
    private boolean g;
    private final ArrayList<WeakReference<InterfaceC0677a>> h;
    private boolean i;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.home.base.f.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public interface InterfaceC0677a {
        void f(boolean z);
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    private static class b {

        /* renamed from: a  reason: collision with root package name */
        public static a f16350a = new a();
    }

    private InterfaceC0677a k(int i) {
        if (i >= 0 && i <= l.v(this.h)) {
            if (l.z(this.h, i) != null) {
                return (InterfaceC0677a) ((WeakReference) l.z(this.h, i)).get();
            }
            return null;
        }
        PLog.logE("PddHome.HomeLifeObservable", "getIHomeLifeObserver: ArrayIndexOutOfBounds, index = " + i, "0");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f() {
        j(true);
    }

    private void j(boolean z) {
        if (this.g) {
            return;
        }
        this.g = true;
        int v = l.v(this.h);
        if (v > 0) {
            for (int i = 0; i < v; i++) {
                InterfaceC0677a k = k(i);
                if (k != null) {
                    k.f(z);
                }
            }
        }
    }

    public void d() {
        HandlerBuilder.getMainHandler(ThreadBiz.Home).removeCallbacks(this.f16349a);
        j(false);
    }

    public void e(InterfaceC0677a interfaceC0677a) {
        if (!this.i) {
            HandlerBuilder.getMainHandler(ThreadBiz.Home).postDelayed("HomeLifeObservable#coldStartTimeout", this.f16349a, 3000L);
            this.i = true;
        }
        WeakReference<InterfaceC0677a> weakReference = new WeakReference<>(interfaceC0677a);
        if (!this.h.contains(weakReference)) {
            this.h.add(weakReference);
        }
    }

    private a() {
        this.g = false;
        this.h = new ArrayList<>();
        this.f16349a = new Runnable(this) { // from class: com.xunmeng.pinduoduo.home.base.f.b

            /* renamed from: a  reason: collision with root package name */
            private final a f16351a;

            @Override // java.lang.Runnable
            public void run() {
                this.f16351a.f();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16351a = this;
            }
        };
        this.i = false;
    }

    public static a b() {
        return b.f16350a;
    }

    public boolean c() {
        return this.g;
    }
}
