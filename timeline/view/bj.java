package com.xunmeng.pinduoduo.timeline.view;

import android.animation.ValueAnimator;

/* loaded from: classes6.dex */
public final /* synthetic */ class bj implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    static final ValueAnimator.AnimatorUpdateListener f24999a = new bj();

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        ProfileRefreshTipView.g(valueAnimator);
    }

    private bj() {
    }
}
