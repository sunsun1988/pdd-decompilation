package com.xunmeng.pinduoduo.timeline.widget.danmu;

import android.animation.TimeInterpolator;

/* loaded from: classes6.dex */
public final /* synthetic */ class a implements TimeInterpolator {

    /* renamed from: a  reason: collision with root package name */
    static final TimeInterpolator f25056a = new a();

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        return BaseDanMuContainer.lambda$setLayoutTransition$0$BaseDanMuContainer(f);
    }

    private a() {
    }
}
