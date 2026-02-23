package com.xunmeng.pinduoduo.pddmap.d;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.ViewConfiguration;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class d extends a {
    private final float n;
    private float o;
    public float p;
    public float q;
    public float r;
    public float s;
    private float v;
    private float w;
    private float x;

    @Override // com.xunmeng.pinduoduo.pddmap.d.a
    protected abstract void i(int i, MotionEvent motionEvent);

    @Override // com.xunmeng.pinduoduo.pddmap.d.a
    protected abstract void j(int i, MotionEvent motionEvent);

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean m(MotionEvent motionEvent) {
        boolean z;
        DisplayMetrics displayMetrics = this.f19013a.getResources().getDisplayMetrics();
        this.o = displayMetrics.widthPixels - this.n;
        float f = this.n;
        float f2 = displayMetrics.heightPixels - f;
        this.v = f2;
        float f3 = this.o;
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        float t = t(motionEvent, 1);
        float u = u(motionEvent, 1);
        boolean z2 = false;
        if (rawX >= f && rawY >= f && rawX <= f3 && rawY <= f2) {
            z = false;
        } else {
            z = true;
        }
        z2 = (t < f || u < f || t > f3 || u > f2) ? true : true;
        if ((z && z2) || z) {
            return true;
        }
        return z2;
    }

    public d(Context context) {
        super(context);
        this.n = ViewConfiguration.get(context).getScaledEdgeSlop();
    }

    protected static float t(MotionEvent motionEvent, int i) {
        float x = motionEvent.getX() - motionEvent.getRawX();
        if (i < motionEvent.getPointerCount()) {
            return motionEvent.getX(i) - x;
        }
        return 0.0f;
    }

    protected static float u(MotionEvent motionEvent, int i) {
        float y = motionEvent.getY() - motionEvent.getRawY();
        if (i < motionEvent.getPointerCount()) {
            return motionEvent.getY(i) - y;
        }
        return 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.pddmap.d.a
    public void k(MotionEvent motionEvent) {
        super.k(motionEvent);
        MotionEvent motionEvent2 = this.c;
        this.w = -1.0f;
        this.x = -1.0f;
        float x = motionEvent2.getX(0);
        float y = motionEvent2.getY(0);
        this.p = motionEvent2.getX(1) - x;
        this.q = motionEvent2.getY(1) - y;
        float x2 = motionEvent.getX(0);
        float y2 = motionEvent.getY(0);
        this.r = motionEvent.getX(1) - x2;
        this.s = motionEvent.getY(1) - y2;
    }
}
