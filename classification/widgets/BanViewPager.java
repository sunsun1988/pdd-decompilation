package com.xunmeng.pinduoduo.classification.widgets;

import android.content.Context;
import android.support.v4.view.ViewPager;
import android.util.AttributeSet;
import android.view.MotionEvent;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class BanViewPager extends ViewPager {

    /* renamed from: a  reason: collision with root package name */
    private boolean f13322a;

    @Override // android.support.v4.view.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.f13322a && super.onInterceptTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override // android.support.v4.view.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f13322a && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    public BanViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f13322a = true;
    }

    public void setSlideEnable(boolean z) {
        this.f13322a = z;
    }
}
