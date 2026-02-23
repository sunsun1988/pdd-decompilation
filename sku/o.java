package com.xunmeng.pinduoduo.sku;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.ui.widget.KeyboardAwareLinearLayout;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class o {

    /* renamed from: a  reason: collision with root package name */
    public ViewTreeObserver.OnGlobalLayoutListener f20981a;
    public View b;
    public boolean c;
    public int d;
    private final Rect i = new Rect();

    public static o g(View view) {
        return new o(view);
    }

    private ViewTreeObserver.OnGlobalLayoutListener j(final View view, final KeyboardAwareLinearLayout.OnKeyboardChangedListener onKeyboardChangedListener) {
        if (view == null) {
            return null;
        }
        this.b = view;
        return new ViewTreeObserver.OnGlobalLayoutListener(this, view, onKeyboardChangedListener) { // from class: com.xunmeng.pinduoduo.sku.p

            /* renamed from: a  reason: collision with root package name */
            private final o f20984a;
            private final View b;
            private final KeyboardAwareLinearLayout.OnKeyboardChangedListener c;

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                this.f20984a.h(this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20984a = this;
                this.b = view;
                this.c = onKeyboardChangedListener;
            }
        };
    }

    public o e(KeyboardAwareLinearLayout.OnKeyboardChangedListener onKeyboardChangedListener) {
        this.f20981a = j(this.b, onKeyboardChangedListener);
        return this;
    }

    public o f() {
        View view;
        if (this.f20981a != null && (view = this.b) != null) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(this.f20981a);
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(View view, KeyboardAwareLinearLayout.OnKeyboardChangedListener onKeyboardChangedListener) {
        boolean z;
        view.getWindowVisibleDisplayFrame(this.i);
        int b = com.xunmeng.pinduoduo.basekit.util.h.a((WindowManager) com.xunmeng.pinduoduo.aop_defensor.l.P(view.getContext(), "window")).b() - this.i.bottom;
        if (b > ScreenUtil.dip2px(100.0f)) {
            z = true;
        } else {
            z = false;
        }
        if (this.c != z) {
            this.c = z;
            if (onKeyboardChangedListener != null) {
                onKeyboardChangedListener.onChanged(z);
            }
        }
        if (z) {
            this.d = b;
        }
    }

    public o(View view) {
        this.b = view;
    }
}
