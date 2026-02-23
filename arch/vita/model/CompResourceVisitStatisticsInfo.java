package com.xunmeng.pinduoduo.arch.vita.model;

import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class CompResourceVisitStatisticsInfo implements Serializable {
    private int codeStartCount;
    private String compId;
    private long time = System.currentTimeMillis();
    private int visitCount;

    public void reset() {
        this.codeStartCount = 0;
        this.visitCount = 0;
        this.time = System.currentTimeMillis();
    }

    public void setCodeStartCount(int i) {
        this.codeStartCount = i;
    }

    public void setCompId(String str) {
        this.compId = str;
    }

    public void setTime(long j) {
        this.time = j;
    }

    public void setVisitCount(int i) {
        this.visitCount = i;
    }

    public int getCodeStartCount() {
        return this.codeStartCount;
    }

    public String getCompId() {
        return this.compId;
    }

    public long getTime() {
        return this.time;
    }

    public int getVisitCount() {
        return this.visitCount;
    }
}
