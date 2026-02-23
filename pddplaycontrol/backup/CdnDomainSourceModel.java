package com.xunmeng.pinduoduo.pddplaycontrol.backup;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class CdnDomainSourceModel {
    @SerializedName("host")
    private String host;
    @SerializedName("weight")
    private double weight;

    public void setDomain(String str) {
        this.host = str;
    }

    public void setWeight(double d) {
        this.weight = d;
    }

    public String getDomain() {
        return this.host;
    }

    public double getWeight() {
        return this.weight;
    }
}
