package com.xunmeng.pinduoduo.wallet.common.widget.span;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class e implements c {
    private float c;
    private float d;
    private int b = -1;
    private boolean e = false;

    /* renamed from: a  reason: collision with root package name */
    public boolean f25706a = false;

    @Override // com.xunmeng.pinduoduo.wallet.common.widget.span.c
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (this.b < 0) {
            this.b = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        }
        int action = motionEvent.getAction();
        boolean z = false;
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3) {
                        this.f25706a = true;
                    }
                } else {
                    if (Math.abs(motionEvent.getY() - this.d) + Math.abs(motionEvent.getX() - this.c) <= this.b) {
                        z = true;
                    }
                    this.e = z;
                    this.f25706a = !z;
                }
            }
            this.e = false;
        } else {
            this.c = motionEvent.getX();
            this.d = motionEvent.getY();
            this.e = true;
            this.f25706a = false;
        }
        return this.e;
    }
}
