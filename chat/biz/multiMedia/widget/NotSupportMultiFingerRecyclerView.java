package com.xunmeng.pinduoduo.chat.biz.multiMedia.widget;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.MotionEvent;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class NotSupportMultiFingerRecyclerView extends RecyclerView {

    /* renamed from: a  reason: collision with root package name */
    private float f9681a;
    private float b;
    private boolean c;

    public NotSupportMultiFingerRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = true;
    }

    public NotSupportMultiFingerRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.c = true;
    }

    @Override // android.support.v7.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() >= 2) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 2) {
                float x = motionEvent.getX();
                if (Math.abs(this.b - motionEvent.getY()) > Math.abs(this.f9681a - x)) {
                    this.c = false;
                    return false;
                } else if (!this.c) {
                    return false;
                }
            }
        } else {
            this.c = true;
            this.f9681a = motionEvent.getX();
            this.b = motionEvent.getY();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }
}
