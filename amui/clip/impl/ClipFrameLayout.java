package com.xunmeng.pinduoduo.amui.clip.impl;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.Checkable;
import com.xunmeng.pinduoduo.amui.clip.a.a;
import com.xunmeng.pinduoduo.amui.clip.b.a;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleFrameLayout;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ClipFrameLayout extends FlexibleFrameLayout implements Checkable, a {

    /* renamed from: a  reason: collision with root package name */
    com.xunmeng.pinduoduo.amui.clip.b.a f6390a;

    public ClipFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setRadius(int i) {
        for (int i2 = 0; i2 < this.f6390a.f6389a.length; i2++) {
            this.f6390a.f6389a[i2] = i;
        }
        invalidate();
    }

    public void b(boolean z) {
        this.f6390a.d = z;
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        canvas.saveLayer(this.f6390a.k, null, 31);
        super.dispatchDraw(canvas);
        this.f6390a.q(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        if (this.f6390a.i) {
            canvas.saveLayer(this.f6390a.k, null, 31);
            super.draw(canvas);
            this.f6390a.s(canvas);
            canvas.restore();
            return;
        }
        super.draw(canvas);
    }

    public float getBottomLeftRadius() {
        return this.f6390a.f6389a[4];
    }

    public float getBottomRightRadius() {
        return this.f6390a.f6389a[6];
    }

    public int getStrokeColor() {
        return this.f6390a.f;
    }

    public int getStrokeWidth() {
        return this.f6390a.h;
    }

    public float getTopLeftRadius() {
        return this.f6390a.f6389a[0];
    }

    public float getTopRightRadius() {
        return this.f6390a.f6389a[2];
    }

    @Override // android.view.View
    public void invalidate() {
        com.xunmeng.pinduoduo.amui.clip.b.a aVar = this.f6390a;
        if (aVar != null) {
            aVar.p(this);
        }
        super.invalidate();
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f6390a.l;
    }

    public void setBottomLeftRadius(int i) {
        float f = i;
        this.f6390a.f6389a[6] = f;
        this.f6390a.f6389a[7] = f;
        invalidate();
    }

    public void setBottomRightRadius(int i) {
        float f = i;
        this.f6390a.f6389a[4] = f;
        this.f6390a.f6389a[5] = f;
        invalidate();
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (this.f6390a.l != z) {
            this.f6390a.l = z;
            refreshDrawableState();
            if (this.f6390a.m != null) {
                this.f6390a.m.a(this, this.f6390a.l);
            }
        }
    }

    public void setOnCheckedChangeListener(a.InterfaceC0343a interfaceC0343a) {
        this.f6390a.m = interfaceC0343a;
    }

    @Override // com.xunmeng.pinduoduo.amui.clip.a.a
    public void setStrokeColor(int i) {
        this.f6390a.f = i;
        invalidate();
    }

    public void setStrokeWidth(int i) {
        this.f6390a.h = i;
        invalidate();
    }

    public void setTopLeftRadius(int i) {
        float f = i;
        this.f6390a.f6389a[0] = f;
        this.f6390a.f6389a[1] = f;
        invalidate();
    }

    public void setTopRightRadius(int i) {
        float f = i;
        this.f6390a.f6389a[2] = f;
        this.f6390a.f6389a[3] = f;
        invalidate();
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.f6390a.l);
    }

    public ClipFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        com.xunmeng.pinduoduo.amui.clip.b.a aVar = new com.xunmeng.pinduoduo.amui.clip.b.a();
        this.f6390a = aVar;
        aVar.n(context, attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0 && !this.f6390a.j.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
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
        this.f6390a.t(this);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f6390a.o(this, i, i2);
    }
}
