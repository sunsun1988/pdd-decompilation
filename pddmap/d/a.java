package com.xunmeng.pinduoduo.pddmap.d;

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    protected final Context f19013a;
    public boolean b;
    protected MotionEvent c;
    protected MotionEvent d;
    protected float e;
    protected float f;
    public long g;

    protected abstract void i(int i, MotionEvent motionEvent);

    protected abstract void j(int i, MotionEvent motionEvent);

    /* JADX INFO: Access modifiers changed from: protected */
    public void k(MotionEvent motionEvent) {
        MotionEvent motionEvent2 = this.c;
        MotionEvent motionEvent3 = this.d;
        if (motionEvent3 != null) {
            motionEvent3.recycle();
            this.d = null;
        }
        this.d = MotionEvent.obtain(motionEvent);
        this.g = motionEvent.getEventTime() - motionEvent2.getEventTime();
        this.e = motionEvent.getPressure(motionEvent.getActionIndex());
        this.f = motionEvent2.getPressure(motionEvent2.getActionIndex());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void l() {
        MotionEvent motionEvent = this.c;
        if (motionEvent != null) {
            motionEvent.recycle();
            this.c = null;
        }
        MotionEvent motionEvent2 = this.d;
        if (motionEvent2 != null) {
            motionEvent2.recycle();
            this.d = null;
        }
        this.b = false;
    }

    public a(Context context) {
        this.f19013a = context;
    }

    public boolean h(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (!this.b) {
            i(actionMasked, motionEvent);
            return true;
        }
        j(actionMasked, motionEvent);
        return true;
    }
}
