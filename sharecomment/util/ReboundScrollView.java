package com.xunmeng.pinduoduo.sharecomment.util;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.ScrollView;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ReboundScrollView extends ScrollView {
    private boolean c;
    private boolean d;
    private View e;
    private Rect f;
    private int g;
    private boolean h;
    private int i;

    @Override // android.widget.ScrollView
    public void setFillViewport(boolean z) {
        super.setFillViewport(true);
    }

    private boolean k() {
        View view = this.e;
        if (view != null && view.getHeight() <= getHeight() + getScrollY()) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.e == null) {
            return super.dispatchTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    if (!j() && !k()) {
                        this.g = (int) motionEvent.getY();
                    } else {
                        int y = (int) (motionEvent.getY() - this.g);
                        if ((this.c || y <= 0) && (this.d || y >= 0)) {
                            double d = y;
                            Double.isNaN(d);
                            int i = (int) (d * 0.48d);
                            this.e.layout(this.f.left, this.f.top + i, this.f.right, this.f.bottom + i);
                            this.h = true;
                        }
                    }
                }
            } else if (this.h) {
                this.i = this.e.getTop() - this.f.top;
                TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, this.e.getTop(), this.f.top);
                translateAnimation.setDuration(300L);
                translateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.xunmeng.pinduoduo.sharecomment.util.ReboundScrollView.1
                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationEnd(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationStart(Animation animation) {
                    }
                });
                this.e.startAnimation(translateAnimation);
                this.e.layout(this.f.left, this.f.top, this.f.right, this.f.bottom);
                this.h = false;
            }
        } else {
            this.g = (int) motionEvent.getY();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public ReboundScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = true;
        this.d = true;
        this.f = new Rect();
        this.h = false;
        this.i = 0;
    }

    public ReboundScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.c = true;
        this.d = true;
        this.f = new Rect();
        this.h = false;
        this.i = 0;
    }

    private boolean j() {
        if (getScrollY() == 0) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.e = getChildAt(0);
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        View view = this.e;
        if (view == null) {
            return;
        }
        this.f.set(view.getLeft(), this.e.getTop(), this.e.getRight(), this.e.getBottom());
    }

    public ReboundScrollView a(boolean z) {
        this.c = z;
        return this;
    }

    public ReboundScrollView b(boolean z) {
        this.d = z;
        return this;
    }
}
