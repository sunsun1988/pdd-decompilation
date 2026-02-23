package com.xunmeng.pinduoduo.mall;

import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes5.dex */
public final /* synthetic */ class f implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    static final View.OnTouchListener f17622a = new f();

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return MallFragment.dN(view, motionEvent);
    }

    private f() {
    }
}
