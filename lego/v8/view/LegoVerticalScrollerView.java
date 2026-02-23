package com.xunmeng.pinduoduo.lego.v8.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ScrollView;
import com.facebook.yoga.YogaOverflow;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class LegoVerticalScrollerView extends ScrollView {

    /* renamed from: a  reason: collision with root package name */
    private i f16960a;
    private boolean b;
    private YogaOverflow c;

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        if (this.c == YogaOverflow.HIDDEN) {
            Rect rect = new Rect();
            getDrawingRect(rect);
            canvas.clipRect(rect);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.b) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.ScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.b) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    public LegoVerticalScrollerView(Context context) {
        super(context);
        this.b = true;
    }

    public LegoVerticalScrollerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = true;
    }

    public LegoVerticalScrollerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b = true;
    }

    @Override // android.view.View
    protected void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        i iVar = this.f16960a;
        if (iVar != null) {
            iVar.b(i, i2, i3, i4);
        }
    }

    public void setOnScrollChangedListener(i iVar) {
        this.f16960a = iVar;
    }

    public void setOverFlow(YogaOverflow yogaOverflow) {
        this.c = yogaOverflow;
    }

    public void setScrollable(boolean z) {
        this.b = z;
    }
}
