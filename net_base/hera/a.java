package com.xunmeng.pinduoduo.net_base.hera;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public abstract class a<T> {

    /* renamed from: a  reason: collision with root package name */
    private final Object f18284a = new Object();
    public volatile T c;

    protected abstract T b();

    public final T d() {
        if (this.c == null) {
            synchronized (this.f18284a) {
                if (this.c == null) {
                    this.c = b();
                }
            }
        }
        return this.c;
    }
}
