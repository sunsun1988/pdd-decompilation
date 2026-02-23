package com.xunmeng.pinduoduo.goods.widget;

import android.content.Context;
import android.support.v4.view.PagerAdapter;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.xunmeng.pinduoduo.widget.CustomViewPager;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class BanViewPager extends CustomViewPager {

    /* renamed from: a  reason: collision with root package name */
    private boolean f16237a;
    private boolean b;
    private final boolean c;
    private float d;
    private float e;
    private final boolean f;

    private void g(int i, int i2) {
        if (this.b || this.c) {
            int childCount = getChildCount();
            int i3 = 0;
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = getChildAt(i4);
                if (childAt != null && childAt.getVisibility() != 8) {
                    ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                    if (layoutParams.height == -2) {
                        measureChild(childAt, i, com.xunmeng.pinduoduo.goods.utils.b.f16221a);
                        int measuredHeight = childAt.getMeasuredHeight();
                        if (measuredHeight > i3) {
                            i3 = measuredHeight;
                        }
                    } else if (layoutParams.height > i3) {
                        i3 = layoutParams.height;
                    }
                }
            }
            if (i3 > 0) {
                this.b = false;
                getLayoutParams().height = i3;
                setMeasuredDimension(getMeasuredWidth(), i3);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.widget.CustomViewPager, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f) {
            int action = motionEvent.getAction();
            boolean z = true;
            if (action != 0) {
                if (action == 2) {
                    float abs = Math.abs(motionEvent.getX() - this.d);
                    float abs2 = Math.abs(motionEvent.getY() - this.e);
                    ViewParent parent = getParent();
                    if (abs <= abs2) {
                        z = false;
                    }
                    parent.requestDisallowInterceptTouchEvent(z);
                }
            } else {
                this.d = motionEvent.getX();
                this.e = motionEvent.getY();
                getParent().requestDisallowInterceptTouchEvent(true);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.support.v4.view.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.f16237a && super.onInterceptTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.widget.CustomViewPager, android.support.v4.view.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f16237a && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    public BanViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = com.xunmeng.pinduoduo.goods.util.j.x();
        this.f = com.xunmeng.pinduoduo.goods.util.j.t();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v4.view.ViewPager, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        g(i, i2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v4.view.ViewPager, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.b = true;
    }

    @Override // android.support.v4.view.ViewPager
    public void setAdapter(PagerAdapter pagerAdapter) {
        super.setAdapter(pagerAdapter);
        this.b = true;
    }

    public void setEnableResize(boolean z) {
        this.b = z;
    }

    public void setEnableSlide(boolean z) {
        this.f16237a = z;
    }
}
