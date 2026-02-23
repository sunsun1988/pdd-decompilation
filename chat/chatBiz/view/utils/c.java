package com.xunmeng.pinduoduo.chat.chatBiz.view.utils;

import android.app.Activity;
import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.DisplayCutout;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.LinearLayout;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c {
    private static final int C = ScreenUtil.dip2px(100.0f);
    private ViewTreeObserver.OnGlobalLayoutListener A;
    private int B;

    /* renamed from: a  reason: collision with root package name */
    public a f10473a;
    public int b;
    Activity c;
    View d;
    boolean e;
    private boolean u;
    private boolean v = false;
    private Rect w = new Rect();
    private Rect x = new Rect();
    private View y;
    private ViewTreeObserver.OnGlobalLayoutListener z;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface a {
        void b(boolean z);
    }

    private void F(int i, boolean z) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072WM\u0005\u0007%d", "0", Integer.valueOf(i));
        boolean z2 = i > C;
        a aVar = this.f10473a;
        if (aVar != null) {
            if (this.b != i || this.u != z2) {
                this.b = i;
                this.u = z2;
                aVar.b(z2);
            }
        }
    }

    private void E(View view, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        if (Build.VERSION.SDK_INT >= 16) {
            view.getViewTreeObserver().removeOnGlobalLayoutListener(onGlobalLayoutListener);
        } else {
            view.getViewTreeObserver().removeGlobalOnLayoutListener(onGlobalLayoutListener);
        }
    }

    private void G() {
        int i;
        boolean z;
        DisplayCutout displayCutout;
        int safeInsetBottom;
        this.d.getWindowVisibleDisplayFrame(this.w);
        this.y.getWindowVisibleDisplayFrame(this.x);
        if (this.w.bottom > this.B) {
            this.B = this.w.bottom;
        }
        if (this.e) {
            i = this.x.bottom - this.w.bottom;
            if (Build.VERSION.SDK_INT >= 28 && this.y.getRootWindowInsets() != null && (displayCutout = this.y.getRootWindowInsets().getDisplayCutout()) != null && (safeInsetBottom = displayCutout.getSafeInsetBottom()) > 0) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00072X0\u0005\u0007%s", "0", Integer.valueOf(safeInsetBottom));
                i -= safeInsetBottom;
            }
            z = false;
        } else {
            i = this.B - this.w.bottom;
            z = true;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072Xf\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(this.w.bottom), Integer.valueOf(this.B), Integer.valueOf(this.x.bottom));
        F(i, z);
    }

    private boolean H() {
        Activity activity = this.c;
        if (activity == null || (activity.getWindow().getAttributes().softInputMode & 240) != 48) {
            return false;
        }
        return true;
    }

    public c f() {
        m.a.a(this.c).g(n.f10484a).g(o.f10485a).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.view.utils.p

            /* renamed from: a  reason: collision with root package name */
            private final c f10486a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f10486a.q((View) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10486a = this;
            }
        });
        return this;
    }

    public final void g() {
        Activity activity;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072Wx", "0");
        if (Build.VERSION.SDK_INT >= 30 && (activity = this.c) != null) {
            m.a.a(activity.getWindow()).g(u.f10491a).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.view.utils.f

                /* renamed from: a  reason: collision with root package name */
                private final c f10476a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    this.f10476a.h((View) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10476a = this;
                }
            });
            return;
        }
        if (this.v) {
            E(this.y, this.A);
            View view = this.d;
            if (view != null) {
                E(view, this.z);
                try {
                    this.c.getWindowManager().removeView(this.d);
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00072Wy", "0");
                } catch (Exception e) {
                    PLog.i("KeyboardMonitorV2", e);
                }
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072WL", "0");
        }
        this.v = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(final View view) {
        view.post(new Runnable(this, view) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.view.utils.g

            /* renamed from: a  reason: collision with root package name */
            private final c f10477a;
            private final View b;

            @Override // java.lang.Runnable
            public void run() {
                this.f10477a.i(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10477a = this;
                this.b = view;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(View view) {
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.c.getWindow(), h.f10478a);
        view.setOnApplyWindowInsetsListener(null);
        view.requestApplyInsets();
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072Xg", "0");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(View view) {
        view.post(new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.view.utils.i

            /* renamed from: a  reason: collision with root package name */
            private final c f10479a;

            @Override // java.lang.Runnable
            public void run() {
                this.f10479a.l();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10479a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l() {
        boolean z;
        if (Build.VERSION.SDK_INT >= 17) {
            z = this.c.isDestroyed();
        } else {
            z = false;
        }
        if (!this.v && !this.c.isFinishing() && !z) {
            this.v = true;
            LinearLayout linearLayout = new LinearLayout(this.c);
            this.d = linearLayout;
            linearLayout.setBackgroundColor(-256);
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(1003, 131096, 1);
            layoutParams.softInputMode = 16;
            layoutParams.width = 0;
            layoutParams.height = -1;
            layoutParams.gravity = 119;
            layoutParams.setTitle("KeyboardWindow@" + com.xunmeng.pinduoduo.aop_defensor.l.q(this));
            try {
                com.xunmeng.pinduoduo.sensitive_api.a.a(this.c.getWindowManager(), this.d, layoutParams, "com.xunmeng.pinduoduo.chat.chatBiz.view.utils.KeyboardMonitorV2");
            } catch (Exception e) {
                PLog.e("KeyboardMonitorV2", e);
                com.xunmeng.pinduoduo.apm.crash.core.a.l().x(e);
                this.v = false;
            }
            if (this.v) {
                this.d.getViewTreeObserver().addOnGlobalLayoutListener(this.z);
                this.y.getViewTreeObserver().addOnGlobalLayoutListener(this.A);
            }
            this.B = 0;
            if (!H()) {
                Log.w("KeyboardMonitorV2", "start: activity soft input should be adjust nothing");
                this.e = false;
                return;
            }
            this.e = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void m(final View view) {
        view.post(new Runnable(this, view) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.view.utils.j

            /* renamed from: a  reason: collision with root package name */
            private final c f10480a;
            private final View b;

            @Override // java.lang.Runnable
            public void run() {
                this.f10480a.n(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10480a = this;
                this.b = view;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void n(View view) {
        if (this.c.isFinishing()) {
            return;
        }
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.c.getWindow(), k.f10481a);
        view.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.view.utils.l

            /* renamed from: a  reason: collision with root package name */
            private final c f10482a;

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view2, WindowInsets windowInsets) {
                return this.f10482a.o(view2, windowInsets);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10482a = this;
            }
        });
        view.requestApplyInsets();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void r() {
        if (this.d != null) {
            int i = this.x.bottom;
            this.y.getWindowVisibleDisplayFrame(this.x);
            if (this.x.bottom != i) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00072XP\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), this.x.toShortString());
                G();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void s() {
        if (this.d != null) {
            G();
        }
    }

    public c(Activity activity) {
        this.e = true;
        this.c = activity;
        if (!H()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072W5", "0");
            this.e = false;
        }
        this.y = activity.findViewById(16908290);
        this.z = new ViewTreeObserver.OnGlobalLayoutListener(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.view.utils.d

            /* renamed from: a  reason: collision with root package name */
            private final c f10474a;

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                this.f10474a.s();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10474a = this;
            }
        };
        this.A = new ViewTreeObserver.OnGlobalLayoutListener(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.view.utils.e

            /* renamed from: a  reason: collision with root package name */
            private final c f10475a;

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                this.f10475a.r();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10475a = this;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: D */
    public void t() {
        Activity activity;
        if (H()) {
            this.e = true;
        } else {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072Wg", "0");
            this.e = false;
        }
        if (Build.VERSION.SDK_INT >= 30 && (activity = this.c) != null) {
            m.a.a(activity.getWindow()).g(q.f10487a).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.view.utils.r

                /* renamed from: a  reason: collision with root package name */
                private final c f10488a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    this.f10488a.m((View) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10488a = this;
                }
            });
        } else if (this.y != null) {
            PLog.logI("KeyboardMonitorV2", "start: %s, %s", "0", Boolean.valueOf(this.v), this.y.getWindowToken());
            m.a.a(this.c.getWindow()).g(s.f10489a).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.view.utils.t

                /* renamed from: a  reason: collision with root package name */
                private final c f10490a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    this.f10490a.k((View) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10490a = this;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ WindowInsets o(View view, WindowInsets windowInsets) {
        Insets insets;
        Insets insets2 = windowInsets.getInsets(WindowInsets.Type.ime());
        if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_keyboard_v2_vivo_6150", false) && Build.MANUFACTURER.toLowerCase().contains("vivo") && (insets = windowInsets.getInsets(WindowInsets.Type.displayCutout())) != null) {
            insets2 = Insets.max(insets2, insets);
        }
        Insets max = Insets.max(Insets.subtract(insets2, windowInsets.getInsets(WindowInsets.Type.navigationBars())), Insets.NONE);
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072XA\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", insets2, Boolean.valueOf(windowInsets.isVisible(WindowInsets.Type.ime())), Integer.valueOf(max.bottom - max.top));
        F(max.bottom - max.top, !this.e);
        return view.onApplyWindowInsets(windowInsets);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void q(View view) {
        ThreadPool.getInstance().postDelayTaskWithView(view, ThreadBiz.Chat, "KeyboardMonitorV2#init", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.view.utils.m

            /* renamed from: a  reason: collision with root package name */
            private final c f10483a;

            @Override // java.lang.Runnable
            public void run() {
                this.f10483a.t();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10483a = this;
            }
        }, 200L);
    }
}
