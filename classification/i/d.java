package com.xunmeng.pinduoduo.classification.i;

import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.util.impr.Trackable;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d extends Trackable<com.xunmeng.pinduoduo.classification.entity.j> {
    private final int b;

    public void a(PDDFragment pDDFragment) {
        if (this.t == 0) {
            return;
        }
        EventTrackSafetyUtils.with(pDDFragment).pageElSn(6478393).appendSafely("opt_id", ((com.xunmeng.pinduoduo.classification.entity.j) this.t).a()).appendSafely("opt_idx", (Object) Integer.valueOf(this.b)).impr().track();
    }

    public d(com.xunmeng.pinduoduo.classification.entity.j jVar, int i) {
        super(jVar);
        this.b = i;
    }
}
