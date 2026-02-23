package com.xunmeng.pinduoduo.common.upload.entity;

import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class h {
    private String q = com.pushsdk.a.d;
    private String r = com.pushsdk.a.d;
    private long s = 0;
    private boolean t = false;
    private long u = 0;
    private long v = 0;
    private Set<Integer> w = new CopyOnWriteArraySet();
    private int x = 0;

    public String toString() {
        return "isParallel:" + this.t + ";partSet:" + this.w.toString() + ";partNum:" + this.x + ";signId:" + this.r + ";uploadHost:" + this.q + ";fileSize:" + this.u + ";lastModified:" + this.v + ";signTime:" + this.s;
    }

    public long a() {
        return this.s;
    }

    public long c() {
        return this.v;
    }

    public boolean e() {
        return this.t;
    }

    public Set<Integer> h() {
        return this.w;
    }

    public int i() {
        return this.x;
    }

    public String k() {
        return this.r;
    }

    public String m() {
        return this.q;
    }

    public long o() {
        return this.u;
    }

    public void b(long j) {
        this.s = j;
    }

    public void d(long j) {
        this.v = j;
    }

    public void f(boolean z) {
        this.t = z;
    }

    public void g(Set<Integer> set) {
        this.w = set;
    }

    public void j(int i) {
        this.x = i;
    }

    public void l(String str) {
        this.r = str;
    }

    public void n(String str) {
        this.q = str;
    }

    public void p(long j) {
        this.u = j;
    }
}
