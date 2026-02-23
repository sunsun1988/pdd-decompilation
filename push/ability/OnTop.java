package com.xunmeng.pinduoduo.push.ability;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class OnTop extends BaseAbility {
    @SerializedName("disable_duration")
    private int disableDuration;
    @SerializedName("disable_timing")
    private int disableTiming;
    @SerializedName(Consts.DURATION)
    private long duration;
    @SerializedName("priority")
    private int priority;

    @Override // com.xunmeng.pinduoduo.push.ability.BaseAbility
    public /* bridge */ /* synthetic */ int getEnable() {
        return super.getEnable();
    }

    public void setDisableDuration(int i) {
        this.disableDuration = i;
    }

    public void setDisableTiming(int i) {
        this.disableTiming = i;
    }

    public void setDuration(long j) {
        this.duration = j;
    }

    @Override // com.xunmeng.pinduoduo.push.ability.BaseAbility
    public /* bridge */ /* synthetic */ void setEnable(int i) {
        super.setEnable(i);
    }

    public void setPriority(int i) {
        this.priority = i;
    }

    public int getDisableDuration() {
        return this.disableDuration;
    }

    public int getDisableTiming() {
        return this.disableTiming;
    }

    public long getDuration() {
        return this.duration;
    }

    public int getPriority() {
        return this.priority;
    }
}
