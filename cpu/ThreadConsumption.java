package com.xunmeng.pinduoduo.cpu;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ThreadConsumption {
    public long consumption;
    public String javaName;
    public int javaTid;
    public String nativeName;
    public int nativeTid;

    public String toString() {
        return "name:" + this.nativeName + " tid:" + this.nativeTid + " consumption:" + this.consumption;
    }

    public ThreadConsumption() {
        this.nativeName = com.pushsdk.a.d;
        this.javaName = com.pushsdk.a.d;
    }

    public ThreadConsumption(ThreadConsumption threadConsumption, long j) {
        this.nativeName = com.pushsdk.a.d;
        this.javaName = com.pushsdk.a.d;
        this.nativeName = threadConsumption.nativeName;
        this.javaName = threadConsumption.javaName;
        this.javaTid = threadConsumption.javaTid;
        this.nativeTid = threadConsumption.nativeTid;
        this.consumption = j;
    }
}
