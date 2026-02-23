package com.xunmeng.pinduoduo.apm.caton;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class k {
    private String g;
    private long h;
    private long i;

    public void a(String str, long j) {
        this.g = str;
        this.h = j;
        this.i = 0L;
    }

    public void b(long j, long j2) {
        this.h = j;
        this.i = j2;
    }

    public k(String str) {
        this.g = str;
    }

    public k(String str, long j) {
        this.g = str;
        this.h = j;
    }

    public String d() {
        return this.g;
    }

    public long e() {
        return this.h;
    }

    public long f() {
        return this.i;
    }

    public void c(long j) {
        this.i = j;
    }
}
