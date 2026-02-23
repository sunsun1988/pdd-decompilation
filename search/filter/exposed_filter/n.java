package com.xunmeng.pinduoduo.search.filter.exposed_filter;

import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class n {

    /* renamed from: a  reason: collision with root package name */
    protected LayoutInflater f20159a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;
    public int f;
    public View g;
    public int h;
    public int i;
    public boolean j;
    public boolean k;
    public int l;
    public PopupWindow.OnDismissListener m;
    public int n;
    public boolean o;
    public View.OnTouchListener p;
    private PopupWindow u;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {
        private n g;

        public a a(int i, int i2) {
            this.g.b = i;
            this.g.c = i2;
            return this;
        }

        public a b(View view) {
            this.g.g = view;
            this.g.f = -1;
            return this;
        }

        public a c(boolean z) {
            this.g.e = z;
            return this;
        }

        public a d(int i) {
            this.g.h = i;
            return this;
        }

        public a e(View.OnTouchListener onTouchListener) {
            this.g.p = onTouchListener;
            return this;
        }

        public n f() {
            this.g.r();
            return this.g;
        }

        public a(LayoutInflater layoutInflater) {
            this.g = new n(layoutInflater);
        }
    }

    private void v(PopupWindow popupWindow) {
        popupWindow.setClippingEnabled(this.j);
        if (this.k) {
            popupWindow.setIgnoreCheekPress();
        }
        int i = this.l;
        if (i != -1) {
            popupWindow.setInputMethodMode(i);
        }
        int i2 = this.n;
        if (i2 != -1) {
            popupWindow.setSoftInputMode(i2);
        }
        PopupWindow.OnDismissListener onDismissListener = this.m;
        if (onDismissListener != null) {
            popupWindow.setOnDismissListener(onDismissListener);
        }
        View.OnTouchListener onTouchListener = this.p;
        if (onTouchListener != null) {
            popupWindow.setTouchInterceptor(onTouchListener);
        }
        popupWindow.setTouchable(this.o);
    }

    public void q(View view) {
        if (this.u != null) {
            Rect rect = new Rect();
            view.getGlobalVisibleRect(rect);
            this.u.setHeight(view.getResources().getDisplayMetrics().heightPixels - rect.bottom);
            this.u.showAsDropDown(view);
        }
    }

    public void r() {
        if (this.g == null) {
            this.g = this.f20159a.inflate(this.f, (ViewGroup) null);
        }
        if (this.u == null) {
            if (this.b != 0 && this.c != 0) {
                PopupWindow popupWindow = new PopupWindow(this.g, this.b, this.c);
                com.xunmeng.pinduoduo.router.h.a.d("android.widget.PopupWindow");
                this.u = popupWindow;
            } else {
                PopupWindow popupWindow2 = new PopupWindow(this.g, -2, -2);
                com.xunmeng.pinduoduo.router.h.a.d("android.widget.PopupWindow");
                this.u = popupWindow2;
            }
        }
        int i = this.h;
        if (i != -1) {
            this.u.setAnimationStyle(i);
        }
        v(this.u);
        this.u.setFocusable(this.d);
        this.u.setBackgroundDrawable(new ColorDrawable(this.i));
        this.u.setOutsideTouchable(this.e);
        this.u.update();
    }

    public void s() {
        PopupWindow popupWindow = this.u;
        if (popupWindow != null) {
            popupWindow.update();
        }
    }

    public boolean t() {
        PopupWindow popupWindow = this.u;
        if (popupWindow != null) {
            popupWindow.dismiss();
            return true;
        }
        return false;
    }

    private n(LayoutInflater layoutInflater) {
        this.d = false;
        this.e = true;
        this.f = -1;
        this.h = -1;
        this.i = 0;
        this.j = true;
        this.k = false;
        this.l = -1;
        this.n = 32;
        this.o = true;
        this.f20159a = layoutInflater;
    }
}
