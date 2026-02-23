package com.xunmeng.pinduoduo.power_stats_sdk.power_track;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class PTActiveRecord {
    private final long activatedTime;
    private final int curActivatedCount;
    private final String name;

    public String toString() {
        return "{name='" + this.name + "', activatedTime=" + this.activatedTime + ", curActivatedCount=" + this.curActivatedCount + '}';
    }

    public PTActiveRecord(String str, long j, int i) {
        this.name = str;
        this.activatedTime = j;
        this.curActivatedCount = i;
    }

    public int getActiveCount() {
        return this.curActivatedCount;
    }

    public String getName() {
        return this.name;
    }

    public long getTotal() {
        return this.activatedTime;
    }
}
