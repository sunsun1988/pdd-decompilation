package com.xunmeng.pinduoduo.image_search.widget;

import android.view.animation.Interpolator;

/* loaded from: classes4.dex */
public final /* synthetic */ class d implements Interpolator {

    /* renamed from: a  reason: collision with root package name */
    static final Interpolator f16613a = new d();

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        return ImageSearchNestedScrollContainer.g(f);
    }

    private d() {
    }
}
