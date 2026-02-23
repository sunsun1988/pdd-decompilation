package com.xunmeng.pinduoduo.search.widgets;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.MotionEvent;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class StopScrollNormalRecyclerView extends RecyclerView {

    /* renamed from: a  reason: collision with root package name */
    private boolean f20503a;
    private int b;
    private int c;

    @Override // android.support.v7.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.f20503a) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // android.support.v7.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f20503a) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    public StopScrollNormalRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f20503a = true;
    }

    public StopScrollNormalRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f20503a = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 2) {
                if (Math.abs(((int) motionEvent.getX()) - this.b) > Math.abs(((int) motionEvent.getY()) - this.c)) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                } else {
                    getParent().requestDisallowInterceptTouchEvent(false);
                }
            }
        } else {
            this.b = (int) motionEvent.getX();
            this.c = (int) motionEvent.getY();
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setScroll(boolean z) {
        this.f20503a = z;
    }
}
