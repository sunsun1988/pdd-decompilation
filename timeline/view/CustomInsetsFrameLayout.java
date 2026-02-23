package com.xunmeng.pinduoduo.timeline.view;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.util.AttributeSet;
import android.view.WindowInsets;
import android.widget.FrameLayout;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public final class CustomInsetsFrameLayout extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private int[] f24952a;

    @Override // android.view.View
    protected final boolean fitSystemWindows(Rect rect) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f24952a[0] = rect.left;
            this.f24952a[1] = rect.top;
            this.f24952a[2] = rect.right;
            rect.left = 0;
            rect.top = 0;
            rect.right = 0;
        }
        return super.fitSystemWindows(rect);
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        if (Build.VERSION.SDK_INT >= 20) {
            this.f24952a[0] = windowInsets.getSystemWindowInsetLeft();
            this.f24952a[1] = windowInsets.getSystemWindowInsetTop();
            this.f24952a[2] = windowInsets.getSystemWindowInsetRight();
            return super.onApplyWindowInsets(windowInsets.replaceSystemWindowInsets(0, 0, 0, windowInsets.getSystemWindowInsetBottom()));
        }
        return windowInsets;
    }

    public CustomInsetsFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f24952a = new int[4];
    }

    public CustomInsetsFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f24952a = new int[4];
    }

    public final int[] getInsets() {
        return this.f24952a;
    }
}
