package com.xunmeng.pinduoduo.timeline.entity;

import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.util.impr.Trackable;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class MomentInteractionActionTrackable extends Trackable<Integer> {
    private final Moment moment;

    public MomentInteractionActionTrackable(Moment moment, int i, String str) {
        super(Integer.valueOf(i), str);
        this.moment = moment;
    }

    public Moment getMoment() {
        return this.moment;
    }
}
