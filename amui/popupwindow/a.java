package com.xunmeng.pinduoduo.amui.popupwindow;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.v4.view.u;
import android.support.v4.widget.n;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.PopupWindow;
import com.xunmeng.basiccomponent.titan.jni.DataStructure.TDnsSourceType;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.amui.a.b;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public abstract class a extends PopupWindow implements PopupWindow.OnDismissListener {
    private boolean D;
    private int E;
    private int F;
    private int G;
    private String H;
    private boolean I;
    private float J;
    private boolean K;
    private int L;
    private int M;
    private int N;
    private int O;

    /* renamed from: a  reason: collision with root package name */
    public View f6414a;
    public View b;
    public c c;

    private void P() {
        this.K = true;
        this.E = 129;
        this.F = 0;
        this.G = 0;
        setOnDismissListener(this);
        setFocusable(false);
        setOutsideTouchable(true);
        setBackgroundDrawable(new ColorDrawable(0));
        setClippingEnabled(false);
        setWidth(-2);
        setHeight(-2);
    }

    private static int R(int i) {
        int i2;
        if (i == -2) {
            i2 = Integer.MIN_VALUE;
        } else {
            i2 = 1073741824;
        }
        return View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), i2);
    }

    public static boolean A(Activity activity) {
        if (activity != null && !activity.isFinishing() && (Build.VERSION.SDK_INT < 17 || !activity.isDestroyed())) {
            return false;
        }
        return true;
    }

    public static boolean z(Context context) {
        if ((context instanceof Activity) && A((Activity) context)) {
            return true;
        }
        return false;
    }

    @Override // android.widget.PopupWindow
    public void dismiss() {
        if (this.K) {
            boolean z = true;
            boolean z2 = false;
            View view = this.f6414a;
            if (view != null && view.getContext() != null) {
                z = z(this.f6414a.getContext());
                z2 = Build.VERSION.SDK_INT >= 19 ? this.f6414a.isAttachedToWindow() : u.ai(this.f6414a);
            }
            b.C0342b.a(new com.xunmeng.pinduoduo.amui.a.c() { // from class: com.xunmeng.pinduoduo.amui.popupwindow.a.2
                @Override // com.xunmeng.pinduoduo.amui.a.c
                public void a() {
                    a.super.dismiss();
                }
            }).c("AdaptivePopupWindow");
            com.xunmeng.pinduoduo.amui.b.b.a("dismiss", this.H, z, z2);
        }
    }

    public a e(int i) {
        this.c.i = i;
        return this;
    }

    public a f(int i) {
        this.c.h = i;
        return this;
    }

    public a g(int i) {
        this.c.b = com.xunmeng.pinduoduo.amui.b.c.a(this.f6414a.getContext(), i);
        return this;
    }

    public a h(int i) {
        this.c.f6415a = com.xunmeng.pinduoduo.amui.b.c.a(this.f6414a.getContext(), i);
        return this;
    }

    public a i(int i) {
        this.L = i;
        this.c.c = i;
        return this;
    }

    public a j(int i) {
        this.c.d = com.xunmeng.pinduoduo.amui.b.c.a(this.f6414a.getContext(), i);
        return this;
    }

    public a k(int i) {
        this.c.d = i;
        return this;
    }

    public a l(int i) {
        this.c.e = com.xunmeng.pinduoduo.amui.b.c.a(this.f6414a.getContext(), i);
        return this;
    }

    public a m(int i) {
        this.c.f = com.xunmeng.pinduoduo.amui.b.c.a(this.f6414a.getContext(), i);
        return this;
    }

    public a n(int i) {
        this.c.g = com.xunmeng.pinduoduo.amui.b.c.a(this.f6414a.getContext(), i);
        return this;
    }

    public a p(int i) {
        this.F = com.xunmeng.pinduoduo.amui.b.c.a(this.f6414a.getContext(), i);
        return this;
    }

    public a q(int i) {
        this.G = com.xunmeng.pinduoduo.amui.b.c.a(this.f6414a.getContext(), i);
        return this;
    }

    public void u() {
        boolean z;
        boolean z2;
        View view = this.f6414a;
        if (view != null && view.getContext() != null) {
            z = z(this.f6414a.getContext());
            if (Build.VERSION.SDK_INT >= 19) {
                z2 = this.f6414a.isAttachedToWindow();
            } else {
                z2 = u.ai(this.f6414a);
            }
            if (!z && (!this.D || z2)) {
                b.C0342b.a(new com.xunmeng.pinduoduo.amui.a.c() { // from class: com.xunmeng.pinduoduo.amui.popupwindow.a.3
                    @Override // com.xunmeng.pinduoduo.amui.a.c
                    public void a() {
                        a.super.dismiss();
                    }
                }).c("AdaptivePopupWindow");
            }
        } else {
            z = true;
            z2 = false;
        }
        com.xunmeng.pinduoduo.amui.b.b.a("dismiss_window", this.H, z, z2);
    }

    public void v() {
        boolean z;
        boolean ai;
        int i;
        int i2;
        int aa = aa();
        boolean z2 = true;
        if (com.xunmeng.pinduoduo.amui.popupwindow.a.a.a(this.E, 1)) {
            int X = X(this.f6414a);
            c cVar = this.c;
            if (cVar != null) {
                i2 = cVar.b + (this.c.g * 2);
            } else {
                i2 = 0;
            }
            aa = X - i2;
        } else if (com.xunmeng.pinduoduo.amui.popupwindow.a.a.a(this.E, 2)) {
            aa = Y(this.f6414a);
        } else if (com.xunmeng.pinduoduo.amui.popupwindow.a.a.a(this.E, 4)) {
            aa = Z(this.f6414a);
        } else if (com.xunmeng.pinduoduo.amui.popupwindow.a.a.a(this.E, 8)) {
            aa = ab();
        } else if (com.xunmeng.pinduoduo.amui.popupwindow.a.a.a(this.E, 16)) {
            aa = aa();
        }
        int i3 = 8388611;
        int U = U(this.f6414a);
        if (com.xunmeng.pinduoduo.amui.popupwindow.a.a.a(this.E, 32)) {
            U = S();
        } else if (com.xunmeng.pinduoduo.amui.popupwindow.a.a.a(this.E, 64)) {
            U = T();
        } else if (com.xunmeng.pinduoduo.amui.popupwindow.a.a.a(this.E, TDnsSourceType.kDSourceSession)) {
            U = U(this.f6414a);
        } else if (com.xunmeng.pinduoduo.amui.popupwindow.a.a.a(this.E, TDnsSourceType.kDSourceProxy)) {
            U = W(this.f6414a);
        } else if (com.xunmeng.pinduoduo.amui.popupwindow.a.a.a(this.E, 512)) {
            U = V();
            i3 = 8388613;
        }
        int[] iArr = new int[2];
        this.f6414a.getLocationInWindow(iArr);
        int b = l.b(iArr, 0);
        if (i3 == 8388613) {
            b = this.f6414a.getWidth() + l.b(iArr, 0);
        }
        int i4 = U + this.F;
        int i5 = b + i4;
        int measuredWidth = i5 + getContentView().getMeasuredWidth();
        int i6 = this.N;
        if (measuredWidth > i6) {
            i4 = (i6 - getContentView().getMeasuredWidth()) - b;
        } else if (i5 < 0) {
            i4 = 0;
        }
        int b2 = l.b(iArr, 1) + this.f6414a.getHeight();
        int i7 = aa + this.G;
        int i8 = b2 + i7;
        int measuredHeight = getContentView().getMeasuredHeight() + i8;
        int i9 = this.O;
        int i10 = this.M;
        if (measuredHeight > i9 - i10) {
            if (com.xunmeng.pinduoduo.amui.popupwindow.a.a.a(this.E, 16) || com.xunmeng.pinduoduo.amui.popupwindow.a.a.a(this.E, 2) || com.xunmeng.pinduoduo.amui.popupwindow.a.a.a(this.E, 8)) {
                int X2 = X(this.f6414a) - this.G;
                c cVar2 = this.c;
                if (cVar2 != null) {
                    i = cVar2.b + (this.c.g * 2);
                } else {
                    i = 0;
                }
                i7 = X2 - i;
                if (!com.xunmeng.pinduoduo.amui.popupwindow.a.a.b(this.L, 64) && !com.xunmeng.pinduoduo.amui.popupwindow.a.a.b(this.L, 32)) {
                    if (com.xunmeng.pinduoduo.amui.popupwindow.a.a.b(this.L, TDnsSourceType.kDSourceSession)) {
                        i(144);
                    } else if (com.xunmeng.pinduoduo.amui.popupwindow.a.a.b(this.L, TDnsSourceType.kDSourceProxy) || com.xunmeng.pinduoduo.amui.popupwindow.a.a.b(this.L, 512)) {
                        i(272);
                    }
                } else {
                    i(80);
                }
            }
        } else if (i8 < i10 && (com.xunmeng.pinduoduo.amui.popupwindow.a.a.a(this.E, 1) || com.xunmeng.pinduoduo.amui.popupwindow.a.a.a(this.E, 2) || com.xunmeng.pinduoduo.amui.popupwindow.a.a.a(this.E, 8))) {
            i7 = aa() - this.G;
            if (!com.xunmeng.pinduoduo.amui.popupwindow.a.a.b(this.L, 64) && !com.xunmeng.pinduoduo.amui.popupwindow.a.a.b(this.L, 32)) {
                if (com.xunmeng.pinduoduo.amui.popupwindow.a.a.b(this.L, TDnsSourceType.kDSourceSession)) {
                    i(129);
                } else if (com.xunmeng.pinduoduo.amui.popupwindow.a.a.b(this.L, TDnsSourceType.kDSourceProxy) || com.xunmeng.pinduoduo.amui.popupwindow.a.a.b(this.L, 512)) {
                    i(257);
                }
            } else {
                i(65);
            }
        }
        Q();
        View view = this.f6414a;
        if (view != null && view.getContext() != null) {
            z2 = z(this.f6414a.getContext());
            if (Build.VERSION.SDK_INT >= 19) {
                ai = this.f6414a.isAttachedToWindow();
            } else {
                ai = u.ai(this.f6414a);
            }
            z = ai;
            if (!z2 && (!this.D || z)) {
                n.a(this, this.f6414a, i4, i7, i3);
            }
        } else {
            z = false;
        }
        com.xunmeng.pinduoduo.amui.b.b.a("real_show_impl", this.H, z2, z);
        if (this.I) {
            b.C0342b.a(new com.xunmeng.pinduoduo.amui.a.c() { // from class: com.xunmeng.pinduoduo.amui.popupwindow.a.4
                @Override // com.xunmeng.pinduoduo.amui.a.c
                public void a() {
                    a.this.w();
                }
            }).c("AdaptivePopupWindow");
        }
    }

    public a(View view, int i) {
        this(view, LayoutInflater.from(view.getContext()).inflate(i, (ViewGroup) null));
        com.xunmeng.pinduoduo.router.h.a.d("com.xunmeng.pinduoduo.amui.popupwindow.AdaptivePopupWindow");
    }

    public a(View view, View view2) {
        super(view.getContext());
        com.xunmeng.pinduoduo.router.h.a.d("android.widget.PopupWindow");
        this.D = AbTest.instance().isFlowControl("ab_amui_library_enable_anchor_view_attach_status_judge", true);
        this.I = false;
        this.J = 0.0f;
        this.K = true;
        this.f6414a = view;
        this.b = view2;
        this.M = com.xunmeng.pinduoduo.amui.b.c.a(view.getContext(), 5.0f);
        this.N = com.xunmeng.pinduoduo.amui.b.c.c(view.getContext());
        this.O = com.xunmeng.pinduoduo.amui.b.c.d(view.getContext());
        Drawable background = view2.getBackground();
        if (background instanceof c) {
            this.c = (c) background;
        } else {
            this.c = new c(view2);
        }
        view2.setLayerType(1, null);
        setContentView(view2);
        x(view2);
        P();
    }

    private void Q() {
        View contentView = getContentView();
        Drawable background = contentView.getBackground();
        if (!(background instanceof c)) {
            return;
        }
        ((c) background).j(contentView);
    }

    private int S() {
        return -getContentView().getMeasuredWidth();
    }

    private int U(View view) {
        return (view.getWidth() - getContentView().getMeasuredWidth()) / 2;
    }

    private int W(View view) {
        return view.getWidth() - getContentView().getMeasuredWidth();
    }

    private int X(View view) {
        return -(getContentView().getMeasuredHeight() + view.getHeight());
    }

    private int Y(View view) {
        return -view.getHeight();
    }

    private int Z(View view) {
        return (-(getContentView().getMeasuredHeight() + view.getHeight())) / 2;
    }

    private int ab() {
        return -getContentView().getMeasuredHeight();
    }

    public a t() {
        boolean z;
        boolean z2;
        getContentView().measure(R(-2), R(-2));
        View view = this.f6414a;
        if (view != null && view.getContext() != null) {
            z = z(this.f6414a.getContext());
            if (Build.VERSION.SDK_INT >= 19) {
                z2 = this.f6414a.isAttachedToWindow();
            } else {
                z2 = u.ai(this.f6414a);
            }
        } else {
            z = true;
            z2 = false;
        }
        com.xunmeng.pinduoduo.amui.b.b.a("prepare_show", this.H, z, z2);
        if (!z && (!this.D || z2)) {
            b.C0342b.a(new com.xunmeng.pinduoduo.amui.a.c() { // from class: com.xunmeng.pinduoduo.amui.popupwindow.a.1
                @Override // com.xunmeng.pinduoduo.amui.a.c
                public void a() {
                    a.this.v();
                }
            }).c("AdaptivePopupWindow");
        }
        return this;
    }

    public void w() {
        View view;
        if (getBackground() == null) {
            if (Build.VERSION.SDK_INT >= 23) {
                view = (View) getContentView().getParent();
            } else {
                view = getContentView();
            }
        } else if (Build.VERSION.SDK_INT >= 23) {
            view = (View) getContentView().getParent().getParent();
        } else {
            view = (View) getContentView().getParent();
        }
        WindowManager windowManager = (WindowManager) l.P(getContentView().getContext(), "window");
        WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) view.getLayoutParams();
        layoutParams.flags = 2;
        layoutParams.dimAmount = this.J;
        if (windowManager != null) {
            windowManager.updateViewLayout(view, layoutParams);
        }
    }

    public a d(String str) {
        this.H = str;
        return this;
    }

    public a o(int i) {
        this.E = i;
        return this;
    }

    public a r(boolean z) {
        this.I = z;
        return this;
    }

    public a s(boolean z) {
        this.K = z;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void x(View view) {
    }

    private int T() {
        return 0;
    }

    private int V() {
        return 0;
    }

    private int aa() {
        return 0;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        y();
    }

    protected void y() {
    }
}
