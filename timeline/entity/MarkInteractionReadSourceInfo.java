package com.xunmeng.pinduoduo.timeline.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class MarkInteractionReadSourceInfo {
    @SerializedName("soc_from")
    private int socFrom;
    @SerializedName(Consts.PAGE_SOURCE)
    private int source;

    public String toString() {
        return "MarkInteractionReadSourceInfo{socFrom=" + this.socFrom + ", source=" + this.source + '}';
    }

    public void setSocFrom(int i) {
        this.socFrom = i;
    }

    public void setSource(int i) {
        this.source = i;
    }

    public int getSocFrom() {
        return this.socFrom;
    }

    public int getSource() {
        return this.source;
    }
}
