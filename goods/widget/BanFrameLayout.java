package com.xunmeng.pinduoduo.goods.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class BanFrameLayout extends FrameLayout {
    private boolean b;
    private boolean c;

    public void a() {
        this.b = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 1) {
            this.b = false;
        }
        if (action == 0) {
            this.c = false;
        } else if (this.c) {
            return false;
        } else {
            if (this.b) {
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setAction(3);
                super.dispatchTouchEvent(obtain);
                obtain.recycle();
                this.c = true;
                return false;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public BanFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public BanFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
