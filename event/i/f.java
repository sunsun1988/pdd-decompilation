package com.xunmeng.pinduoduo.event.i;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    public int f14654a;
    public String b;
    public Throwable c;

    public boolean d() {
        int i = this.f14654a;
        if (i >= 200 && i < 300) {
            return true;
        }
        return false;
    }

    public String toString() {
        return "EventResponse{code=" + this.f14654a + ", body='" + this.b + "', throwable=" + this.c + '}';
    }

    public f(int i, String str) {
        this.f14654a = i;
        this.b = str;
    }

    public f(Throwable th) {
        this.c = th;
    }

    public f() {
    }
}
