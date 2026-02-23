package com.xunmeng.pinduoduo.amui.clip.impl;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.Checkable;
import com.xunmeng.pinduoduo.amui.clip.a.a;
import com.xunmeng.pinduoduo.amui.clip.b.a;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleConstraintLayout;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ClipConstraintLayout extends FlexibleConstraintLayout implements Checkable, a {
    com.xunmeng.pinduoduo.amui.clip.b.a n;

    public ClipConstraintLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setRadius(int i) {
        for (int i2 = 0; i2 < this.n.f6389a.length; i2++) {
            this.n.f6389a[i2] = i;
        }
        invalidate();
    }

    @Override // android.support.constraint.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        canvas.saveLayer(this.n.k, null, 31);
        super.dispatchDraw(canvas);
        this.n.q(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        if (this.n.i) {
            canvas.saveLayer(this.n.k, null, 31);
            super.draw(canvas);
            this.n.s(canvas);
            canvas.restore();
            return;
        }
        super.draw(canvas);
    }

    public float getBottomLeftRadius() {
        return this.n.f6389a[4];
    }

    public float getBottomRightRadius() {
        return this.n.f6389a[6];
    }

    public int getStrokeColor() {
        return this.n.f;
    }

    public int getStrokeWidth() {
        return this.n.h;
    }

    public float getTopLeftRadius() {
        return this.n.f6389a[0];
    }

    public float getTopRightRadius() {
        return this.n.f6389a[2];
    }

    @Override // android.view.View
    public void invalidate() {
        com.xunmeng.pinduoduo.amui.clip.b.a aVar = this.n;
        if (aVar != null) {
            aVar.p(this);
        }
        super.invalidate();
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.n.l;
    }

    public void setBottomLeftRadius(int i) {
        float f = i;
        this.n.f6389a[6] = f;
        this.n.f6389a[7] = f;
        invalidate();
    }

    public void setBottomRightRadius(int i) {
        float f = i;
        this.n.f6389a[4] = f;
        this.n.f6389a[5] = f;
        invalidate();
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (this.n.l != z) {
            this.n.l = z;
            refreshDrawableState();
            if (this.n.m != null) {
                this.n.m.a(this, this.n.l);
            }
        }
    }

    public void setOnCheckedChangeListener(a.InterfaceC0343a interfaceC0343a) {
        this.n.m = interfaceC0343a;
    }

    @Override // com.xunmeng.pinduoduo.amui.clip.a.a
    public void setStrokeColor(int i) {
        this.n.f = i;
        invalidate();
    }

    public void setStrokeWidth(int i) {
        this.n.h = i;
        invalidate();
    }

    public void setTopLeftRadius(int i) {
        float f = i;
        this.n.f6389a[0] = f;
        this.n.f6389a[1] = f;
        invalidate();
    }

    public void setTopRightRadius(int i) {
        float f = i;
        this.n.f6389a[2] = f;
        this.n.f6389a[3] = f;
        invalidate();
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.n.l);
    }

    public ClipConstraintLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        com.xunmeng.pinduoduo.amui.clip.b.a aVar = new com.xunmeng.pinduoduo.amui.clip.b.a();
        this.n = aVar;
        aVar.n(context, attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0 && !this.n.j.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            return false;
        }
        if (action != 0 && action != 1) {
            if (action == 3) {
                setPressed(false);
                refreshDrawableState();
            }
        } else {
            refreshDrawableState();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        this.n.t(this);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.n.o(this, i, i2);
    }
}
