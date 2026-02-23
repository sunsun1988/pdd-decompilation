package com.xunmeng.pinduoduo.goods.holder;

import android.animation.ValueAnimator;

/* loaded from: classes4.dex */
public final /* synthetic */ class q implements Runnable {
    private final ValueAnimator b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Runnable a(ValueAnimator valueAnimator) {
        return new q(valueAnimator);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.start();
    }

    private q(ValueAnimator valueAnimator) {
        this.b = valueAnimator;
    }
}
