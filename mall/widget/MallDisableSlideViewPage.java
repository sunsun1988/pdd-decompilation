package com.xunmeng.pinduoduo.mall.widget;

import android.content.Context;
import android.support.v4.view.ViewPager;
import android.util.AttributeSet;
import android.view.MotionEvent;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class MallDisableSlideViewPage extends ViewPager {
    private boolean slideEnable;

    @Override // android.support.v4.view.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.slideEnable) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // android.support.v4.view.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.slideEnable) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    public MallDisableSlideViewPage(Context context) {
        super(context);
        this.slideEnable = true;
    }

    public MallDisableSlideViewPage(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.slideEnable = true;
    }

    public void setSlideEnable(boolean z) {
        this.slideEnable = z;
    }
}
