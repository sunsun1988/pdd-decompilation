package com.xunmeng.pinduoduo.power_monitor.data;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class o {
    @SerializedName("name")

    /* renamed from: a  reason: collision with root package name */
    public final String f19546a;
    @SerializedName("cpuTime")
    public long b;
    @SerializedName("count")
    public int c;

    public String toString() {
        return "{name='" + this.f19546a + "', cpuTime=" + this.b + ", count=" + this.c + '}';
    }

    public o(o oVar) {
        this.f19546a = oVar.f19546a;
        this.b = oVar.b;
        this.c = oVar.c;
    }

    public o(String str) {
        this.f19546a = str;
    }

    public o(String str, long j, int i) {
        this.f19546a = str;
        this.b = j;
        this.c = i;
    }
}
