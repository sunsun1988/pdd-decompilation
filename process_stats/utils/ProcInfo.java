package com.xunmeng.pinduoduo.process_stats.utils;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ProcInfo {
    public final String name;
    public final int pid;

    public String toString() {
        return "{name='" + this.name + "', pid=" + this.pid + '}';
    }

    public ProcInfo(String str, int i) {
        this.name = str;
        this.pid = i;
    }
}
