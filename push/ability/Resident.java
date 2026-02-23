package com.xunmeng.pinduoduo.push.ability;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class Resident extends BaseAbility {
    @SerializedName(Consts.DURATION)
    private long duration;

    @Override // com.xunmeng.pinduoduo.push.ability.BaseAbility
    public /* bridge */ /* synthetic */ int getEnable() {
        return super.getEnable();
    }

    public void setDuration(long j) {
        this.duration = j;
    }

    @Override // com.xunmeng.pinduoduo.push.ability.BaseAbility
    public /* bridge */ /* synthetic */ void setEnable(int i) {
        super.setEnable(i);
    }

    public long getDuration() {
        return this.duration;
    }
}
