package com.xunmeng.pinduoduo.mall.r;

import android.content.Context;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.util.impr.Trackable;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e extends Trackable<com.xunmeng.pinduoduo.mall.filter.f> {
    private int b;

    public e(com.xunmeng.pinduoduo.mall.filter.f fVar, int i) {
        super(fVar);
        this.b = i;
    }

    public void a(Context context) {
        String str;
        super.track();
        EventTrackSafetyUtils.Builder pageElSn = EventTrackSafetyUtils.with(context).pageElSn(5128499);
        if (this.t != 0) {
            str = ((com.xunmeng.pinduoduo.mall.filter.f) this.t).f();
        } else {
            str = com.pushsdk.a.d;
        }
        pageElSn.append("size_value", str).append("size_idx", this.b).impr().track();
    }
}
