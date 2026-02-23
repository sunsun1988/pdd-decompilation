package com.xunmeng.pinduoduo.timeline.remindlist.entity;

import com.xunmeng.pinduoduo.util.impr.Trackable;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class RemindTrackable extends Trackable<Remind> {
    public int idx;

    public RemindTrackable(Remind remind, int i) {
        super(remind);
        this.idx = i;
    }
}
