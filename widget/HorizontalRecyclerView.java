package com.xunmeng.pinduoduo.widget;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewParent;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_base_ui.widget.PDDRecyclerView;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class HorizontalRecyclerView extends PDDRecyclerView {

    /* renamed from: a  reason: collision with root package name */
    private int f26187a;
    private int b;
    private int c;

    public HorizontalRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public HorizontalRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f26187a = -1;
    }

    @Override // android.support.v7.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        if (layoutManager == null) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        if (!AbTest.instance().isFlowControl("ab_h_rv_enable_4910", true)) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        if (!layoutManager.canScrollHorizontally()) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        ViewParent parent = getParent();
        if (parent == null) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        try {
            if (actionMasked != 0) {
                if (actionMasked != 2) {
                    if (actionMasked != 5) {
                        return super.onInterceptTouchEvent(motionEvent);
                    }
                    this.f26187a = motionEvent.getPointerId(actionIndex);
                    this.b = (int) (motionEvent.getX(actionIndex) + 0.5f);
                    this.c = (int) (motionEvent.getY(actionIndex) + 0.5f);
                    return super.onInterceptTouchEvent(motionEvent);
                }
                int findPointerIndex = motionEvent.findPointerIndex(this.f26187a);
                if (findPointerIndex < 0) {
                    return false;
                }
                int x = (int) (motionEvent.getX(findPointerIndex) + 0.5f);
                int y = (int) (motionEvent.getY(findPointerIndex) + 0.5f);
                if (getScrollState() != 1) {
                    if (Math.abs(y - this.c) > Math.abs(x - this.b)) {
                        parent.requestDisallowInterceptTouchEvent(false);
                    } else {
                        parent.requestDisallowInterceptTouchEvent(true);
                    }
                }
                return super.onInterceptTouchEvent(motionEvent);
            }
            this.f26187a = motionEvent.getPointerId(0);
            this.b = (int) (motionEvent.getX() + 0.5f);
            this.c = (int) (motionEvent.getY() + 0.5f);
            parent.requestDisallowInterceptTouchEvent(true);
            return super.onInterceptTouchEvent(motionEvent);
        } catch (Exception e) {
            Logger.logE("HorizontalRecyclerView", com.xunmeng.pinduoduo.aop_defensor.l.s(e), "0");
            return super.onInterceptTouchEvent(motionEvent);
        }
    }
}
