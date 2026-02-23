package com.xunmeng.pinduoduo.app_search_common.widgets;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.DecelerateInterpolator;
import android.widget.ScrollView;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class OverEffectScrollView extends ScrollView {
    private float e;
    private int f;
    private int g;
    private Animator h;
    private Animator i;
    private int j;
    private com.xunmeng.pinduoduo.app_search_common.d.b k;

    protected int a(float f) {
        return b(f, 6);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0018, code lost:
        if (r2 != 3) goto L11;
     */
    @Override // android.widget.ScrollView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r8) {
        /*
            r7 = this;
            r0 = 0
            android.view.View r1 = r7.getChildAt(r0)
            if (r1 != 0) goto Lc
            boolean r8 = super.onTouchEvent(r8)
            return r8
        Lc:
            int r2 = r8.getAction()
            r3 = 2
            r4 = 0
            r5 = 1
            if (r2 == r5) goto L82
            if (r2 == r3) goto L1b
            r6 = 3
            if (r2 == r6) goto L82
            goto L7d
        L1b:
            int r2 = r7.getScrollY()
            r7.j = r2
            float r2 = r7.e
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L2b
            r7.l()
            goto L7d
        L2b:
            float r2 = r8.getRawY()
            float r6 = r7.e
            int r6 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r6 < 0) goto L3c
            r6 = -1
            boolean r6 = r7.canScrollVertically(r6)
            if (r6 == 0) goto L48
        L3c:
            float r6 = r7.e
            int r6 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r6 > 0) goto L78
            boolean r6 = r7.canScrollVertically(r5)
            if (r6 != 0) goto L78
        L48:
            float r8 = r1.getTranslationY()
            boolean r8 = r7.m(r8)
            if (r8 == 0) goto L53
            return r5
        L53:
            float r8 = r7.e
            float r2 = r2 - r8
            r8 = 1073741824(0x40000000, float:2.0)
            float r2 = r2 / r8
            com.xunmeng.pinduoduo.app_search_common.d.b r8 = r7.k
            if (r8 == 0) goto L74
            float r8 = java.lang.Math.abs(r2)
            int r4 = r7.f
            int r4 = r4 / r3
            float r3 = (float) r4
            int r8 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r8 < 0) goto L74
            com.xunmeng.pinduoduo.app_search_common.d.b r8 = r7.k
            int r3 = (int) r2
            float r4 = r1.getTranslationY()
            int r4 = (int) r4
            r8.a(r0, r3, r0, r4)
        L74:
            r1.setTranslationY(r2)
            return r5
        L78:
            r7.e = r4
            r7.l()
        L7d:
            boolean r8 = super.onTouchEvent(r8)
            return r8
        L82:
            r2 = -10000000(0xffffffffff676980, float:-3.0759945E38)
            r7.j = r2
            float r2 = r1.getTranslationY()
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto Lc1
            r7.e = r4
            float[] r8 = new float[r3]
            float r2 = r1.getTranslationY()
            r8[r0] = r2
            r8[r5] = r4
            java.lang.String r0 = "translationY"
            android.animation.ObjectAnimator r8 = android.animation.ObjectAnimator.ofFloat(r1, r0, r8)
            r7.h = r8
            if (r8 == 0) goto Lc0
            android.view.animation.DecelerateInterpolator r0 = new android.view.animation.DecelerateInterpolator
            r0.<init>()
            r8.setInterpolator(r0)
            android.animation.Animator r8 = r7.h
            float r0 = r1.getTranslationY()
            int r0 = r7.a(r0)
            long r0 = (long) r0
            r8.setDuration(r0)
            android.animation.Animator r8 = r7.h
            r8.start()
        Lc0:
            return r5
        Lc1:
            boolean r8 = super.onTouchEvent(r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.app_search_common.widgets.OverEffectScrollView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    private void l() {
        Animator animator = this.h;
        if (animator != null) {
            animator.cancel();
        }
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.setTranslationY(0.0f);
        }
    }

    private void setMaxOverScrollDuration(int i) {
        if (i < 0) {
            return;
        }
        this.g = i;
    }

    public OverEffectScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.e = 0.0f;
        this.g = 400;
        this.j = -10000000;
        this.f = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    public OverEffectScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.e = 0.0f;
        this.g = 400;
        this.j = -10000000;
        this.f = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    private boolean m(float f) {
        if (Math.abs(f) > (getMeasuredHeight() * 2) / 3) {
            return true;
        }
        return false;
    }

    protected int b(float f, int i) {
        int abs = ((int) Math.abs(f)) * i;
        int i2 = this.g;
        if (abs > i2 || abs < 0) {
            return i2;
        }
        return abs;
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Animator animator = this.h;
        if (animator != null) {
            animator.cancel();
        }
        Animator animator2 = this.i;
        if (animator2 != null) {
            animator2.cancel();
        }
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.j = getScrollY();
            this.e = motionEvent.getRawY();
            l();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    protected void onScrollChanged(int i, int i2, int i3, int i4) {
        boolean z;
        boolean z2;
        super.onScrollChanged(i, i2, i3, i4);
        final View childAt = getChildAt(0);
        if (childAt != null && this.j == -10000000) {
            if (i2 > i4) {
                z = true;
            } else {
                z = false;
            }
            if (!z ? getScrollY() <= 0 : getScrollY() + getMeasuredHeight() >= childAt.getMeasuredHeight()) {
                z2 = true;
            } else {
                z2 = false;
            }
            com.xunmeng.pinduoduo.app_search_common.d.b bVar = this.k;
            if (bVar != null) {
                bVar.a(i, i2, i3, i4);
            }
            if (z2) {
                int i5 = com.xunmeng.pinduoduo.app_search_common.b.a.I;
                if (z) {
                    i5 = -i5;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, "translationY", 0.0f, i5);
                this.i = ofFloat;
                if (ofFloat != null) {
                    ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.app_search_common.widgets.OverEffectScrollView.1
                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(Animator animator) {
                            super.onAnimationEnd(animator);
                            OverEffectScrollView overEffectScrollView = OverEffectScrollView.this;
                            View view = childAt;
                            overEffectScrollView.i = ObjectAnimator.ofFloat(view, "translationY", view.getTranslationY(), 0.0f);
                            if (OverEffectScrollView.this.i != null) {
                                OverEffectScrollView.this.i.setInterpolator(new DecelerateInterpolator());
                                OverEffectScrollView.this.i.setDuration(OverEffectScrollView.this.a(childAt.getTranslationY()));
                                OverEffectScrollView.this.i.start();
                            }
                        }
                    });
                    this.i.setInterpolator(new DecelerateInterpolator());
                    this.i.setDuration(150L);
                    this.i.start();
                }
            }
        }
    }

    public void setOnScrollChangedListener(com.xunmeng.pinduoduo.app_search_common.d.b bVar) {
        this.k = bVar;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }
}
