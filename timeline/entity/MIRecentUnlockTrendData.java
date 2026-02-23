package com.xunmeng.pinduoduo.timeline.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.social.common.entity.Moment;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class MIRecentUnlockTrendData extends MIBaseData {
    @SerializedName("timeline")
    private Moment timeline;

    public void setTimeline(Moment moment) {
        this.timeline = moment;
    }

    public Moment getTimeline() {
        return this.timeline;
    }
}
