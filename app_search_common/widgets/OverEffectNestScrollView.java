package com.xunmeng.pinduoduo.app_search_common.widgets;

import android.animation.Animator;
import android.content.Context;
import android.support.v4.view.u;
import android.support.v4.widget.NestedScrollView;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class OverEffectNestScrollView extends NestedScrollView {
    private float e;
    private int f;
    private int g;
    private Animator h;
    private Animator i;
    private int j;
    private com.xunmeng.pinduoduo.app_search_common.d.b k;
    private float l;
    private float m;
    private long n;
    private int o;
    private int p;

    protected int a(float f) {
        return b(f, 6);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
        if (r2 != 3) goto L11;
     */
    @Override // android.support.v4.widget.NestedScrollView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r10) {
        /*
            Method dump skipped, instructions count: 265
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.app_search_common.widgets.OverEffectNestScrollView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    private void q() {
        Animator animator = this.h;
        if (animator != null) {
            animator.cancel();
        }
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.setTranslationY(0.0f);
        }
    }

    public OverEffectNestScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.e = 0.0f;
        this.g = 400;
        this.j = -10000000;
        this.l = -1.0E7f;
        this.m = -1.0E7f;
        this.n = -10000000L;
        this.f = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    public OverEffectNestScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.e = 0.0f;
        this.g = 400;
        this.j = -10000000;
        this.l = -1.0E7f;
        this.m = -1.0E7f;
        this.n = -10000000L;
        this.f = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    private boolean r(float f) {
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

    @Override // android.view.ViewGroup, android.view.View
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

    @Override // android.support.v4.widget.NestedScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.j = getScrollY();
            this.e = motionEvent.getRawY();
            this.n = -10000000L;
            this.m = -1.0E7f;
            q();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.support.v4.widget.NestedScrollView, android.support.v4.view.o
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr, int i3) {
        super.onNestedPreScroll(view, i, i2, iArr, i3);
        int i4 = this.o;
        if (i4 > 0 && i2 > 0 && this.p < i4) {
            iArr[0] = i;
            iArr[1] = i2;
            scrollBy(0, i2);
            com.xunmeng.pinduoduo.app_search_common.d.b bVar = this.k;
            if (bVar != null) {
                bVar.a(0, 0, 0, 0);
            }
        }
        if (i3 == 1 && (view instanceof RecyclerView) && !view.canScrollVertically(1)) {
            u.ab(view, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0079 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007a  */
    @Override // android.support.v4.widget.NestedScrollView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onScrollChanged(int r11, int r12, int r13, int r14) {
        /*
            r10 = this;
            super.onScrollChanged(r11, r12, r13, r14)
            r10.p = r12
            r0 = 0
            android.view.View r1 = r10.getChildAt(r0)
            if (r1 == 0) goto Lba
            int r2 = r10.j
            r3 = -10000000(0xffffffffff676980, float:-3.0759945E38)
            if (r2 == r3) goto L15
            goto Lba
        L15:
            r2 = 1
            if (r12 <= r14) goto L1a
            r3 = 1
            goto L1b
        L1a:
            r3 = 0
        L1b:
            long r4 = android.os.SystemClock.elapsedRealtime()
            long r6 = r10.n
            r10.n = r4
            if (r3 == 0) goto L35
            int r8 = r10.getScrollY()
            int r9 = r10.getMeasuredHeight()
            int r8 = r8 + r9
            int r9 = r1.getMeasuredHeight()
            if (r8 < r9) goto L3d
            goto L3b
        L35:
            int r8 = r10.getScrollY()
            if (r8 > 0) goto L3d
        L3b:
            r8 = 1
            goto L3e
        L3d:
            r8 = 0
        L3e:
            com.xunmeng.pinduoduo.app_search_common.d.b r9 = r10.k
            if (r9 == 0) goto L45
            r9.a(r11, r12, r13, r14)
        L45:
            if (r8 == 0) goto Lb9
            r8 = -10000000(0xffffffffff676980, double:NaN)
            r11 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r13 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r13 == 0) goto L64
            long r4 = r4 - r6
            r6 = 0
            int r13 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r13 <= 0) goto L64
            int r12 = r12 - r14
            float r12 = (float) r12
            r13 = 1065353216(0x3f800000, float:1.0)
            float r12 = r12 * r13
            float r13 = (float) r4
            float r12 = r12 / r13
            float r12 = java.lang.Math.abs(r12)
            goto L66
        L64:
            r12 = -1082130432(0xffffffffbf800000, float:-1.0)
        L66:
            int r11 = (r12 > r11 ? 1 : (r12 == r11 ? 0 : -1))
            if (r11 != 0) goto L6e
            int r11 = com.xunmeng.pinduoduo.app_search_common.b.a.I
            float r11 = (float) r11
            goto L72
        L6e:
            r11 = 1120403456(0x42c80000, float:100.0)
            float r11 = r11 * r12
        L72:
            int r12 = com.xunmeng.pinduoduo.app_search_common.b.a.d
            float r12 = (float) r12
            int r12 = (r11 > r12 ? 1 : (r11 == r12 ? 0 : -1))
            if (r12 > 0) goto L7a
            return
        L7a:
            int r12 = com.xunmeng.pinduoduo.app_search_common.b.a.I
            float r12 = (float) r12
            int r12 = (r11 > r12 ? 1 : (r11 == r12 ? 0 : -1))
            if (r12 <= 0) goto L84
            int r11 = com.xunmeng.pinduoduo.app_search_common.b.a.I
            float r11 = (float) r11
        L84:
            if (r3 == 0) goto L87
            float r11 = -r11
        L87:
            int r11 = (int) r11
            r12 = 2
            float[] r12 = new float[r12]
            r13 = 0
            r12[r0] = r13
            float r11 = (float) r11
            r12[r2] = r11
            java.lang.String r11 = "translationY"
            android.animation.ObjectAnimator r11 = android.animation.ObjectAnimator.ofFloat(r1, r11, r12)
            r10.i = r11
            if (r11 == 0) goto Lb9
            com.xunmeng.pinduoduo.app_search_common.widgets.OverEffectNestScrollView$1 r12 = new com.xunmeng.pinduoduo.app_search_common.widgets.OverEffectNestScrollView$1
            r12.<init>()
            r11.addListener(r12)
            android.animation.Animator r11 = r10.i
            android.view.animation.DecelerateInterpolator r12 = new android.view.animation.DecelerateInterpolator
            r12.<init>()
            r11.setInterpolator(r12)
            android.animation.Animator r11 = r10.i
            r12 = 150(0x96, double:7.4E-322)
            r11.setDuration(r12)
            android.animation.Animator r11 = r10.i
            r11.start()
        Lb9:
            return
        Lba:
            r10.q()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.app_search_common.widgets.OverEffectNestScrollView.onScrollChanged(int, int, int, int):void");
    }

    public void setMyScrollHeight(int i) {
        this.o = i;
    }

    public void setOnScrollChangedListener(com.xunmeng.pinduoduo.app_search_common.d.b bVar) {
        this.k = bVar;
    }

    @Override // android.support.v4.widget.NestedScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }
}
