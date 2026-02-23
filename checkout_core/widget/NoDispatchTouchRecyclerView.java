package com.xunmeng.pinduoduo.checkout_core.widget;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.MotionEvent;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class NoDispatchTouchRecyclerView extends RecyclerView {

    /* renamed from: a  reason: collision with root package name */
    private boolean f13257a;

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f13257a) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setNoDispatchTouch(boolean z) {
        this.f13257a = z;
    }

    public NoDispatchTouchRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public NoDispatchTouchRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
