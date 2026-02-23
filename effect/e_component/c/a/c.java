package com.xunmeng.pinduoduo.effect.e_component.c.a;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c implements Runnable {
    private final Runnable b;
    private final String c;

    public static Runnable a(Runnable runnable, String str) {
        if (runnable instanceof c) {
            return runnable;
        }
        return new c(runnable, str);
    }

    @Override // java.lang.Runnable
    public void run() {
        com.xunmeng.pinduoduo.effect.e_component.c.a.i(this.b, this.c);
    }

    c(Runnable runnable, String str) {
        this.b = runnable;
        this.c = str;
    }
}
