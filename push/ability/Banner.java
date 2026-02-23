package com.xunmeng.pinduoduo.push.ability;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class Banner extends BaseAbility {
    @SerializedName("close_strategy")
    private int bannerCloseStrategy;
    @SerializedName("disable_system_banner")
    private int disableSystemBanner;
    @SerializedName(Consts.DURATION)
    private int duration;

    @Override // com.xunmeng.pinduoduo.push.ability.BaseAbility
    public /* bridge */ /* synthetic */ int getEnable() {
        return super.getEnable();
    }

    public void setBannerCloseStrategy(int i) {
        this.bannerCloseStrategy = i;
    }

    public void setDisableSystemBanner(int i) {
        this.disableSystemBanner = i;
    }

    public void setDuration(int i) {
        this.duration = i;
    }

    @Override // com.xunmeng.pinduoduo.push.ability.BaseAbility
    public /* bridge */ /* synthetic */ void setEnable(int i) {
        super.setEnable(i);
    }

    public int getBannerCloseStrategy() {
        return this.bannerCloseStrategy;
    }

    public int getDisableSystemBanner() {
        return this.disableSystemBanner;
    }

    public int getDuration() {
        return this.duration;
    }
}
