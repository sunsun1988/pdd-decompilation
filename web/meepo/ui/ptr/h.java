package com.xunmeng.pinduoduo.web.meepo.ui.ptr;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class h implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public Runnable f26054a;
    private byte f;

    public void b() {
        c(null);
    }

    public void d() {
        this.f = (byte) 0;
    }

    public void c(Runnable runnable) {
        if (runnable != null) {
            this.f26054a = runnable;
        }
        byte b = this.f;
        if (b != 0) {
            if (b == 2) {
                e();
                return;
            }
            return;
        }
        this.f = (byte) 1;
        run();
    }

    public void e() {
        Runnable runnable = this.f26054a;
        if (runnable != null) {
            runnable.run();
        }
        this.f = (byte) 2;
    }
}
