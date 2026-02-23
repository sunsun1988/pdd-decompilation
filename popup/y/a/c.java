package com.xunmeng.pinduoduo.popup.y.a;

import android.view.MotionEvent;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {
    private com.xunmeng.pinduoduo.popup.highlayer.b.a d;

    public void c() {
        this.d = null;
    }

    public void a(MotionEvent motionEvent) {
        if (this.d != null && motionEvent.getAction() == 0) {
            this.d.a();
        }
    }

    public void b(com.xunmeng.pinduoduo.popup.highlayer.b.a aVar) {
        this.d = aVar;
    }
}
