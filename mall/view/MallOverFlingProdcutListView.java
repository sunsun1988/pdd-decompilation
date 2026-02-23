package com.xunmeng.pinduoduo.mall.view;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.xunmeng.pinduoduo.widget.nested.OverFlingRecyclerView;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MallOverFlingProdcutListView extends OverFlingRecyclerView {
    public static com.android.efix.a g;
    private float h;
    private float i;
    private final boolean j;

    @Override // com.xunmeng.pinduoduo.widget.nested.OverFlingRecyclerView, com.xunmeng.pinduoduo.app_base_ui.widget.PDDRecyclerView, android.support.v7.widget.RecyclerView, android.view.View
    public void onDraw(Canvas canvas) {
        if (com.android.efix.d.c(new Object[]{canvas}, this, g, false, 9794).f1422a) {
            return;
        }
        super.onDraw(canvas);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView, android.support.v7.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{motionEvent}, this, g, false, 9790);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (motionEvent.getAction() == 0) {
            this.h = motionEvent.getX();
            this.i = motionEvent.getY();
        } else {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (Math.abs(y - this.i) / Math.abs(x - this.h) > 3.0f) {
                if (!com.xunmeng.pinduoduo.mall.c.s.bM()) {
                    return true;
                }
            } else if (!com.xunmeng.pinduoduo.mall.c.s.bM()) {
                return Math.abs(y - this.i) > 100.0f;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // com.xunmeng.pinduoduo.widget.nested.OverFlingRecyclerView, com.xunmeng.pinduoduo.app_base_ui.widget.PDDRecyclerView, android.support.v7.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Integer(i), new Integer(i2), new Integer(i3), new Integer(i4)}, this, g, false, 9792).f1422a) {
            return;
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView, android.support.v7.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{motionEvent}, this, g, false, 9787);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (this.j && motionEvent.getActionMasked() == 2 && this.status == 4) {
            this.status = 2;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.support.v7.widget.RecyclerView, android.view.View
    public void scrollBy(int i, int i2) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2)}, this, g, false, 9798).f1422a) {
            return;
        }
        super.scrollBy(i, i2);
    }

    @Override // android.support.v7.widget.RecyclerView, android.view.View
    public void scrollTo(int i, int i2) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2)}, this, g, false, 9796).f1422a) {
            return;
        }
        super.scrollTo(i, i2);
    }

    @Override // android.support.v7.widget.RecyclerView
    public void scrollToPosition(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, g, false, 9795).f1422a) {
            return;
        }
        super.scrollToPosition(i);
    }

    public MallOverFlingProdcutListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.j = com.xunmeng.pinduoduo.mall.c.s.aw();
    }

    public MallOverFlingProdcutListView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.j = com.xunmeng.pinduoduo.mall.c.s.aw();
    }
}
