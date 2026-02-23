package com.xunmeng.pinduoduo.timeline.photo_service.room.entity;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class TimelinePhoto {
    private String path;
    private Long pid;
    private String scene;
    private long ts;

    public String toString() {
        return "TimelinePhoto{pid=" + this.pid + ", path='" + this.path + "', scene='" + this.scene + "', ts=" + this.ts + '}';
    }

    public void setPath(String str) {
        this.path = str;
    }

    public void setPid(Long l) {
        this.pid = l;
    }

    public void setScene(String str) {
        this.scene = str;
    }

    public void setTs(long j) {
        this.ts = j;
    }

    public String getPath() {
        return this.path;
    }

    public Long getPid() {
        return this.pid;
    }

    public String getScene() {
        return this.scene;
    }

    public long getTs() {
        return this.ts;
    }
}
