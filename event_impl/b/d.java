package com.xunmeng.pinduoduo.event_impl.b;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d {
    private String e;
    private int f;

    public String toString() {
        return "RewriteUrlResult{url='" + this.e + "', sr=" + this.f + '}';
    }

    public d(String str, int i) {
        this.e = str;
        this.f = i;
    }

    public void b(String str) {
        this.e = str;
    }

    public void d(int i) {
        this.f = i;
    }

    public d() {
    }

    public String a() {
        return this.e;
    }

    public int c() {
        return this.f;
    }
}
