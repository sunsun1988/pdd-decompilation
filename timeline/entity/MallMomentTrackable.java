package com.xunmeng.pinduoduo.timeline.entity;

import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.util.impr.Trackable;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class MallMomentTrackable extends Trackable<Moment> {
    public int idx;

    public MallMomentTrackable(Moment moment, int i, String str) {
        super(moment, str);
        this.idx = i;
    }
}
