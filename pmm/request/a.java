package com.xunmeng.pinduoduo.pmm.request;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    int f19345a;
    long b;
    int c = 0;
    Object d;
    String e;
    String f;
    int g;
    String h;
    String i;

    public String toString() {
        return "{requestType=" + this.f19345a + ", requestId=" + this.b + ", retryCount=" + this.c + ", path='" + this.f + "', responseCode=" + this.g + ", host='" + this.h + "', requestInfo='" + this.i + "', dataDesc='" + this.e + "'}";
    }

    public a(int i, Object obj, long j, String str, String str2) {
        this.f19345a = i;
        this.d = obj;
        this.b = j;
        this.f = str;
        this.e = str2;
    }
}
