package com.xunmeng.pinduoduo.threadpool;

/* compiled from: Pdd */
@Deprecated
/* loaded from: classes.dex */
public class ab implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final SubThreadBiz f22805a;
    private final Runnable b;

    @Override // java.lang.Runnable
    public void run() {
        this.b.run();
    }

    public ab(Runnable runnable, SubThreadBiz subThreadBiz) {
        this.f22805a = subThreadBiz;
        this.b = runnable;
    }
}
