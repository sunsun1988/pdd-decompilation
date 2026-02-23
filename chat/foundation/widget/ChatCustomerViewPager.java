package com.xunmeng.pinduoduo.chat.foundation.widget;

import android.content.Context;
import android.support.v4.view.ViewPager;
import android.util.AttributeSet;
import android.view.MotionEvent;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ChatCustomerViewPager extends ViewPager {

    /* renamed from: a  reason: collision with root package name */
    private boolean f11393a;

    @Override // android.support.v4.view.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.f11393a) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // android.support.v4.view.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f11393a) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    public ChatCustomerViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f11393a = true;
    }

    public void setCanScroll(boolean z) {
        this.f11393a = z;
    }
}
