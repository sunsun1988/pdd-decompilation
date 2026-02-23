package com.xunmeng.pinduoduo.clipboard.e;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b<T> {
    private T c = null;
    private boolean d = false;

    public boolean a(T t) {
        if (!this.d) {
            synchronized (this) {
                if (!this.d) {
                    this.c = t;
                    this.d = true;
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    public T b() {
        return this.c;
    }
}
