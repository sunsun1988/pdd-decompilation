package com.xunmeng.pinduoduo.timeline.entity;

import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.util.impr.Trackable;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class MomentTrackable extends Trackable<Moment> {
    public int idx;
    public int index;

    public MomentTrackable(Moment moment, String str, int i) {
        super(moment, str);
        this.idx = i;
        this.index = i;
    }

    public MomentTrackable(Moment moment, String str, int i, int i2) {
        super(moment, str);
        this.idx = i;
        this.index = i2;
    }
}
