package com.xunmeng.pinduoduo.social.topic.g;

import android.content.Context;
import android.os.SystemClock;
import com.xunmeng.android_ui.tablayout.e;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.TabBarViewTrackableManager;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a extends TabBarViewTrackableManager {

    /* renamed from: a  reason: collision with root package name */
    private long f22603a;

    @Override // com.xunmeng.pinduoduo.util.impr.TabBarViewTrackableManager, com.xunmeng.pinduoduo.util.impr.TrackableManager
    public boolean isIdle() {
        if (SystemClock.uptimeMillis() - this.f22603a >= 3000) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.TabBarViewTrackableManager, com.xunmeng.pinduoduo.widget.nested.a.c
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        this.f22603a = SystemClock.uptimeMillis();
        super.onScrollChanged(i, i2, i3, i4);
    }

    public a(Context context, e eVar, ITrack iTrack) {
        super(context, eVar, iTrack);
    }
}
