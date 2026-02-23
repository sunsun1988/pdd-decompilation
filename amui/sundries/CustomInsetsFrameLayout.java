package com.xunmeng.pinduoduo.amui.sundries;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.WindowInsets;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleFrameLayout;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class CustomInsetsFrameLayout extends FlexibleFrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private int[] f6416a;
    private b b;
    private boolean c;
    private a d;
    private boolean e;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface a {
        void a();
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface b {
        void a(int i, int i2, int i3, int i4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        if (this.e) {
            return super.dispatchKeyEventPreIme(keyEvent);
        }
        if (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 4) {
            a aVar = this.d;
            if (aVar != null) {
                aVar.a();
                return true;
            }
            return true;
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.c) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    protected final boolean fitSystemWindows(Rect rect) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f6416a[0] = rect.left;
            this.f6416a[1] = rect.top;
            this.f6416a[2] = rect.right;
            rect.left = 0;
            rect.top = 0;
            rect.right = 0;
        }
        return super.fitSystemWindows(rect);
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        if (Build.VERSION.SDK_INT >= 20) {
            this.f6416a[0] = windowInsets.getSystemWindowInsetLeft();
            this.f6416a[1] = windowInsets.getSystemWindowInsetTop();
            this.f6416a[2] = windowInsets.getSystemWindowInsetRight();
            return super.onApplyWindowInsets(windowInsets.replaceSystemWindowInsets(0, 0, 0, windowInsets.getSystemWindowInsetBottom()));
        }
        return windowInsets;
    }

    public CustomInsetsFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6416a = new int[4];
    }

    public CustomInsetsFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f6416a = new int[4];
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        b bVar = this.b;
        if (bVar != null) {
            bVar.a(i, i2, i3, i4);
        }
    }

    public void setDisableTouch(boolean z) {
        this.c = z;
    }

    public void setIntercept(boolean z) {
        this.e = z;
    }

    public void setOnResizeListener(a aVar) {
        this.d = aVar;
    }

    public void setOnSizeChangedListener(b bVar) {
        this.b = bVar;
    }

    public final int[] getInsets() {
        return this.f6416a;
    }
}
