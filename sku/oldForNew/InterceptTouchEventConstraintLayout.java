package com.xunmeng.pinduoduo.sku.oldForNew;

import android.content.Context;
import android.support.constraint.ConstraintLayout;
import android.util.AttributeSet;
import android.view.MotionEvent;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class InterceptTouchEventConstraintLayout extends ConstraintLayout {
    private boolean n;

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.n) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public InterceptTouchEventConstraintLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public void setIntercept(boolean z) {
        this.n = z;
    }

    public InterceptTouchEventConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
