package com.xunmeng.pinduoduo.threadpool;

import android.os.SystemClock;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class at {

    /* renamed from: a  reason: collision with root package name */
    public ThreadBiz f22811a;
    public String b;
    public String c;
    public ThreadType d;
    public long e;
    public long f;
    public long g;
    public long h;
    public long i;
    public long j;
    public long k;
    public long l;
    public boolean p;
    public byte m = 0;
    public byte n = 0;
    public byte o = 0;
    public int q = 0;
    public boolean r = false;

    public static final boolean v(byte b) {
        if (b % 2 != 0) {
            return true;
        }
        return false;
    }

    public static final boolean w(byte b) {
        if (b % 2 == 0 && b != 0) {
            return true;
        }
        return false;
    }

    public static final String x(byte b) {
        if (b == 0) {
            return "0";
        }
        if (b % 2 == 0) {
            return "2";
        }
        return "1";
    }

    public void s() {
        this.q++;
        this.m = aw.f;
        this.g = SystemClock.uptimeMillis();
        this.i = SystemClock.elapsedRealtime();
        this.k = SystemClock.currentThreadTimeMillis();
    }

    public void t() {
        this.n = aw.f;
        this.h = SystemClock.uptimeMillis();
        this.j = SystemClock.elapsedRealtime();
        this.l = SystemClock.currentThreadTimeMillis();
    }

    public at u() {
        at atVar = new at(this.f22811a, this.b, this.d);
        atVar.c = this.c;
        atVar.f = this.f;
        atVar.o = this.o;
        atVar.p = this.p;
        atVar.q = this.q;
        atVar.e = this.e;
        atVar.r = this.r;
        return atVar;
    }

    public at(ThreadBiz threadBiz, String str, ThreadType threadType) {
        this.f22811a = threadBiz;
        this.b = str;
        this.d = threadType;
    }
}
