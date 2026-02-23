package com.xunmeng.pinduoduo.app_toast.c;

import android.app.Activity;
import android.os.Build;
import android.view.WindowManager;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_toast.c.a;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final com.xunmeng.pinduoduo.app_toast.c.a.a f7977a;
    public final String b;
    public Activity c;
    private boolean i;
    private final Runnable j = new AnonymousClass1();
    private final Runnable k = new Runnable() { // from class: com.xunmeng.pinduoduo.app_toast.c.a.2
        @Override // java.lang.Runnable
        public void run() {
            WindowManager windowManager;
            try {
                try {
                    windowManager = a.this.c.getWindowManager();
                } catch (IllegalArgumentException e) {
                    Logger.e("ToastImpl", e);
                }
                if (windowManager == null) {
                    return;
                }
                windowManager.removeViewImmediate(a.this.f7977a.e());
            } finally {
                a.this.f(false);
            }
        }
    };
    public PddHandler d = ThreadPool.getInstance().getMainHandler(ThreadBiz.PddUI);

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.app_toast.c.a$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass1 implements Runnable {
        AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public /* synthetic */ void b() {
            a.this.h();
        }

        @Override // java.lang.Runnable
        public void run() {
            WindowManager windowManager;
            long j;
            if (a.this.c.isFinishing()) {
                return;
            }
            if ((Build.VERSION.SDK_INT >= 17 && a.this.c.isDestroyed()) || (windowManager = a.this.c.getWindowManager()) == null) {
                return;
            }
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.height = -2;
            layoutParams.width = -2;
            layoutParams.format = -3;
            layoutParams.windowAnimations = 16973828;
            layoutParams.flags = 152;
            layoutParams.packageName = a.this.b;
            layoutParams.gravity = a.this.f7977a.i();
            layoutParams.x = a.this.f7977a.j();
            layoutParams.y = a.this.f7977a.k();
            layoutParams.verticalMargin = a.this.f7977a.n();
            layoutParams.horizontalMargin = a.this.f7977a.m();
            try {
                com.xunmeng.pinduoduo.sensitive_api.a.a(windowManager, a.this.f7977a.e(), layoutParams, "com.xunmeng.pinduoduo.app_toast.v2.ToastImpl");
                PddHandler pddHandler = a.this.d;
                Runnable runnable = new Runnable(this) { // from class: com.xunmeng.pinduoduo.app_toast.c.b

                    /* renamed from: a  reason: collision with root package name */
                    private final a.AnonymousClass1 f7980a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f7980a.b();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f7980a = this;
                    }
                };
                if (a.this.f7977a.g() == 1) {
                    j = 3500;
                } else {
                    j = 2000;
                }
                pddHandler.postDelayed("ToastImpl#cancelAction", runnable, j);
                a.this.f(true);
            } catch (WindowManager.BadTokenException | IllegalStateException e) {
                Logger.e("ToastImpl", e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(Activity activity, com.xunmeng.pinduoduo.app_toast.c.a.a aVar) {
        this.f7977a = aVar;
        this.c = activity;
        this.b = activity.getPackageName();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g() {
        if (e()) {
            return;
        }
        this.d.removeCallbacks(this.j);
        this.d.post("ToastImpl#show", this.j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h() {
        if (!e()) {
            return;
        }
        this.d.removeCallbacks(this.k);
        this.d.post("ToastImpl#cancel", this.k);
    }

    void f(boolean z) {
        this.i = z;
    }

    boolean e() {
        return this.i;
    }
}
