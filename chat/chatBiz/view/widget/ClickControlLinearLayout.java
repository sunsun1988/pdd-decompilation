package com.xunmeng.pinduoduo.chat.chatBiz.view.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ClickControlLinearLayout extends LinearLayout {

    /* renamed from: a  reason: collision with root package name */
    private boolean f10497a;

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.f10497a) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public ClickControlLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f10497a = false;
    }

    public ClickControlLinearLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f10497a = false;
    }

    public void setInterceptClick(boolean z) {
        this.f10497a = z;
    }
}
