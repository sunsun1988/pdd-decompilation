package com.xunmeng.pinduoduo.social.common.looper;

import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes5.dex */
public final /* synthetic */ class a implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    static final View.OnTouchListener f21851a = new a();

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return LooperDanmuContainer.lambda$init$0$LooperDanmuContainer(view, motionEvent);
    }

    private a() {
    }
}
