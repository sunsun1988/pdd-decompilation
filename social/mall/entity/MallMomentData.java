package com.xunmeng.pinduoduo.social.mall.entity;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MallMomentData {
    @SerializedName("broadcast")
    private MallMoment mallMoment;

    public void setMallMoment(MallMoment mallMoment) {
        this.mallMoment = mallMoment;
    }

    public MallMoment getMallMoment() {
        return this.mallMoment;
    }
}
