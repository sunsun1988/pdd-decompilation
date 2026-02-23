package com.xunmeng.pinduoduo.mall.r;

import android.content.Context;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.util.impr.Trackable;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class f extends Trackable<Integer> {
    public f(int i) {
        super(Integer.valueOf(i));
    }

    public void a(Context context) {
        super.track();
        EventTrackSafetyUtils.with(context).pageElSn(p.b((Integer) this.t)).impr().track();
    }
}
