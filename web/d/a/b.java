package com.xunmeng.pinduoduo.web.d.a;

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class b {

    /* renamed from: a  reason: collision with root package name */
    private AtomicBoolean f25951a = new AtomicBoolean(false);

    public abstract void b(boolean z);

    public abstract void c(String str, String str2);

    public abstract String d(String str);

    public abstract void e();

    public abstract void f();

    public abstract void g();

    public void h(String str, String str2) {
        if (!this.f25951a.get()) {
            b(true);
            this.f25951a.set(true);
        }
        c(str, str2);
    }

    public void i() {
        if (!this.f25951a.get()) {
            b(true);
            this.f25951a.set(true);
        }
        f();
    }
}
