package com.xunmeng.pinduoduo.mall.r;

import android.content.Context;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.util.impr.Trackable;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d extends Trackable<com.xunmeng.pinduoduo.mall.filter.f> {
    private int b;

    public d(com.xunmeng.pinduoduo.mall.filter.f fVar, int i) {
        super(fVar);
        this.b = i;
    }

    public void a(Context context) {
        String str;
        super.track();
        EventTrackSafetyUtils.Builder pageElSn = EventTrackSafetyUtils.with(context).pageElSn(5128498);
        if (this.t != 0) {
            str = ((com.xunmeng.pinduoduo.mall.filter.f) this.t).f();
        } else {
            str = com.pushsdk.a.d;
        }
        pageElSn.append("class_value", str).append("class_idx", this.b).impr().track();
    }
}
