package com.xunmeng.pinduoduo.lego.v8.view.viewPager;

import android.content.Context;
import android.support.v4.view.ViewPager;
import android.view.MotionEvent;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class LegoViewPager extends ViewPager {

    /* renamed from: a  reason: collision with root package name */
    private boolean f16980a;

    @Override // android.support.v4.view.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.f16980a) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.support.v4.view.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f16980a) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    public LegoViewPager(Context context) {
        super(context);
    }

    public void setDisableScroll(boolean z) {
        this.f16980a = z;
    }
}
