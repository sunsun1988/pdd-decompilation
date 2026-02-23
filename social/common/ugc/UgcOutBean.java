package com.xunmeng.pinduoduo.social.common.ugc;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class UgcOutBean {
    @SerializedName("out_id")
    private String outId;
    private long time;
    @SerializedName("timeline_audit_status")
    private int timelineAuditStatus;
    @SerializedName("timeline_type")
    private int timelineType;

    public void setOutId(String str) {
        this.outId = str;
    }

    public void setTime(long j) {
        this.time = j;
    }

    public void setTimelineAuditStatus(int i) {
        this.timelineAuditStatus = i;
    }

    public void setTimelineType(int i) {
        this.timelineType = i;
    }

    public String getOutId() {
        return this.outId;
    }

    public long getTime() {
        return this.time;
    }

    public int getTimelineAuditStatus() {
        return this.timelineAuditStatus;
    }

    public int getTimelineType() {
        return this.timelineType;
    }
}
