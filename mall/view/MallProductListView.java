package com.xunmeng.pinduoduo.mall.view;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MallProductListView extends ProductListView {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f17892a;
    private float b;
    private float c;
    private ViewConfiguration d;

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.PDDRecyclerView, android.support.v7.widget.RecyclerView, android.view.View
    public void onDraw(Canvas canvas) {
        if (com.android.efix.d.c(new Object[]{canvas}, this, f17892a, false, 9808).f1422a) {
            return;
        }
        super.onDraw(canvas);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView, android.support.v7.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{motionEvent}, this, f17892a, false, 9797);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        int action = motionEvent.getAction();
        if (this.d == null) {
            this.d = new ViewConfiguration();
        }
        if (action == 0) {
            this.b = motionEvent.getX();
            this.c = motionEvent.getY();
        } else {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int i = ((Math.abs(y - this.c) / Math.abs(x - this.b)) > 10.0f ? 1 : ((Math.abs(y - this.c) / Math.abs(x - this.b)) == 10.0f ? 0 : -1));
            if (Math.abs(y - this.c) / Math.abs(x - this.b) > 3.0f) {
                if (!com.xunmeng.pinduoduo.mall.c.s.bM()) {
                    return true;
                }
            } else if (!com.xunmeng.pinduoduo.mall.c.s.bM()) {
                return Math.abs(y - this.c) > 100.0f;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.PDDRecyclerView, android.support.v7.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Integer(i), new Integer(i2), new Integer(i3), new Integer(i4)}, this, f17892a, false, 9806).f1422a) {
            return;
        }
        try {
            super.onLayout(z, i, i2, i3, i4);
        } catch (Exception e) {
            Logger.e("ProductListView", e);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView, android.support.v7.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{motionEvent}, this, f17892a, false, 9804);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return super.onTouchEvent(motionEvent);
    }

    public MallProductListView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public MallProductListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
