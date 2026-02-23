package com.xunmeng.pinduoduo.search.filter.exposed_filter;

import android.view.MotionEvent;
import android.view.View;
import com.xunmeng.pinduoduo.search.filter.exposed_filter.SearchExposedFilterViewController;

/* loaded from: classes5.dex */
public final /* synthetic */ class c implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    static final View.OnTouchListener f20151a = new c();

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return SearchExposedFilterViewController.a.g(view, motionEvent);
    }

    private c() {
    }
}
